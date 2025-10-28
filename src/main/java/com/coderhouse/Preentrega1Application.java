package com.coderhouse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.coderhouse.dao.Dao;
import com.coderhouse.models.Registro;
import com.coderhouse.models.Usuario;


@SpringBootApplication
public class Preentrega1Application implements CommandLineRunner{
	@Autowired
	private Dao da;

	public static void main(String[] args) {
		SpringApplication.run(Preentrega1Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		
		try {
			Registro signin= new Registro("Manuel",1142313112, 24);
			Usuario usuario= new Usuario("Manuel_24");
			
			da.persistirusuario(signin);
			da.persistirusuario(usuario);
			
			
			
		}catch(Exception err){
			err.getMessage();
			
		}
		
	}


	
	
}

