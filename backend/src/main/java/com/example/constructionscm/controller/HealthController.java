package com.example.constructionscm.controller;

import com.example.constructionscm.dto.ScmDtos.HealthResponse;
import java.time.LocalDateTime;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** コンテナと運用監視から利用する軽量な生存確認 API。 */
@RestController
@RequestMapping("/api/health")
public class HealthController {
    @GetMapping
    public HealthResponse health() {
        return new HealthResponse("UP", "construction-scm-management-96211", LocalDateTime.now());
    }
}

