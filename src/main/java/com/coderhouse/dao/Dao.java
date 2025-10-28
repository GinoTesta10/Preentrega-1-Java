package com.coderhouse.dao;

import org.springframework.stereotype.Service;

import com.coderhouse.models.Registro;
import com.coderhouse.models.Usuario;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Service
public class Dao {
	@PersistenceContext
private EntityManager em;

	@Transactional
public void persistirusuario(Usuario usuario) {
	em.persist(usuario);
}
	@Transactional
public void persistirusuario(Registro registro) {
	em.persist(registro);
}
}
