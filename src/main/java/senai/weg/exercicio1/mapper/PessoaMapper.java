package senai.weg.exercicio1.mapper;

import org.springframework.stereotype.Component;

import senai.weg.exercicio1.dto.pessoa.PessoaRequest;
import senai.weg.exercicio1.dto.pessoa.PessoaResponse;
import senai.weg.exercicio1.model.Pessoa;

@Component
public class PessoaMapper {

    private DocumentoMapper documentoMapper = new DocumentoMapper();

    public Pessoa toEntity(PessoaRequest pessoaRequest) {
        if (pessoaRequest.documento() != null) {
            return new Pessoa(pessoaRequest.nome(), documentoMapper.toEntity(pessoaRequest.documento()));
        }
        return new Pessoa(pessoaRequest.nome());
    }

    public PessoaResponse toResponse(Pessoa pessoa) {

        return new PessoaResponse(pessoa.getId(), pessoa.getNome(),
                pessoa.getDocumento() != null ? documentoMapper.toResponse(pessoa.getDocumento()) : null);
    }

}
