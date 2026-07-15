package com.example.constructionscm.service;

import com.example.constructionscm.domain.MigrationErrorRecord;
import com.example.constructionscm.domain.MigrationJob;
import com.example.constructionscm.dto.ScmDtos.*;
import com.example.constructionscm.migration.LegacyRecordTransformer;
import com.example.constructionscm.repository.MigrationErrorRecordRepository;
import com.example.constructionscm.repository.MigrationJobRepository;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 旧システム取込・変換・検証・結果保存を疑似的に再現する。
 * valid フラグを境界にすることで、個人情報を持ち込まず再実行可能なテストを作れる。
 */
@Service
@Transactional(readOnly = true)
public class MigrationService {
    private final MigrationJobRepository jobs;
    private final MigrationErrorRecordRepository errors;
    private final LegacyRecordTransformer transformer;

    public MigrationService(MigrationJobRepository jobs, MigrationErrorRecordRepository errors,
                            LegacyRecordTransformer transformer) {
        this.jobs = jobs;
        this.errors = errors;
        this.transformer = transformer;
    }

    @Transactional
    public MigrationJobResponse importRecords(MigrationImportRequest request) {
        int errorCount = (int) request.records().stream().filter(record -> !record.valid()).count();
        MigrationJob job = jobs.save(new MigrationJob(request.jobName(), request.records().size(),
                request.records().size() - errorCount, errorCount));
        request.records().forEach(record -> {
            String transformed = transformer.transform(record);
            if (!record.valid()) {
                errors.save(new MigrationErrorRecord(job, record.sourceRecordId(),
                        "必須項目または参照整合性の検証に失敗しました", transformed));
            }
        });
        return toResponse(job);
    }

    public List<MigrationJobResponse> findResults() {
        return jobs.findAll(Sort.by(Sort.Direction.DESC, "startedAt")).stream().map(this::toResponse).toList();
    }

    public List<MigrationErrorResponse> findErrors() {
        return errors.findAll(Sort.by(Sort.Direction.DESC, "createdAt")).stream()
                .map(e -> new MigrationErrorResponse(e.getId(), e.getMigrationJobId(), e.getSourceRecordId(),
                        e.getErrorMessage(), e.getRawPayload(), e.getCreatedAt())).toList();
    }

    private MigrationJobResponse toResponse(MigrationJob j) {
        return new MigrationJobResponse(j.getId(), j.getJobName(), j.getStatus(), j.getStartedAt(),
                j.getFinishedAt(), j.getTotalCount(), j.getSuccessCount(), j.getErrorCount());
    }
}

