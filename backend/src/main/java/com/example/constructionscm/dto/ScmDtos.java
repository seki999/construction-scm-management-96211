package com.example.constructionscm.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * API 契約を一か所で確認できる DTO 集。
 * Entity を直接公開せず、永続化構造と外部契約の変更影響を分離する。
 */
public final class ScmDtos {
    private ScmDtos() {}

    public record ProjectRequest(
            @NotBlank @Size(max = 30) String projectCode,
            @NotBlank @Size(max = 120) String projectName,
            @NotBlank @Size(max = 120) String clientName,
            @NotBlank String status,
            @NotNull LocalDate startDate,
            @NotNull LocalDate endDate,
            @NotNull @PositiveOrZero BigDecimal budgetAmount) {}

    public record ProjectResponse(Long id, String projectCode, String projectName, String clientName,
                                  String status, LocalDate startDate, LocalDate endDate, BigDecimal budgetAmount) {}

    public record ProjectSummaryResponse(Long projectId, BigDecimal budgetAmount,
                                         BigDecimal totalOrderAmount, BigDecimal remainingBudget) {}

    public record SupplierRequest(
            @NotBlank @Size(max = 30) String supplierCode,
            @NotBlank @Size(max = 120) String supplierName,
            @NotBlank @Email String contactEmail,
            @NotBlank String status) {}

    public record SupplierResponse(Long id, String supplierCode, String supplierName,
                                   String contactEmail, String status) {}

    public record PurchaseOrderRequest(
            @NotBlank @Size(max = 30) String orderNumber,
            @NotNull Long projectId,
            @NotNull Long supplierId,
            @NotBlank @Size(max = 160) String orderTitle,
            @NotNull @Positive BigDecimal orderAmount,
            @NotBlank String status,
            @NotNull LocalDate orderDate,
            @NotNull LocalDate deliveryDate) {}

    public record PurchaseOrderResponse(Long id, String orderNumber, Long projectId, String projectName,
                                        Long supplierId, String supplierName, String orderTitle,
                                        BigDecimal orderAmount, String status, LocalDate orderDate,
                                        LocalDate deliveryDate) {}

    public record LegacyRecordRequest(@NotBlank String sourceRecordId, @NotBlank String recordType,
                                      @NotBlank String payload, boolean valid) {}

    public record MigrationImportRequest(@NotBlank @Size(max = 120) String jobName,
                                         @NotEmpty List<@Valid LegacyRecordRequest> records) {}

    public record MigrationJobResponse(Long id, String jobName, String status, LocalDateTime startedAt,
                                       LocalDateTime finishedAt, int totalCount, int successCount, int errorCount) {}

    public record MigrationErrorResponse(Long id, Long migrationJobId, String sourceRecordId,
                                         String errorMessage, String rawPayload, LocalDateTime createdAt) {}

    public record DashboardResponse(long projectCount, long purchaseOrderCount, BigDecimal monthlyOrderAmount,
                                    long migratedRecordCount, List<PurchaseOrderResponse> recentOrders,
                                    String apiStatus, String databaseStatus) {}

    public record HealthResponse(String status, String application, LocalDateTime checkedAt) {}

    public record ApiError(String code, String message, LocalDateTime timestamp,
                           java.util.Map<String, String> fieldErrors) {}
}
