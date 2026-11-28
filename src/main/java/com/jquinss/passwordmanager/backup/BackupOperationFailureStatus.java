package com.jquinss.passwordmanager.backup;

public enum BackupOperationFailureStatus {
    VAULT_NOT_FOUND,
    VAULT_PARTIALLY_EXISTS,
    VAULT_ALREADY_EXISTS,
    BACKUP_ALREADY_EXISTS,
    DB_CONNECTION_FAILED,
    BACKUP_NOT_FOUND,
    BACKUP_CREATION_FAILED,
    BACKUP_LOAD_FAILED,
    BACKUP_INTEGRITY_FAILED;

    public String getMessage() {
        return switch (this) {
            case VAULT_NOT_FOUND -> "Vault does not exist";
            case VAULT_PARTIALLY_EXISTS -> "A partially created vault already exists";
            case VAULT_ALREADY_EXISTS -> "A vault already exist";
            case BACKUP_ALREADY_EXISTS -> "A backup with the same name exists";
            case DB_CONNECTION_FAILED -> "Connection to the database failed";
            case BACKUP_NOT_FOUND -> "Backup does not exist";
            case BACKUP_CREATION_FAILED -> "Backup creation failed";
            case BACKUP_LOAD_FAILED -> "Backup load failed";
            case BACKUP_INTEGRITY_FAILED -> "Backup integrity check failed";
        };
    }
}
