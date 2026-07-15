package com.example.constructionscm.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/** 発注先候補と取引状態を管理するサプライヤーエンティティ。 */
@Entity
@Table(name = "suppliers")
public class Supplier {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(name = "supplier_code", nullable = false, unique = true) private String supplierCode;
    @Column(name = "supplier_name", nullable = false) private String supplierName;
    @Column(name = "contact_email", nullable = false) private String contactEmail;
    @Column(nullable = false) private String status;
    @Column(name = "created_at", nullable = false) private LocalDateTime createdAt;
    @Column(name = "updated_at", nullable = false) private LocalDateTime updatedAt;

    protected Supplier() {}

    public Supplier(String supplierCode, String supplierName, String contactEmail, String status) {
        this.supplierCode = supplierCode;
        this.supplierName = supplierName;
        this.contactEmail = contactEmail;
        this.status = status;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getSupplierCode() { return supplierCode; }
    public String getSupplierName() { return supplierName; }
    public String getContactEmail() { return contactEmail; }
    public String getStatus() { return status; }
}

