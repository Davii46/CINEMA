package SENAI.Ipiranga.com.CINEMA.com.Model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="usuarioLogin")
public class UsuarioLogin {
	@Id 
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	
	private long id;
	
	private String nome;
	private String usuario;
	private String senha;
	private String foto;
	private String tipo; 
	private String token;
	@OneToMany(mappedBy="usuario", cascade = CascadeType.REMOVE)
	@JsonIgnoreProperties("usuario")
	private List<Ingresso> Ingresso;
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
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public String getSenha() {
		return senha;
	}
	public void setSenha(String senha) {
		this.senha = senha;
	}
	public String getFoto() {
		return foto;
	}
	public void setFoto(String foto) {
		this.foto = foto;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String authHeader) {
		token = authHeader;
	}
	public List<Ingresso> getIngresso() {
		return Ingresso;
	}
	public void setIngresso(List<Ingresso> ingresso) {
		Ingresso = ingresso;
	}
		
	}
	
	

	