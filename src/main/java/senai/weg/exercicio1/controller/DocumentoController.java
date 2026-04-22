package senai.weg.exercicio1.controller;

import java.util.List;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import senai.weg.exercicio1.dto.documento.DocumentoRequest;
import senai.weg.exercicio1.dto.documento.DocumentoResponse;
import senai.weg.exercicio1.service.DocumentoService;

@RequestMapping("documento")
@RestController
@RequiredArgsConstructor
public class DocumentoController {

    private final DocumentoService documentoService;

    @PostMapping("/register")
    public ResponseEntity<DocumentoResponse> create(@RequestBody DocumentoRequest documentoRequest) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(documentoService.create(documentoRequest));
    }

    @GetMapping("/list")
    public ResponseEntity<List<DocumentoResponse>> listAll() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(documentoService.listAll());
    }

    @GetMapping("/list/{id}")
    public ResponseEntity<DocumentoResponse> findById(long id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(documentoService.findById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<DocumentoResponse> update(@PathVariable long id,
            @RequestBody DocumentoRequest documentoRequest) {

        return ResponseEntity.status(HttpStatus.OK)
                .body(documentoService.update(id));

    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<Void> delete(long id) {
        documentoService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

    }

}
