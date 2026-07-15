package com.example.constructionscm.integration;

import static org.junit.jupiter.api.Assertions.assertFalse;
import com.example.constructionscm.service.PurchaseOrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

/** Flyway seed から Project と発注の関連が復元されることを確認する。 */
@SpringBootTest @ActiveProfiles("test") @Transactional
class ProjectPurchaseOrderIntegrationTest {
    @Autowired PurchaseOrderService service;
    @Test void loadsOrdersByProject() { assertFalse(service.findByProject(1L).isEmpty()); }
}

