package com.oetd.sentencebuilder;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
// Aniq Sunesara 10/30/26
// prompt: make a java ORM mapping file for both the Imported_File and Generated_Sentence tables

/** Maps the existing Imported_File table. */
@Entity


// Ethan Thompson - 11/27/2026
// Create Stored Procedures for as many queries as possible, and convert queries to use them
@NamedStoredProcedureQuery(
        name = "importedFileCheck",
        procedureName = "checkImportedFiles",
        //resultClasses = ImportedFile.class,
        parameters = @StoredProcedureParameter(name = "hash_val", type = String.class, mode = ParameterMode.IN)
)
@NamedStoredProcedureQuery(
        name = "getImportedFiles",
        procedureName = "getImportedFiles",
        resultClasses = ImportedFile.class
)

@Table(name = "Imported_File")
public class ImportedFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "file_id")
    private Long fileId;

    @Column(name = "file_name", nullable = false, length = 255)
    private String fileName;

    // Optional SHA-256 digest; MySQL enforces uniqueness for non-NULL values.
    @Column(name = "file_hash", length = 64, columnDefinition = "CHAR(64)", unique = true)
    private String fileHash;

    @Column(name = "token_count", nullable = false)
    private Long tokenCount = 0L;

    // The database supplies CURRENT_TIMESTAMP on INSERT.
    @Column(name = "imported_at", nullable = false)
    @CreationTimestamp
    private LocalDateTime importedAt;

    @PrePersist
    private void setCreationTimestamp() {
        if (importedAt == null) {
            importedAt = LocalDateTime.now();
        }
    }
    protected ImportedFile() { }

    public ImportedFile(String fileName, String fileHash, long tokenCount) {
        this.fileName = fileName;
        this.fileHash = fileHash;
        this.tokenCount = tokenCount;
    }

    public Long getFileId() { return fileId; }
    public String getFileName() { return fileName; }
    public String getFileHash() { return fileHash; }
    public Long getTokenCount() { return tokenCount; }
    public LocalDateTime getImportedAt() { return importedAt; }

    public void setFileName(String fileName) { this.fileName = fileName; }
    public void setFileHash(String fileHash) { this.fileHash = fileHash; }
    public void setTokenCount(Long tokenCount) { this.tokenCount = tokenCount; }
}
