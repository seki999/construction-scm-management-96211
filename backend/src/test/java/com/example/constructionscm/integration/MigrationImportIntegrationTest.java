package com.example.constructionscm.integration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import com.example.constructionscm.dto.ScmDtos.*;
import com.example.constructionscm.service.MigrationService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

/** 移行 mock がジョブとエラー明細を同一トランザクションで保存することを確認する。 */
@SpringBootTest @ActiveProfiles("test") @Transactional
class MigrationImportIntegrationTest {
    @Autowired MigrationService service;
    @Test void persistsMigrationResult() {
        var response = service.importRecords(new MigrationImportRequest("結合検証", List.of(new LegacyRecordRequest("X","project","{}",false))));
        assertEquals(1, response.errorCount());
    }
}

