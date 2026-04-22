package senai.weg.exercicio1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import senai.weg.exercicio1.model.Documento;

public interface DocumentoRepository extends JpaRepository<Documento, Long> {

}
