package com.example.constructionscm.controller;

import com.example.constructionscm.dto.ScmDtos.DashboardResponse;
import com.example.constructionscm.service.DashboardService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** SPA のトップ画面に横断サマリーを返す。 */
@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {
    private final DashboardService service;
    public DashboardController(DashboardService service) { this.service = service; }
    @GetMapping public DashboardResponse get() { return service.getDashboard(); }
}

