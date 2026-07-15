package com.example.constructionscm.controller;

import com.example.constructionscm.dto.ScmDtos.*;
import com.example.constructionscm.service.MigrationService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/** リプレイス検証用の取込実行・結果・エラー参照 API。 */
@RestController
@RequestMapping("/api/migration")
public class MigrationController {
    private final MigrationService service;
    public MigrationController(MigrationService service) { this.service = service; }

    @PostMapping("/import") @ResponseStatus(HttpStatus.CREATED)
    public MigrationJobResponse importData(@Valid @RequestBody MigrationImportRequest request) {
        return service.importRecords(request);
    }
    @GetMapping("/results") public List<MigrationJobResponse> results() { return service.findResults(); }
    @GetMapping("/errors") public List<MigrationErrorResponse> errors() { return service.findErrors(); }
}
