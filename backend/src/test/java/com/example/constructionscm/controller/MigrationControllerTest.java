package com.example.constructionscm.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import com.example.constructionscm.dto.ScmDtos.MigrationJobResponse;
import com.example.constructionscm.service.MigrationService;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

/** Migration 結果 API の件数契約を確認する。 */
@WebMvcTest(MigrationController.class)
class MigrationControllerTest {
    @Autowired MockMvc mvc;
    @MockitoBean MigrationService service;
    @Test void returnsMigrationResults() throws Exception {
        var now = LocalDateTime.now();
        when(service.findResults()).thenReturn(List.of(new MigrationJobResponse(1L,"検証移行","完了",now,now,2,2,0)));
        mvc.perform(get("/api/migration/results")).andExpect(status().isOk()).andExpect(jsonPath("$[0].successCount").value(2));
    }
}

