package com.example.constructionscm.repository;

import com.example.constructionscm.domain.PurchaseOrder;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/** 発注一覧とプロジェクト別集計に必要な検索を提供する。 */
public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {
    List<PurchaseOrder> findByProjectId(Long projectId);

    @Query("select coalesce(sum(o.orderAmount), 0) from PurchaseOrder o where o.project.id = :projectId")
    BigDecimal sumAmountByProjectId(@Param("projectId") Long projectId);
}

