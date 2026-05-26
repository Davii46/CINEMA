package SENAI.Ipiranga.com.CINEMA.com.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import SENAI.Ipiranga.com.CINEMA.com.Model.Ingresso;

public interface IngressosRepository extends JpaRepository<Ingresso, Long>{

	public List<Ingresso>findAllByAssentosContainingIgnoreCase(String assentos);
	public List<Ingresso>findAllByAlimentosContainingIgnoreCase(String alimentos);
	public Optional<Ingresso>findByPagamentos(String pagamentos);
	
	
}
