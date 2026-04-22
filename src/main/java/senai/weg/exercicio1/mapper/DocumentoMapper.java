package senai.weg.exercicio1.mapper;

import org.springframework.stereotype.Component;

import senai.weg.exercicio1.dto.documento.DocumentoRequest;
import senai.weg.exercicio1.dto.documento.DocumentoResponse;
import senai.weg.exercicio1.model.Documento;

@Component
public class DocumentoMapper {

    public Documento toEntity(DocumentoRequest documentoRequest) {
        return new Documento(
                documentoRequest.numero(),
                documentoRequest.tipo());
    }

    public DocumentoResponse toResponse(Documento documento) {
        return new DocumentoResponse(documento.getId(), documento.getNumero(), documento.getTipo());
    }

}
