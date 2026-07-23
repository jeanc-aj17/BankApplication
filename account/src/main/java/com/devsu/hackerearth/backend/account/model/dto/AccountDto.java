package com.devsu.hackerearth.backend.account.model.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountDto {

	private Long id;
	private String number;
	private String type;
	private Double initialAmount;
	private Boolean isActive;
	private Long clientId;
}
