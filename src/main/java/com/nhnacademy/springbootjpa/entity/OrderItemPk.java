package com.nhnacademy.springbootjpa.entity;

// TODO #2: `OrderItem` Entity 클래스의 복합키 클래스인 `OrderItemPk` 클래스를 작성하세요.

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@Embeddable
public class OrderItemPk {

    @Column(name = "order_id")
    private long orderId;
    @Column(name = "line_number")
    private long lineNumber;

    public long getOrderId() {
        return orderId;
    }

    public long getLineNumber() {
        return lineNumber;
    }
}
