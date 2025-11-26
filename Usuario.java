package Entity;

import DTO.UsuarioDTO;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Usuario {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)

	private long id;
	private String nome;
	@Column(unique = true)
	private String email;
	private String password;
	
	public Usuario() {
		
	}


	public Usuario(UsuarioDTO dto) {
		this.nome = dto.getNome();
		this.email = dto.getEmail();
		this.password = dto.getPassword();
	}


	public Usuario(long id, String nome, String email, String password) {
		super();
		this.id = id;
		this.nome = nome;
		this.email = email;
		this.password = password;
	}
	
	
	

}
