package com.example.constructionscm.service;

import com.example.constructionscm.domain.Supplier;
import com.example.constructionscm.dto.ScmDtos.SupplierRequest;
import com.example.constructionscm.dto.ScmDtos.SupplierResponse;
import com.example.constructionscm.exception.ResourceNotFoundException;
import com.example.constructionscm.repository.SupplierRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** サプライヤーの登録と参照を担うサービス。 */
@Service
@Transactional(readOnly = true)
public class SupplierService {
    private final SupplierRepository suppliers;

    public SupplierService(SupplierRepository suppliers) { this.suppliers = suppliers; }

    public List<SupplierResponse> findAll() {
        return suppliers.findAll().stream().map(this::toResponse).toList();
    }

    public SupplierResponse findById(Long id) { return toResponse(requireSupplier(id)); }

    @Transactional
    public SupplierResponse create(SupplierRequest request) {
        return toResponse(suppliers.save(new Supplier(request.supplierCode(), request.supplierName(),
                request.contactEmail(), request.status())));
    }

    Supplier requireSupplier(Long id) {
        return suppliers.findById(id).orElseThrow(() -> new ResourceNotFoundException("サプライヤーが見つかりません: " + id));
    }

    private SupplierResponse toResponse(Supplier s) {
        return new SupplierResponse(s.getId(), s.getSupplierCode(), s.getSupplierName(), s.getContactEmail(), s.getStatus());
    }
}

