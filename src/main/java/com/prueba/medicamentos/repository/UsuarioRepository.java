/**
 * 
 */
package com.prueba.medicamentos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prueba.medicamentos.entity.Usuario;

/**
 * Implementa repositorio para usuarios
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long>{

	//Busca por nombre
	List<Usuario> findByNombre(String nombre);
}
