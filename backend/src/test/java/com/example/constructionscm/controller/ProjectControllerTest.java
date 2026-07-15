package com.example.constructionscm.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import com.example.constructionscm.dto.ScmDtos.ProjectResponse;
import com.example.constructionscm.service.ProjectService;
import com.example.constructionscm.service.PurchaseOrderService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

/** Project API の JSON 契約を MockMvc で確認する。 */
@WebMvcTest(ProjectController.class)
class ProjectControllerTest {
    @Autowired MockMvc mvc;
    @MockitoBean ProjectService projects;
    @MockitoBean PurchaseOrderService orders;

    @Test void listsProjects() throws Exception {
        when(projects.findAll()).thenReturn(List.of(new ProjectResponse(1L,"PJ-1","検証PJ","架空事業者","進行中", LocalDate.now(),LocalDate.now(), BigDecimal.TEN)));
        mvc.perform(get("/api/projects")).andExpect(status().isOk()).andExpect(jsonPath("$[0].projectCode").value("PJ-1"));
    }
}

