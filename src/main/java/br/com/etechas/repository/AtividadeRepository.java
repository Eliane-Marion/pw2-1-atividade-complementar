package br.com.etechas.repository;

import br.com.etechas.entity.AtividadeComplementar;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AtividadeRepository extends JpaRepository<AtividadeComplementar, Integer> {
}
