package DTO;

import java.time.LocalDate;

import Entity.status;

import jakarta.validation.constraints.NotBlank;


public class TarefaDTO {

	@NotBlank
	  private long id;
	  private String nome;
	  private String desricao;
	  private String status;
	  private LocalDate dataInicio;
	  private LocalDate dataFim;
	  public TarefaDTO(@NotBlank long id, String nome, String desricao, String status, LocalDate dataInicio,
			LocalDate dataFim) {
		super();
		this.id = id;
		this.nome = nome;
		this.desricao = desricao;
		this.status = status;
		this.dataInicio = dataInicio;
		this.dataFim = dataFim;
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
	  public String getDesricao() {
		  return desricao;
	  }
	  public void setDesricao(String desricao) {
		  this.desricao = desricao;
	  }
	  public String getStatus() {
		  return status;
	  }
	  public void setStatus(String status) {
		  this.status = status;
	  }
	  public LocalDate getDataInicio() {
		  return dataInicio;
	  }
	  public void setDataInicio(LocalDate dataInicio) {
		  this.dataInicio = dataInicio;
	  }
	  public LocalDate getDataFim() {
		  return dataFim;
	  }
	  public void setDataFim(LocalDate dataFim) {
		  this.dataFim = dataFim;
	  }
	
	  
}
