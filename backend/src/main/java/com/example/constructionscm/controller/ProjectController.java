package com.example.constructionscm.controller;

import com.example.constructionscm.dto.ScmDtos.*;
import com.example.constructionscm.service.ProjectService;
import com.example.constructionscm.service.PurchaseOrderService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/** プロジェクト登録・更新・コスト参照の REST 契約を提供する。 */
@RestController
@RequestMapping("/api/projects")
public class ProjectController {
    private final ProjectService projects;
    private final PurchaseOrderService orders;

    public ProjectController(ProjectService projects, PurchaseOrderService orders) {
        this.projects = projects;
        this.orders = orders;
    }

    @GetMapping public List<ProjectResponse> list() { return projects.findAll(); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public ProjectResponse create(@Valid @RequestBody ProjectRequest request) { return projects.create(request); }
    @GetMapping("/{projectId}") public ProjectResponse get(@PathVariable Long projectId) { return projects.findById(projectId); }
    @PutMapping("/{projectId}")
    public ProjectResponse update(@PathVariable Long projectId, @Valid @RequestBody ProjectRequest request) {
        return projects.update(projectId, request);
    }
    @GetMapping("/{projectId}/summary")
    public ProjectSummaryResponse summary(@PathVariable Long projectId) { return projects.summary(projectId); }
    @GetMapping("/{projectId}/purchase-orders")
    public List<PurchaseOrderResponse> orders(@PathVariable Long projectId) { return orders.findByProject(projectId); }
}

