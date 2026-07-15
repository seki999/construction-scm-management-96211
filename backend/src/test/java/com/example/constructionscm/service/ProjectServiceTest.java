package com.example.constructionscm.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import com.example.constructionscm.domain.Project;
import com.example.constructionscm.dto.ScmDtos.ProjectRequest;
import com.example.constructionscm.repository.ProjectRepository;
import com.example.constructionscm.repository.PurchaseOrderRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/** Project の期間検証と登録処理を DB から分離して確認する。 */
@ExtendWith(MockitoExtension.class)
class ProjectServiceTest {
    @Mock ProjectRepository projects;
    @Mock PurchaseOrderRepository orders;

    @Test void createsProject() {
        when(projects.save(any(Project.class))).thenAnswer(invocation -> invocation.getArgument(0));
        var service = new ProjectService(projects, orders);
        var request = new ProjectRequest("PJ-T01", "検証プロジェクト", "架空事業者", "計画中",
                LocalDate.of(2026, 1, 1), LocalDate.of(2026, 12, 1), BigDecimal.valueOf(1000000));
        assertEquals("PJ-T01", service.create(request).projectCode());
        verify(projects).save(any(Project.class));
    }
}

