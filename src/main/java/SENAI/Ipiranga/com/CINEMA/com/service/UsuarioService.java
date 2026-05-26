package SENAI.Ipiranga.com.CINEMA.com.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import SENAI.Ipiranga.com.CINEMA.com.Model.UsuarioLogin;
import SENAI.Ipiranga.com.CINEMA.com.Model.Usuarios;
import SENAI.Ipiranga.com.CINEMA.com.Repository.usuariosRepository;

@Service
public class UsuarioService {
 @Autowired
 
 private usuariosRepository repository;
  public UsuarioService CadastrarUsuarios(Usuarios usuario) {
	  BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
	  String senhaEnconder = encoder .encode(usuario.getSenha());
	  usuario.setSenha(senhaEnconder);
	  return repository.save(usuario);
	  
  }
  public Optional<UsuarioLogin>Logar(Optional<UsuarioLogin>user){
	  
	  BCryptPasswordEncoder enconder = new BCryptPasswordEncoder();
	  Optional<Usuarios> usuario = repository.findByUsuario(user.get().getUsuario());
	  
	  if(usuario.isPresent()) {
		  if(enconder.matches(user.get().getSenha(),usuario.get().getSenha())) {
			  String auth = user.get().getUsuario()+":"+user.get().getSenha();
			  Object authHeader;
			  user.get().setToken(auth);
			  user.get().setId(usuario.get().getId());
			  user.get().setNome(usuario.get().getNome());
			  user.get().setFoto(usuario.get().getFoto());
			  user.get().setTipo(usuario.get().getTipo());
			  return user;
		  }
	  }
	  return null;
  }
	
	
}
