package com.example.constructionscm.repository;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

/** Flyway の seed data が JPA から参照可能であることを確認する DB テスト。 */
@SpringBootTest @ActiveProfiles("test") @Transactional
class ProjectRepositoryTest {
    @Autowired ProjectRepository repository;
    @Test void findsSeedProject() { assertTrue(repository.existsByProjectCode("PJ-2026-001")); }
}
