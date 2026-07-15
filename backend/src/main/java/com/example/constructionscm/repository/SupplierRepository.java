package com.example.constructionscm.repository;

import com.example.constructionscm.domain.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

/** Supplier の検索・登録を提供する。 */
public interface SupplierRepository extends JpaRepository<Supplier, Long> {}

