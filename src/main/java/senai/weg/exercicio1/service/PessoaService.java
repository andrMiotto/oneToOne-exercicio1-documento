package senai.weg.exercicio1.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import senai.weg.exercicio1.dto.pessoa.PessoaRequest;
import senai.weg.exercicio1.dto.pessoa.PessoaResponse;
import senai.weg.exercicio1.mapper.PessoaMapper;
import senai.weg.exercicio1.model.Documento;
import senai.weg.exercicio1.model.Pessoa;
import senai.weg.exercicio1.repository.DocumentoRepository;
import senai.weg.exercicio1.repository.PessoaRepository;

@Service
@RequiredArgsConstructor
public class PessoaService {

    private final PessoaRepository pessoaRepository;
    private final PessoaMapper pessoaMapper;
    private final DocumentoRepository documentoRepository;

    public PessoaResponse create(PessoaRequest pessoaRequest) {

        Pessoa pessoa = pessoaMapper.toEntity(pessoaRequest);

        Pessoa pessoaSalva = pessoaRepository.save(pessoa);

        PessoaResponse pessoaResponse = pessoaMapper.toResponse(pessoaSalva);

        return pessoaResponse;

    }

    public List<PessoaResponse> listAll() {
        List<Pessoa> pessoas = pessoaRepository.findAll();

        if (pessoas.isEmpty()) {
            throw new RuntimeException("Nao existe nenhuma pessoa cadastrada");
        } else {
            List<PessoaResponse> dtos = new ArrayList<>();

            for (Pessoa pessoa : pessoas) {
                dtos.add(pessoaMapper.toResponse(pessoa));
            }
            return dtos;
        }

    }

    public PessoaResponse findById(long id) {

        Pessoa pessoa = pessoaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nao existe nenhuma pessoa com esse id"));

        return pessoaMapper.toResponse(pessoa);

    }

    public PessoaResponse update(long id, PessoaRequest pessoaRequest) {

        Pessoa pessoa = pessoaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nao existe nenhuma pessoa com esse id"));

        pessoa.setNome(pessoaRequest.nome());

        Pessoa pessoaSalva = pessoaRepository.save(pessoa);

        return pessoaMapper.toResponse(pessoaSalva);

    }

    public void delete(long id) {

        Pessoa pessoa = pessoaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nao existe nenhuma pessoa com esse id"));

        pessoaRepository.delete(pessoa);

    }

    public PessoaResponse associarDocumento(long pessoaId, long documentoId) {

        Pessoa pessoa = pessoaRepository.findById(pessoaId)
                .orElseThrow(() -> new RuntimeException("Nao existe nenhuma pessoa com esse id"));

        Documento documento = documentoRepository.findById(documentoId)
                .orElseThrow(() -> new RuntimeException("Nao existe nenhum documento com esse id"));

        pessoa.setDocumento(documento);

        Pessoa pessoaSalva = pessoaRepository.save(pessoa);

        return pessoaMapper.toResponse(pessoaSalva);

    }

}
