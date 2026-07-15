package com.example.constructionscm.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/** プロジェクトとサプライヤーを結ぶ発注エンティティ。 */
@Entity
@Table(name = "purchase_orders")
public class PurchaseOrder {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(name = "order_number", nullable = false, unique = true) private String orderNumber;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "project_id") private Project project;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "supplier_id") private Supplier supplier;
    @Column(name = "order_title", nullable = false) private String orderTitle;
    @Column(name = "order_amount", nullable = false) private BigDecimal orderAmount;
    @Column(nullable = false) private String status;
    @Column(name = "order_date", nullable = false) private LocalDate orderDate;
    @Column(name = "delivery_date", nullable = false) private LocalDate deliveryDate;
    @Column(name = "created_at", nullable = false) private LocalDateTime createdAt;
    @Column(name = "updated_at", nullable = false) private LocalDateTime updatedAt;

    protected PurchaseOrder() {}

    public PurchaseOrder(String orderNumber, Project project, Supplier supplier, String orderTitle,
                         BigDecimal orderAmount, String status, LocalDate orderDate, LocalDate deliveryDate) {
        this.orderNumber = orderNumber;
        this.project = project;
        this.supplier = supplier;
        update(project, supplier, orderTitle, orderAmount, status, orderDate, deliveryDate);
        this.createdAt = LocalDateTime.now();
    }

    /** 関連先を含む発注情報を一括更新し、中途半端な状態を作らない。 */
    public void update(Project project, Supplier supplier, String orderTitle, BigDecimal orderAmount,
                       String status, LocalDate orderDate, LocalDate deliveryDate) {
        this.project = project;
        this.supplier = supplier;
        this.orderTitle = orderTitle;
        this.orderAmount = orderAmount;
        this.status = status;
        this.orderDate = orderDate;
        this.deliveryDate = deliveryDate;
        this.updatedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getOrderNumber() { return orderNumber; }
    public Project getProject() { return project; }
    public Supplier getSupplier() { return supplier; }
    public String getOrderTitle() { return orderTitle; }
    public BigDecimal getOrderAmount() { return orderAmount; }
    public String getStatus() { return status; }
    public LocalDate getOrderDate() { return orderDate; }
    public LocalDate getDeliveryDate() { return deliveryDate; }
}

