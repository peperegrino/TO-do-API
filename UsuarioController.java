package Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Service.UsuarioService;

@RestController
@RequestMapping("Usuario")
public class UsuarioController {
	
	@Autowired
	UsuarioService usuarioService;
	
	public ResponseEntity<?> createdUser( @Valid @RequestBody UsuarioDTO dto){
		
		
	}
}


	

