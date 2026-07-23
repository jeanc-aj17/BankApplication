package com.devsu.hackerearth.backend.account.model;

import javax.persistence.*;

import lombok.*;

@MappedSuperclass
@Getter
@Setter
public class Base {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
}
