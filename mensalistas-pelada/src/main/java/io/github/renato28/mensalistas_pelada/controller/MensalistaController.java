package io.github.renato28.mensalistas_pelada.controller;

import io.github.renato28.mensalistas_pelada.dto.DadosAtualizacaoMensalista;
import io.github.renato28.mensalistas_pelada.dto.DadosCadastroMensalista;
import io.github.renato28.mensalistas_pelada.dto.DadosListaMensalistasResponse;
import io.github.renato28.mensalistas_pelada.dto.DadosMensalistaResponse;
import io.github.renato28.mensalistas_pelada.model.Mensalista;
import io.github.renato28.mensalistas_pelada.service.MensalistaService;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.antlr.v4.runtime.misc.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("api/mensalista")
@RequiredArgsConstructor
public class MensalistaController {

    private final MensalistaService service;

    @PostMapping
    public ResponseEntity<Void> cadastrar(@RequestBody DadosCadastroMensalista dados) {
       service.cadastrar(dados);
       return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizar(@PathVariable("id") Long id, @RequestBody DadosAtualizacaoMensalista dados) {
        service.atualizar(id, dados);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping
    public ResponseEntity<List<DadosListaMensalistasResponse>> listar() {
        List<DadosListaMensalistasResponse> dados = service.listar();
        return ResponseEntity.ok(dados);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DadosMensalistaResponse> buscarPorId(@PathVariable("id") Long id) {
        DadosMensalistaResponse response = service.buscarPorId(id);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable("id") Long id) {
        service.deletar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
