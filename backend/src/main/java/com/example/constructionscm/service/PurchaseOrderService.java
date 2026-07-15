package com.example.constructionscm.service;

import com.example.constructionscm.domain.PurchaseOrder;
import com.example.constructionscm.domain.Project;
import com.example.constructionscm.domain.Supplier;
import com.example.constructionscm.dto.ScmDtos.PurchaseOrderRequest;
import com.example.constructionscm.dto.ScmDtos.PurchaseOrderResponse;
import com.example.constructionscm.exception.ResourceNotFoundException;
import com.example.constructionscm.repository.PurchaseOrderRepository;
import com.example.constructionscm.util.DateRangeValidator;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** 発注の登録・更新とプロジェクト別参照を行う業務サービス。 */
@Service
@Transactional(readOnly = true)
public class PurchaseOrderService {
    private final PurchaseOrderRepository orders;
    private final ProjectService projects;
    private final SupplierService suppliers;

    public PurchaseOrderService(PurchaseOrderRepository orders, ProjectService projects, SupplierService suppliers) {
        this.orders = orders;
        this.projects = projects;
        this.suppliers = suppliers;
    }

    public List<PurchaseOrderResponse> findAll() { return orders.findAll().stream().map(this::toResponse).toList(); }
    public List<PurchaseOrderResponse> findByProject(Long projectId) {
        projects.requireProject(projectId);
        return orders.findByProjectId(projectId).stream().map(this::toResponse).toList();
    }
    public PurchaseOrderResponse findById(Long id) { return toResponse(requireOrder(id)); }

    @Transactional
    public PurchaseOrderResponse create(PurchaseOrderRequest request) {
        validateDates(request);
        Project project = projects.requireProject(request.projectId());
        Supplier supplier = suppliers.requireSupplier(request.supplierId());
        PurchaseOrder order = new PurchaseOrder(request.orderNumber(), project, supplier, request.orderTitle(),
                request.orderAmount(), request.status(), request.orderDate(), request.deliveryDate());
        return toResponse(orders.save(order));
    }

    @Transactional
    public PurchaseOrderResponse update(Long id, PurchaseOrderRequest request) {
        validateDates(request);
        PurchaseOrder order = requireOrder(id);
        order.update(projects.requireProject(request.projectId()), suppliers.requireSupplier(request.supplierId()),
                request.orderTitle(), request.orderAmount(), request.status(), request.orderDate(), request.deliveryDate());
        return toResponse(order);
    }

    private PurchaseOrder requireOrder(Long id) {
        return orders.findById(id).orElseThrow(() -> new ResourceNotFoundException("発注が見つかりません: " + id));
    }

    private void validateDates(PurchaseOrderRequest request) {
        DateRangeValidator.requireValid(request.orderDate(), request.deliveryDate(), "発注期間");
    }

    PurchaseOrderResponse toResponse(PurchaseOrder o) {
        return new PurchaseOrderResponse(o.getId(), o.getOrderNumber(), o.getProject().getId(),
                o.getProject().getProjectName(), o.getSupplier().getId(), o.getSupplier().getSupplierName(),
                o.getOrderTitle(), o.getOrderAmount(), o.getStatus(), o.getOrderDate(), o.getDeliveryDate());
    }
}

