package senai.weg.exercicio1.dto.pessoa;

import senai.weg.exercicio1.dto.documento.DocumentoResponse;

public record PessoaResponse(

        long id,
        String nome,
        DocumentoResponse documento

) {

}
