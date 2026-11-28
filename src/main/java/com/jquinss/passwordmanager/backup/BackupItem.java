package com.jquinss.passwordmanager.backup;

import java.nio.file.Path;
import java.time.LocalDateTime;

public class BackupItem {
    private int id;
    private final Path filePath;
    private final LocalDateTime creationDateTime;
    private final String fileHash;

    public BackupItem(int id, Path filePath, LocalDateTime creationDateTime, String fileHash) {
        this(filePath, creationDateTime, fileHash);
        this.id = id;
    }

    public BackupItem(Path filePath, LocalDateTime creationDateTime, String fileHash) {
        this.filePath = filePath;
        this.creationDateTime = creationDateTime;
        this.fileHash = fileHash;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Path getFilePath() {
        return filePath;
    }

    public LocalDateTime getCreationDateTime() {
        return creationDateTime;
    }

    public String getFileHash() {
        return fileHash;
    }
}
