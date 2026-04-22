package senai.weg.exercicio1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import senai.weg.exercicio1.model.Pessoa;

public interface PessoaRepository extends JpaRepository<Pessoa, Long> {

}
