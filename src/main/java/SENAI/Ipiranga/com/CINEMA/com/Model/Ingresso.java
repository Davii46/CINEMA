package SENAI.Ipiranga.com.CINEMA.com.Model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="ingresso")
public class Ingresso {

	private long id;
	
 String acentos;
 String alimentos;
 String Pagamentos;
 @ManyToOne
 @JsonIgnoreProperties("Ingresso")
 private Filmes filmes;
 
 
 @ManyToOne
 @JsonIgnoreProperties("Ingresso")
 private Usuarios usuario;


 public long getId() {
	return id;
 }


 public void setId(long id) {
	this.id = id;
 }


 public String getAcentos() {
	return acentos;
 }


 public void setAcentos(String acentos) {
	this.acentos = acentos;
 }


 public String getAlimentos() {
	return alimentos;
 }


 public void setAlimentos(String alimentos) {
	this.alimentos = alimentos;
 }


 public String getPagamentos() {
	return Pagamentos;
 }


 public void setPagamentos(String pagamentos) {
	Pagamentos = pagamentos;
 }


 public Filmes getFilmes() {
	return filmes;
 }


 public void setFilmes(Filmes filmes) {
	this.filmes = filmes;
 }


 public Usuarios getUsuario() {
	return usuario;
 }


 public void setUsuario(Usuarios usuario) {
	this.usuario = usuario;
 } 
 
 
 
 
}
