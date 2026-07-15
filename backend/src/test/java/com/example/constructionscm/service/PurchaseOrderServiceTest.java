package com.example.constructionscm.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;
import com.example.constructionscm.domain.*;
import com.example.constructionscm.dto.ScmDtos.PurchaseOrderRequest;
import com.example.constructionscm.repository.PurchaseOrderRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

/** 発注登録時に Project と Supplier の参照を解決することを確認する。 */
class PurchaseOrderServiceTest {
    @Test void createsOrderWithRelations() {
        var repository = mock(PurchaseOrderRepository.class);
        var projectService = mock(ProjectService.class);
        var supplierService = mock(SupplierService.class);
        var project = new Project("PJ-T", "検証PJ", "架空事業者", "進行中", LocalDate.now(), LocalDate.now().plusDays(30), BigDecimal.TEN);
        var supplier = new Supplier("SP-T", "検証サプライヤー", "test@example.invalid", "取引中");
        when(projectService.requireProject(1L)).thenReturn(project);
        when(supplierService.requireSupplier(1L)).thenReturn(supplier);
        when(repository.save(any(PurchaseOrder.class))).thenAnswer(invocation -> invocation.getArgument(0));
        var service = new PurchaseOrderService(repository, projectService, supplierService);
        var request = new PurchaseOrderRequest("PO-T", 1L, 1L, "検証資材", BigDecimal.ONE,
                "申請中", LocalDate.now(), LocalDate.now().plusDays(1));
        assertEquals("PO-T", service.create(request).orderNumber());
    }
}

