package com.honsoft.ecommerce.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "order_items")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(name = "product_code",
            nullable = false, length = 50)
    private String productCode;

    @Column(name = "product_name",
            nullable = false, length = 200)
    private String productName;

    @Column(name = "unit_price",
            nullable = false, precision = 15, scale = 2)
    private BigDecimal unitPrice;

    @Column(nullable = false)
    private Integer quantity;

    @Column(name = "total_price",
            nullable = false, precision = 15, scale = 2)
    private BigDecimal totalPrice;

    public void setOrder(Order order) {
        this.order = order;
    }
    
    public static OrderItem create(Product product, int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                "Quantity must be greater than zero"
            );
        }

        OrderItem item = new OrderItem();

        item.product = product;
        item.productCode = product.getProductCode();
        item.productName = product.getName();
        item.unitPrice = product.getPrice();
        item.quantity = quantity;

        item.totalPrice = item.unitPrice.multiply(
            BigDecimal.valueOf(quantity)
        );

        return item;
    }

}