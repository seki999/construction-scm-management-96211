package com.example.constructionscm.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import com.example.constructionscm.dto.ScmDtos.SupplierResponse;
import com.example.constructionscm.service.SupplierService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

/** Supplier API の一覧レスポンスを確認する。 */
@WebMvcTest(SupplierController.class)
class SupplierControllerTest {
    @Autowired MockMvc mvc;
    @MockitoBean SupplierService service;
    @Test void listsSuppliers() throws Exception {
        when(service.findAll()).thenReturn(List.of(new SupplierResponse(1L,"SP-1","検証SP","test@example.invalid","取引中")));
        mvc.perform(get("/api/suppliers")).andExpect(status().isOk()).andExpect(jsonPath("$[0].supplierCode").value("SP-1"));
    }
}

