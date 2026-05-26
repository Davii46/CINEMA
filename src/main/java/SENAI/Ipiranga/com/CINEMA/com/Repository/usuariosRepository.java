package SENAI.Ipiranga.com.CINEMA.com.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import SENAI.Ipiranga.com.CINEMA.com.Model.Usuarios;
import SENAI.Ipiranga.com.CINEMA.com.service.UsuarioService;

@Repository
public interface usuariosRepository {

	public List<Usuarios>findAllByNomeContainigIgnoreCase(String nome);
	public Optional<Usuarios>findByUsuarioAndSenha(String usuario, String Senha);
	public Optional<Usuarios>findByUsuario(String Usuario);
	public UsuarioService save(Usuarios usuario);
	
}
