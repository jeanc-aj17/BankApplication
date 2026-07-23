package com.devsu.hackerearth.backend.client.model.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PartialClientDto {
    private String name;
    private String gender;
    private String address;
    private String phone;
    private Boolean status;

    public PartialClientDto(boolean status) {
        this.status = status;
    }
}
