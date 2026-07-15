package com.example.constructionscm.controller;

import com.example.constructionscm.dto.ScmDtos.PurchaseOrderRequest;
import com.example.constructionscm.dto.ScmDtos.PurchaseOrderResponse;
import com.example.constructionscm.service.PurchaseOrderService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/** 発注の一覧・登録・更新 API を提供する。 */
@RestController
@RequestMapping("/api/purchase-orders")
public class PurchaseOrderController {
    private final PurchaseOrderService service;
    public PurchaseOrderController(PurchaseOrderService service) { this.service = service; }

    @GetMapping public List<PurchaseOrderResponse> list() { return service.findAll(); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public PurchaseOrderResponse create(@Valid @RequestBody PurchaseOrderRequest request) { return service.create(request); }
    @GetMapping("/{orderId}") public PurchaseOrderResponse get(@PathVariable Long orderId) { return service.findById(orderId); }
    @PutMapping("/{orderId}")
    public PurchaseOrderResponse update(@PathVariable Long orderId, @Valid @RequestBody PurchaseOrderRequest request) {
        return service.update(orderId, request);
    }
}

