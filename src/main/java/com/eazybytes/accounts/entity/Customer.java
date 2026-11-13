package com.eazybytes.accounts.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * Author: john
 * Date: 8/20/26
 */
@Entity
@Table(name = "customers")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Customer extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private Long customerId;

    private String name;

    private String email;

    @Column(name = "phone_number")
    private String phoneNumber;
}
