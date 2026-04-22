package senai.weg.exercicio1.dto.pessoa;

import senai.weg.exercicio1.dto.documento.DocumentoRequest;

public record PessoaRequest(

        String nome,
        DocumentoRequest documento

) {

}
