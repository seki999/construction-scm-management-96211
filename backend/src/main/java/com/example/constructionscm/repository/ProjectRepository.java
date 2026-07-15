package com.example.constructionscm.repository;

import com.example.constructionscm.domain.Project;
import org.springframework.data.jpa.repository.JpaRepository;

/** Project の永続化を Spring Data JPA に委譲する。 */
public interface ProjectRepository extends JpaRepository<Project, Long> {
    boolean existsByProjectCode(String projectCode);
}

