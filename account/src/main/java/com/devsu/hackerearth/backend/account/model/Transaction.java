package com.devsu.hackerearth.backend.account.model;

import java.util.Date;

import javax.persistence.*;

import lombok.*;

@Entity
@Table(name = "transactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction extends Base {

	@Column(nullable = false)
	private Date date;

	@Column(nullable = false)
	private String type;

	@Column(nullable = false)
	private double amount;

	@Column(nullable = false)
	private double balance;

	@Column(name = "account_id")
	private Long accountId;
}
