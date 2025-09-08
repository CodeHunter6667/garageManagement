package com.rafaelehlert.garageManagement.domain.entities.veicule;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "brands")
public class Brand {

	private Long id;
	private String name;
	@OneToMany(mappedBy = "brand")
	private List<Veicule> veicules = new ArrayList<>();
}
