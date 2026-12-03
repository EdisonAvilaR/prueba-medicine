/**
 * 
 */
package com.prueba.medicamentos.service;

import java.util.List;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.prueba.medicamentos.entity.Usuario;
import com.prueba.medicamentos.repository.UsuarioRepository;

/**
 * 
 */
@Service
public class UsuarioService{
	
	
	//Inyecta mediante constructor
	private UsuarioRepository useRepo;
	private BCryptPasswordEncoder passwordEncoder;
	
	public UsuarioService(UsuarioRepository useRepo, BCryptPasswordEncoder passwordEncoder) {
		this.useRepo = useRepo;
		this.passwordEncoder = passwordEncoder;
	}
	/**
	 * Guarda los usuarios
	 * @return 
	 */
	public Usuario userSaveServ(Usuario user) {
		
		try {
			boolean isEmptyPwd = false; 

			if(user.getPassword() == null && user.getPassword().trim().isEmpty()) {
				isEmptyPwd = true;
			}
			if (isEmptyPwd) {
				 throw new IllegalArgumentException("La contraseña es obligatoria para regitrarse");
			}

			if (user.getPassword() != null && !user.getPassword().trim().isEmpty()) {
				if (!user.getPassword().startsWith("$2a$") && !user.getPassword().startsWith("$2b$")) {
					String passwordHasheada = passwordEncoder.encode(user.getPassword());
					user.setPassword(passwordHasheada);
				}
			}

			boolean isExistUser = false;
			if (user.getNombre() != null && !user.getNombre().trim().isEmpty()) {
				
				isExistUser = useRepo.findByNombre(user.getNombre().trim()).size() > 1;
				
			}

			if (isExistUser) {
				throw new IllegalArgumentException("El nombre de usuario ya está registrado.");
			} 

			return useRepo.save(user);

		} catch (Exception e) {
			throw e;
		}
	}
	
	
	public List<Usuario> findAllByUser(String user) {
		return useRepo.findByNombre(user.trim());
	}

}
