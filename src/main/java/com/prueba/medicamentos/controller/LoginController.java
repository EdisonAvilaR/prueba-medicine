/**
 * 
 */
package com.prueba.medicamentos.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prueba.medicamentos.entity.Usuario;
import com.prueba.medicamentos.service.UsuarioService;

/**
 * Controlador de login y registros
 */

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class LoginController {

	// Inyecta mediante contructor
	private final UsuarioService userService;
	private final BCryptPasswordEncoder passwordEncoder;

	public LoginController(UsuarioService userService, BCryptPasswordEncoder passwordEncoder) {
		this.userService = userService;
		this.passwordEncoder = passwordEncoder;
	}

	// Registra el usuario cuando no existe
	@PostMapping("/register")
	public ResponseEntity<?> saveUser(@RequestBody Usuario user) {

		try {
			Usuario userSave = userService.userSaveServ(user);

			if (userSave == null) {
				return ResponseEntity.badRequest().body("Error: Usuario no guardado.");
			}
			return ResponseEntity.ok(userSave);
		} catch (Exception e) {
			return ResponseEntity.status(500).body("Error: " + e.getMessage());
		}
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody Usuario loginRequest) {
		
	    if (loginRequest.getNombre() == null || loginRequest.getNombre().trim().isEmpty()
	            || loginRequest.getPassword() == null || loginRequest.getPassword().isEmpty()) {
	    	
	        return ResponseEntity.status(401).body("La contraseña o nombre es obligatorio.");
	    }

	    String nameSearch = loginRequest.getNombre().trim();
	    
	    List<Usuario> userAll = userService.findAllByUser(nameSearch);
	    List<Usuario> userFound = null;
	    if(userAll != null) {
	    	userFound = userAll.stream()
		            .filter(u -> u.getNombre().trim().equalsIgnoreCase(nameSearch))
		            .collect(Collectors.toList());
	    }
	    
	    

	    if (userFound.isEmpty() || userAll == null) {
	        return ResponseEntity.status(401).body("Usuario No existe");
	    }

	    Usuario user = userFound.get(0);
	    boolean passwordValid = false;

	    if(user.getPassword() != null && passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
	    	passwordValid = true;
	    }
	    if (!passwordValid) {
	        return ResponseEntity.status(401).body("Contraseña incorrecta");
	    }

	    return ResponseEntity.ok().body("Usuario econtrado");
	}
}
