package com.example.constructionscm.repository;

import com.example.constructionscm.domain.MigrationErrorRecord;
import org.springframework.data.jpa.repository.JpaRepository;

/** 移行エラー明細を提供する。 */
public interface MigrationErrorRecordRepository extends JpaRepository<MigrationErrorRecord, Long> {}

