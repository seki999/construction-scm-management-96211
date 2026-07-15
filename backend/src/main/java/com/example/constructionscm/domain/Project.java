package com.example.constructionscm.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/** プロジェクト単位の予算・期間・進捗を保持する業務エンティティ。 */
@Entity
@Table(name = "projects")
public class Project {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(name = "project_code", nullable = false, unique = true) private String projectCode;
    @Column(name = "project_name", nullable = false) private String projectName;
    @Column(name = "client_name", nullable = false) private String clientName;
    @Column(nullable = false) private String status;
    @Column(name = "start_date", nullable = false) private LocalDate startDate;
    @Column(name = "end_date", nullable = false) private LocalDate endDate;
    @Column(name = "budget_amount", nullable = false) private BigDecimal budgetAmount;
    @Column(name = "created_at", nullable = false) private LocalDateTime createdAt;
    @Column(name = "updated_at", nullable = false) private LocalDateTime updatedAt;

    protected Project() {}

    public Project(String projectCode, String projectName, String clientName, String status,
                   LocalDate startDate, LocalDate endDate, BigDecimal budgetAmount) {
        this.projectCode = projectCode;
        update(projectName, clientName, status, startDate, endDate, budgetAmount);
        this.createdAt = LocalDateTime.now();
    }

    /** 更新時刻を業務更新と同時に揃え、監査時の判断を単純にする。 */
    public void update(String projectName, String clientName, String status, LocalDate startDate,
                       LocalDate endDate, BigDecimal budgetAmount) {
        this.projectName = projectName;
        this.clientName = clientName;
        this.status = status;
        this.startDate = startDate;
        this.endDate = endDate;
        this.budgetAmount = budgetAmount;
        this.updatedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getProjectCode() { return projectCode; }
    public String getProjectName() { return projectName; }
    public String getClientName() { return clientName; }
    public String getStatus() { return status; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public BigDecimal getBudgetAmount() { return budgetAmount; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}

