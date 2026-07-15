package com.example.constructionscm.service;

import com.example.constructionscm.dto.ScmDtos.DashboardResponse;
import com.example.constructionscm.repository.MigrationJobRepository;
import com.example.constructionscm.repository.ProjectRepository;
import com.example.constructionscm.repository.PurchaseOrderRepository;
import java.math.BigDecimal;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** ダッシュボード用の横断指標を読み取り専用で組み立てる。 */
@Service
@Transactional(readOnly = true)
public class DashboardService {
    private final ProjectRepository projects;
    private final PurchaseOrderRepository orders;
    private final MigrationJobRepository jobs;
    private final PurchaseOrderService orderService;

    public DashboardService(ProjectRepository projects, PurchaseOrderRepository orders,
                            MigrationJobRepository jobs, PurchaseOrderService orderService) {
        this.projects = projects;
        this.orders = orders;
        this.jobs = jobs;
        this.orderService = orderService;
    }

    public DashboardResponse getDashboard() {
        var recent = orders.findAll().stream().sorted((a, b) -> b.getOrderDate().compareTo(a.getOrderDate()))
                .limit(4).map(orderService::toResponse).toList();
        BigDecimal amount = recent.stream().map(o -> o.orderAmount()).reduce(BigDecimal.ZERO, BigDecimal::add);
        long migrated = jobs.findAll().stream().mapToLong(j -> j.getSuccessCount()).sum();
        return new DashboardResponse(projects.count(), orders.count(), amount, migrated, recent, "UP", "CONNECTED");
    }
}
