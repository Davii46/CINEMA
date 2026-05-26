package SENAI.Ipiranga.com.CINEMA.com.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import SENAI.Ipiranga.com.CINEMA.com.Model.Filmes;

public interface FilmesRepository extends JpaRepository<Filmes, Long>{
	
	public List<Filmes>findAllByEmcartazContainingIgnoreCase(String Emcartaz);
	public List<Filmes>findAllByPrevendaContainingIgnoreCase(String Prevenda);
   public List<Filmes>findAllByEmbreveContainingIgnoreCase(String Embreve);
   public List<Filmes>findAllBySessoesContainingIgnoreCase(String Sessoes);
   public Optional<Filmes>findByHorarios(String Horario);
   public Optional<Filmes>findBySalas(String Salas);
}
