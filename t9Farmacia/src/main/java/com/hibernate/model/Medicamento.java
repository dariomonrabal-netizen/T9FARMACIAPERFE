package com.hibernate.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;


@Entity
@Table(name = "medicamentos")
public class Medicamento {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "idMedicamentos")
	private int id;

	@Column(name = "nombre")
	private String nombre;

	@Column(name = "formato")
	private int formato;

	@Column(name = "caducidad")
	private String caducidad;
	
	@Column(name = "stock")
	private boolean stock;
	
	public Medicamento() {
		super();
	}

	public Medicamento(String nombre, int formato, String caducidad ,boolean stock) {
		super();
		this.nombre = nombre;
		this.formato = formato;
		this.caducidad = caducidad;
		this.stock = stock;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getFormato() {
		return formato;
	}

	public void setFormato(int formato) {
		this.formato = formato;
	}

	public String getCaducidad() {
		return caducidad;
	}

	public void setCaducidad(String caducidad) {
		this.caducidad = caducidad;
	}

	public boolean getStock() {
		return stock;
	}

	public void setStock(boolean stock) {
		this.stock = stock;
	}
}
