package com.example.constructionscm.controller;

import com.example.constructionscm.dto.ScmDtos.SupplierRequest;
import com.example.constructionscm.dto.ScmDtos.SupplierResponse;
import com.example.constructionscm.service.SupplierService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/** サプライヤーの一覧・詳細・登録 API を提供する。 */
@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {
    private final SupplierService service;
    public SupplierController(SupplierService service) { this.service = service; }
    @GetMapping public List<SupplierResponse> list() { return service.findAll(); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public SupplierResponse create(@Valid @RequestBody SupplierRequest request) { return service.create(request); }
    @GetMapping("/{supplierId}") public SupplierResponse get(@PathVariable Long supplierId) { return service.findById(supplierId); }
}

