package com.twsila.common.entity.offer;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentMethod { // TODO: this should be encrypted
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name_on_card", nullable = false)
    private String nameOnCard;

    @Column(name = "number_card", nullable = false)
    private String cardNumber;

    @Column(name = "expiry_month", nullable = false)
    private String expiryMonth;

    @Column(name = "expiry_year", nullable = false)
    private String expiryYear;

    @Column(name = "ccv", nullable = false)
    private String ccv;

    @Column(name = "payment_status", nullable = false)
    private String paymentStatus; // TODO: to be converted to Enum

}
