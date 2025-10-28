package com.coderhouse.models;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Usuario")
public class Usuario {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
	
@Column(name = "Nombre", nullable=false)
private String nombre;
@Column(name = "Apellido", nullable=false)
private String apellido;
@Column(name = "Usuario", nullable=false, unique = true)
private String usuario;
@Column(name = "Telefono", nullable=false, unique = true)
private int telefono;
@Column(name = "Edad", nullable=false)
private int edad;
@OneToMany(fetch = FetchType.EAGER)
@JoinTable(
		name= "Usuario_registrado",
		joinColumns = @JoinColumn(name = "registro-id"),
		inverseJoinColumns = @JoinColumn(name= "usuario-id")
		)
private List <Registro> registro = new ArrayList<>();


/**
 * 
 */
public Usuario() {
	super();
	// TODO Auto-generated constructor stub
}


public Usuario(String usuario) {
	super();
	this.usuario = usuario;
}


@Override
public String toString() {
	return "Usuario [id=" + id + ", nombre=" + nombre + ", apellido=" + apellido + ", usuario=" + usuario + ", telefono="
			+ telefono + ", edad=" + edad + ", ]";
}

/**
 * @param nombre
 * @param apellido
 */




public Long getId() {
	return id;
}

public Usuario(String nombre, String apellido, int telefono, int edad) {
	super();
	this.nombre = nombre;
	this.apellido = apellido;
	this.telefono = telefono;
	this.edad = edad;
}



public void setId(Long id) {
	this.id = id;
}

public String getNombre() {
	return nombre;
}

public void setNombre(String nombre) {
	this.nombre = nombre;
}

public String getApellido() {
	return apellido;
}

public void setApellido(String apellido) {
	this.apellido = apellido;
}

public String getUsuario() {
	return usuario;
}

public void setUsuario(String usuario) {
	this.usuario = usuario;
}

public int gettelefono() {
	return telefono;
}

public void settelefono(int telefono) {
	this.telefono = telefono;
}

public int getEdad() {
	return edad;
}

public void setEdad(int edad) {
	this.edad = edad;
}

public List<Registro> getRegistro() {
	return registro;
}

public void setRegistro(List<Registro> registro) {
	this.registro = registro;
}


}
