package com.example.constructionscm.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/** 旧システムデータ取込の実行単位と件数サマリーを保持する。 */
@Entity
@Table(name = "migration_jobs")
public class MigrationJob {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(name = "job_name", nullable = false) private String jobName;
    @Column(nullable = false) private String status;
    @Column(name = "started_at", nullable = false) private LocalDateTime startedAt;
    @Column(name = "finished_at") private LocalDateTime finishedAt;
    @Column(name = "total_count", nullable = false) private int totalCount;
    @Column(name = "success_count", nullable = false) private int successCount;
    @Column(name = "error_count", nullable = false) private int errorCount;

    protected MigrationJob() {}

    public MigrationJob(String jobName, int totalCount, int successCount, int errorCount) {
        this.jobName = jobName;
        this.totalCount = totalCount;
        this.successCount = successCount;
        this.errorCount = errorCount;
        this.status = errorCount == 0 ? "完了" : "完了（一部エラー）";
        this.startedAt = LocalDateTime.now();
        this.finishedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getJobName() { return jobName; }
    public String getStatus() { return status; }
    public LocalDateTime getStartedAt() { return startedAt; }
    public LocalDateTime getFinishedAt() { return finishedAt; }
    public int getTotalCount() { return totalCount; }
    public int getSuccessCount() { return successCount; }
    public int getErrorCount() { return errorCount; }
}

