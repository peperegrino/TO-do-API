package Entity;

import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity 
public class Tarefa {
	
	
  @Id	
  @GeneratedValue(strategy = GenerationType.AUTO)
  private long id;
  private String nome;
  private String desricao;
  private String status;
  private LocalDate dataInicio;
  private LocalDate dataFim;
  public Tarefa() {
	
  }
  
  
  
  
  
  
  
}
