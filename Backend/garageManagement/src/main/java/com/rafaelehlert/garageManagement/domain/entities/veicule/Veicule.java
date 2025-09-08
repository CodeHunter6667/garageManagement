package com.rafaelehlert.garageManagement.domain.entities.veicule;

import java.util.Objects;

import com.rafaelehlert.garageManagement.domain.enums.VeiculeColor;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "veicules")
public class Veicule {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(columnDefinition = "VARCHAR", length = 50)
	private String model;
	@Column(columnDefinition = "SMALLINT")
	private VeiculeColor color;
	@ManyToOne
	@JoinColumn(name = "brand_id")
	private Brand brand;
	@Column(columnDefinition = "SMALLINT")
	private Integer modelYear;
	@Column(columnDefinition = "SMALLINT")
	private Integer manufactureYear;
	
	public Veicule() {}

	public Veicule(Long id, String model, VeiculeColor color, Brand brand, Integer modelYear, Integer manufactureYear) {
		this.id = id;
		this.model = model;
		this.color = color;
		this.brand = brand;
		this.modelYear = modelYear;
		this.manufactureYear = manufactureYear;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public VeiculeColor getColor() {
		return color;
	}

	public void setColor(VeiculeColor color) {
		this.color = color;
	}

	public Brand getBrand() {
		return brand;
	}

	public void setBrand(Brand brand) {
		this.brand = brand;
	}

	public Integer getModelYear() {
		return modelYear;
	}

	public void setModelYear(Integer modelYear) {
		this.modelYear = modelYear;
	}

	public Integer getManufactureYear() {
		return manufactureYear;
	}

	public void setManufactureYear(Integer manufactureYear) {
		this.manufactureYear = manufactureYear;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Veicule other = (Veicule) obj;
		return Objects.equals(id, other.id);
	}
	
	
}
