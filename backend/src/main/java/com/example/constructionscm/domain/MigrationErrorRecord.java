package com.example.constructionscm.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/** 移行失敗レコードを個別に追跡するためのエンティティ。 */
@Entity
@Table(name = "migration_error_records")
public class MigrationErrorRecord {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "migration_job_id") private MigrationJob migrationJob;
    @Column(name = "source_record_id", nullable = false) private String sourceRecordId;
    @Column(name = "error_message", nullable = false) private String errorMessage;
    @Column(name = "raw_payload", nullable = false) private String rawPayload;
    @Column(name = "created_at", nullable = false) private LocalDateTime createdAt;

    protected MigrationErrorRecord() {}

    public MigrationErrorRecord(MigrationJob migrationJob, String sourceRecordId, String errorMessage, String rawPayload) {
        this.migrationJob = migrationJob;
        this.sourceRecordId = sourceRecordId;
        this.errorMessage = errorMessage;
        this.rawPayload = rawPayload;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public Long getMigrationJobId() { return migrationJob.getId(); }
    public String getSourceRecordId() { return sourceRecordId; }
    public String getErrorMessage() { return errorMessage; }
    public String getRawPayload() { return rawPayload; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}

