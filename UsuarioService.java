package Service;
import org.springframework.stereotype.Service;

import DTO.UsuarioDTO;
import Entity.Usuario;
import Repository.Usuariorepository;

@Service
public class UsuarioService {
	
	private final Usuariorepository usuarioRepository;
	
	
	
	public UsuarioService(Usuariorepository usuarioRepository) {
		this.usuarioRepository = usuarioRepository;
	}



	public UsuarioDTO criarUsuario(UsuarioDTO dto) {
		Usuario user = new Usuario(dto);
				usuarioRepository.save(user);
				UsuarioDTO udto = new UsuarioDTO();
		
		return udto; 
	}

}
