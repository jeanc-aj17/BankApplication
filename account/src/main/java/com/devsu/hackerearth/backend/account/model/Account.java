package com.devsu.hackerearth.backend.account.model;

import javax.persistence.*;

import lombok.*;

@Data
@Entity
@Table(name = "accounts")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Account extends Base {

    @Column(unique = true, nullable = false, length = 20)
    private String number;

    @Column(nullable = false)
    private String type;

    @Column(nullable = false)
    private double initialAmount;

    @Column(nullable = false)
    private boolean isActive;

    @Column(name = "client_id", nullable = false)
    private Long clientId;
}
