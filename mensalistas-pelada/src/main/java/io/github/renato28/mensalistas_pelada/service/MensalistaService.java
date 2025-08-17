package io.github.renato28.mensalistas_pelada.service;

import io.github.renato28.mensalistas_pelada.dto.DadosAtualizacaoMensalista;
import io.github.renato28.mensalistas_pelada.dto.DadosCadastroMensalista;
import io.github.renato28.mensalistas_pelada.dto.DadosListaMensalistasResponse;
import io.github.renato28.mensalistas_pelada.dto.DadosMensalistaResponse;
import io.github.renato28.mensalistas_pelada.model.Mensalista;
import io.github.renato28.mensalistas_pelada.repository.MensalistaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MensalistaService {

    @Autowired
    private MensalistaRepository repository;

    public void cadastrar(DadosCadastroMensalista dados) {
        repository.save(new Mensalista(dados));
    }

    //SELECT * FROM MENSALISTA WHERE ID = :id

    public DadosMensalistaResponse buscarPorId(Long id) {
        return repository.
                findById(id)
                .map(DadosMensalistaResponse::new)
                .orElseThrow(() -> new EntityNotFoundException("Mensalista não encontrado"));
    }

    public void atualizar(Long id, DadosAtualizacaoMensalista dados) {

        Mensalista mensalista = repository.
                findById(id).orElseThrow(() ->
                        new EntityNotFoundException("Mensalista não encontrado"));
        mensalista.setNome(dados.nome());
        mensalista.setTelefone(dados.telefone());
        repository.save(mensalista);
    }

    public void deletar(Long id) {
        repository.
                findById(id).orElseThrow(() ->
                        new EntityNotFoundException("Mensalista não encontrado"));
        repository.deleteById(id);
    }

    public List<DadosListaMensalistasResponse> listar() {
        return repository.findAll()
                .stream()
                .map(DadosListaMensalistasResponse::new)
                .toList();
    }
}
