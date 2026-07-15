package com.example.constructionscm.repository;

import com.example.constructionscm.domain.MigrationJob;
import org.springframework.data.jpa.repository.JpaRepository;

/** 移行ジョブを新しい順に参照するためのリポジトリ。 */
public interface MigrationJobRepository extends JpaRepository<MigrationJob, Long> {}

