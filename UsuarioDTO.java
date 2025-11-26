package DTO;
port java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import Entity.Usuario;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
public class UsuarioDTO {
	
	@NotBlank
	private long id;
	@NotBlank(message = "Digite um nome valido")
	private String nome;
	@NotBlank(message = "Digite um email valido") @Email
	@Column(unique = true)
	private String email;
	@Size(min = 6, max = 20)
	private String password;
	public UsuarioDTO() {
		
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	

}
