package com.coderhouse.models;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Registro")
public class Registro {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name = "Usuario", nullable=false, unique = true)
	private String usuario;
	@Column(name = "Nombre", nullable=false)
	private String nombre;
	@Column(name = "Edad", nullable=false, unique=true)
	private int edad;
	@Column(name = "Telefono", nullable=false, unique=true)
	private int telefono;
	@OneToMany(mappedBy= "registro", fetch = FetchType.EAGER)
	
	private List <Usuario> registro = new ArrayList<>();
	
	
	
	
	/**
	 * 
	 */
	public Registro() {
		super();
		// TODO Auto-generated constructor stub
	}




	/**
	 * @param usuario
	 */
	




	public Long getId() {
		return id;
	}




	/**
	 * @param nombre
	 * @param edad
	 * @param telefono
	 */
	public Registro(String nombre, int edad, int telefono) {
		super();
		this.nombre = nombre;
		this.edad = edad;
		this.telefono = telefono;
	}




	public void setId(Long id) {
		this.id = id;
	}




	public String getUsuario() {
		return usuario;
	}




	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}




	public String getNombre() {
		return nombre;
	}




	public void setNombre(String nombre) {
		this.nombre = nombre;
	}




	public int getEdad() {
		return edad;
	}




	public void setEdad(int edad) {
		this.edad = edad;
	}




	public int getTelefono() {
		return telefono;
	}




	public void setTelefono(int telefono) {
		this.telefono = telefono;
	}




	public List<Usuario> getRegistro() {
		return registro;
	}




	public void setRegistro(List<Usuario> registro) {
		this.registro = registro;
	}




	@Override
	public String toString() {
		return "Registro [id=" + id + ", usuario=" + usuario + ", nombre=" + nombre + ", edad=" + edad + ", telefono="
				+ telefono + ", registro=" + registro + "]";
	}




	}
	

	
	

