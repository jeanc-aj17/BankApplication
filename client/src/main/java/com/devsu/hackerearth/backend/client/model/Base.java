package com.devsu.hackerearth.backend.client.model;

import javax.persistence.*;

import lombok.*;

@Getter
@Setter
@MappedSuperclass
public class Base {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
}
