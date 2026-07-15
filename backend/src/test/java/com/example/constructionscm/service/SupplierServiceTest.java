package com.example.constructionscm.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;
import com.example.constructionscm.domain.Supplier;
import com.example.constructionscm.dto.ScmDtos.SupplierRequest;
import com.example.constructionscm.repository.SupplierRepository;
import org.junit.jupiter.api.Test;

/** サプライヤー登録 DTO が Entity に正しく変換されることを確認する。 */
class SupplierServiceTest {
    @Test void createsSupplier() {
        var repository = mock(SupplierRepository.class);
        when(repository.save(any(Supplier.class))).thenAnswer(invocation -> invocation.getArgument(0));
        var response = new SupplierService(repository)
                .create(new SupplierRequest("SP-T", "検証サプライヤー", "test@example.invalid", "取引中"));
        assertEquals("SP-T", response.supplierCode());
    }
}

