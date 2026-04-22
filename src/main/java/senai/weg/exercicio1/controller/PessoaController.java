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
import senai.weg.exercicio1.dto.pessoa.PessoaRequest;
import senai.weg.exercicio1.dto.pessoa.PessoaResponse;
import senai.weg.exercicio1.service.PessoaService;

@RequiredArgsConstructor
@RestController
@RequestMapping("pessoa")
public class PessoaController {

    private final PessoaService pessoaService;

    @PostMapping("/register")
    public ResponseEntity<PessoaResponse> create(@RequestBody PessoaRequest pessoaRequest) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(pessoaService.create(pessoaRequest));
    }

    @GetMapping("/list")
    public ResponseEntity<List<PessoaResponse>> listAll() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(pessoaService.listAll());
    }

    @GetMapping("/list/{id}")
    public ResponseEntity<PessoaResponse> findById(long id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(pessoaService.findById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<PessoaResponse> update(@PathVariable long id, @RequestBody PessoaRequest pessoaRequest) {

        return ResponseEntity.status(HttpStatus.OK)
                .body(pessoaService.update(id, pessoaRequest));

    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<Void> delete(long id) {
        pessoaService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

    }

    @PutMapping("/{pessoaId}/documento/{documentoId}")
    public ResponseEntity<PessoaResponse> associarDocumento(@PathVariable long pessoaId,
            @PathVariable long documentoId) {

        return ResponseEntity.status(HttpStatus.OK)
                .body(pessoaService.associarDocumento(pessoaId, documentoId));

    }

}
