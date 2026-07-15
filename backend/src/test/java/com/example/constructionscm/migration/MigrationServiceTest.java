package com.example.constructionscm.migration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;
import com.example.constructionscm.domain.MigrationJob;
import com.example.constructionscm.dto.ScmDtos.*;
import com.example.constructionscm.repository.*;
import com.example.constructionscm.service.MigrationService;
import java.util.List;
import org.junit.jupiter.api.Test;

/** 正常・異常レコードの件数を分け、異常だけを記録することを確認する。 */
class MigrationServiceTest {
    @Test void importsAndCountsErrors() {
        var jobs = mock(MigrationJobRepository.class); var errors = mock(MigrationErrorRecordRepository.class);
        var transformer = mock(LegacyRecordTransformer.class);
        when(jobs.save(any(MigrationJob.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(transformer.transform(any())).thenReturn("{masked:true}");
        var request = new MigrationImportRequest("検証移行", List.of(
                new LegacyRecordRequest("A", "project", "{}", true),
                new LegacyRecordRequest("B", "project", "{}", false)));
        var response = new MigrationService(jobs, errors, transformer).importRecords(request);
        assertEquals(1, response.successCount());
        assertEquals(1, response.errorCount());
        verify(errors).save(any());
    }
}

