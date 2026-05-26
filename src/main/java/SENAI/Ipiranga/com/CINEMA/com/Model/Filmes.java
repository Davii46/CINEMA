package SENAI.Ipiranga.com.CINEMA.com.Model;

import java.sql.Date;

import org.hibernate.annotations.ManyToAny;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;


@Entity
@Table(name="Filmes")
public class Filmes {

@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)

  private long id;
  
  String Emcartaz;
  String prevenda;
  String Embreve;
  String Sessoes;
  String Horarios;
  String Salas;
  @Temporal(TemporalType.TIMESTAMP)
  private Date data= new java.sql.Date(System.currentTimeMillis());
  
  @ManyToOne
  @JsonIgnoreProperties("ingresso")
  private Ingresso ingresso;
  
  @ManyToOne
  @JsonIgnoreProperties("usuario")
 private Usuarios usuario;
	
	
}
