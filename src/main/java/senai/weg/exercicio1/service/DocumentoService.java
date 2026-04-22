package senai.weg.exercicio1.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import senai.weg.exercicio1.dto.documento.DocumentoRequest;
import senai.weg.exercicio1.dto.documento.DocumentoResponse;
import senai.weg.exercicio1.mapper.DocumentoMapper;
import senai.weg.exercicio1.model.Documento;
import senai.weg.exercicio1.repository.DocumentoRepository;

@RequiredArgsConstructor
@Service
public class DocumentoService {

    private final DocumentoRepository documentoRepository;
    private final DocumentoMapper documentoMapper;

    public DocumentoResponse create(DocumentoRequest documentoRequest) {

        Documento documento = documentoMapper.toEntity(documentoRequest);

        Documento documentoSalvo = documentoRepository.save(documento);

        DocumentoResponse documentoResponse = documentoMapper.toResponse(documentoSalvo);

        return documentoResponse;

    }

    public List<DocumentoResponse> listAll() {
        List<Documento> documentos = documentoRepository.findAll();

        if (documentos.isEmpty()) {
            throw new RuntimeException("nao existe nenhum documento cadastrado");
        } else {
            List<DocumentoResponse> dtos = new ArrayList<>();

            for (Documento documento : documentos) {
                dtos.add(documentoMapper.toResponse(documento));
            }
            return dtos;
        }

    }

    public DocumentoResponse findById(long id) {

        Documento documento = documentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nao existe nenhum documento com esse id"));

        return documentoMapper.toResponse(documento);
    }

    public DocumentoResponse update(long id) {

        Documento documento = documentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nao existe nenhum documento com esse id"));

        documento.setNumero(documento.getNumero());
        documento.setTipo(documento.getTipo());

        Documento documentoSalvo = documentoRepository.save(documento);

        return documentoMapper.toResponse(documentoSalvo);

    }

    public void delete(long id) {

        Documento documento = documentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nao existe nenhum documento com esse id"));

        documentoRepository.delete(documento);

    }

}
