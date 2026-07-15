package com.example.constructionscm.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import com.example.constructionscm.dto.ScmDtos.PurchaseOrderResponse;
import com.example.constructionscm.service.PurchaseOrderService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

/** 発注一覧 API が画面に必要な関連名称を返すことを確認する。 */
@WebMvcTest(PurchaseOrderController.class)
class PurchaseOrderControllerTest {
    @Autowired MockMvc mvc;
    @MockitoBean PurchaseOrderService service;
    @Test void listsOrders() throws Exception {
        when(service.findAll()).thenReturn(List.of(new PurchaseOrderResponse(1L,"PO-1",1L,"検証PJ",1L,"検証SP","資材", BigDecimal.TEN,"申請中",LocalDate.now(),LocalDate.now())));
        mvc.perform(get("/api/purchase-orders")).andExpect(status().isOk()).andExpect(jsonPath("$[0].orderNumber").value("PO-1"));
    }
}

