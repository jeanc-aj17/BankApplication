package com.devsu.hackerearth.backend.account.model.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PartialAccountDto {
	private String number;
	private String type;
	private Double initialAmount;
	private Boolean isActive;
	private Long clientId;

	public PartialAccountDto(Boolean isActive) {
		this.isActive = isActive;
	}
}
