package com.example.constructionscm.service;

import com.example.constructionscm.domain.Project;
import com.example.constructionscm.dto.ScmDtos.*;
import com.example.constructionscm.exception.ResourceNotFoundException;
import com.example.constructionscm.repository.ProjectRepository;
import com.example.constructionscm.repository.PurchaseOrderRepository;
import com.example.constructionscm.util.DateRangeValidator;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * プロジェクト単位の管理を行うサービス。
 * 発注や予算を Project に集約し、SCM 全体の基準軸を明確にしている。
 */
@Service
@Transactional(readOnly = true)
public class ProjectService {
    private final ProjectRepository projects;
    private final PurchaseOrderRepository orders;

    public ProjectService(ProjectRepository projects, PurchaseOrderRepository orders) {
        this.projects = projects;
        this.orders = orders;
    }

    public List<ProjectResponse> findAll() {
        return projects.findAll().stream().map(this::toResponse).toList();
    }

    public ProjectResponse findById(Long id) {
        return toResponse(requireProject(id));
    }

    @Transactional
    public ProjectResponse create(ProjectRequest request) {
        validateDates(request);
        if (projects.existsByProjectCode(request.projectCode())) {
            throw new IllegalArgumentException("プロジェクトコードは既に使用されています");
        }
        Project project = new Project(request.projectCode(), request.projectName(), request.clientName(),
                request.status(), request.startDate(), request.endDate(), request.budgetAmount());
        return toResponse(projects.save(project));
    }

    @Transactional
    public ProjectResponse update(Long id, ProjectRequest request) {
        validateDates(request);
        Project project = requireProject(id);
        project.update(request.projectName(), request.clientName(), request.status(), request.startDate(),
                request.endDate(), request.budgetAmount());
        return toResponse(project);
    }

    public ProjectSummaryResponse summary(Long id) {
        Project project = requireProject(id);
        BigDecimal ordered = orders.sumAmountByProjectId(id);
        return new ProjectSummaryResponse(id, project.getBudgetAmount(), ordered,
                project.getBudgetAmount().subtract(ordered));
    }

    Project requireProject(Long id) {
        return projects.findById(id).orElseThrow(() -> new ResourceNotFoundException("プロジェクトが見つかりません: " + id));
    }

    private void validateDates(ProjectRequest request) {
        DateRangeValidator.requireValid(request.startDate(), request.endDate(), "プロジェクト期間");
    }

    private ProjectResponse toResponse(Project p) {
        return new ProjectResponse(p.getId(), p.getProjectCode(), p.getProjectName(), p.getClientName(),
                p.getStatus(), p.getStartDate(), p.getEndDate(), p.getBudgetAmount());
    }
}

