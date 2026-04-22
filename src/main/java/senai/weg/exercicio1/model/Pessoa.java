package senai.weg.exercicio1.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Pessoa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    String nome;

    @OneToOne(cascade = CascadeType.ALL)
    Documento documento;

    public Pessoa(String nome) {
        this.nome = nome;
    }

    public Pessoa(String nome, Documento documento) {
        this.nome = nome;
        this.documento = documento;
    }

}
