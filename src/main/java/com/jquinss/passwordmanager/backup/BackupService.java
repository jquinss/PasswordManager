package com.jquinss.passwordmanager.backup;

import com.jquinss.passwordmanager.crypto.CryptoUtils;
import com.jquinss.passwordmanager.util.misc.ZipUtil;
import com.jquinss.passwordmanager.vault.repository.BackupsRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;

public class BackupService {
    private final Logger logger = LoggerFactory.getLogger(BackupService.class);
    private final BackupsRepository backupsRepository;
    public BackupService(BackupsRepository backupsRepository) {
        this.backupsRepository = backupsRepository;
    }

    public BackupOperationResult createBackup(Path vaultMetadataFilePath, Path vaultDbFilePath,
                                              Path backupFilePath, boolean replaceBackup) {
        if (!Files.exists(vaultMetadataFilePath) && !Files.exists(vaultDbFilePath)) {
            return new BackupOperationFailure(BackupOperationFailureStatus.VAULT_NOT_FOUND);
        }

        if (!Files.exists(vaultMetadataFilePath) ^ !Files.exists(vaultDbFilePath)) {
            return new BackupOperationFailure(BackupOperationFailureStatus.VAULT_PARTIALLY_EXISTS);
        }

        try {
            ZipUtil.zip(List.of(vaultMetadataFilePath, vaultDbFilePath), backupFilePath, replaceBackup);
            LocalDateTime fileCreationLocalDateTime = LocalDateTime.ofInstant(((FileTime) Files.getAttribute(backupFilePath,
                    "creationTime")).toInstant(), ZoneOffset.UTC);
            String fileSha1 = CryptoUtils.generateFileHash(backupFilePath, "SHA-1");
            BackupItem backupItem = new BackupItem(backupFilePath, fileCreationLocalDateTime, fileSha1);
            backupsRepository.addBackupItem(backupItem);

            return new BackupCreationSuccess(backupItem);
        }
        catch (FileAlreadyExistsException e) {
            return new BackupOperationFailure(BackupOperationFailureStatus.BACKUP_ALREADY_EXISTS);
        }
        catch (IOException e) {
            return new BackupOperationFailure(BackupOperationFailureStatus.BACKUP_CREATION_FAILED);
        }
        catch (SQLException e) {
            return new BackupOperationFailure(BackupOperationFailureStatus.DB_CONNECTION_FAILED);
        }
    }

    public BackupOperationResult deleteBackup(BackupItem backupItem) {
        // TODO
        return null;
    }

    public BackupOperationResult importBackup(Path srcBackupFilePath, Path dstBackupFilePath) {
        // TODO
        return null;
    }

    public BackupOperationResult loadBackups(Path srcBackupsFilePath) {
        // TODO
        return null;
    }

    public void initalizeBackupsRepository() throws SQLException {
        backupsRepository.initialize();
    }
}
