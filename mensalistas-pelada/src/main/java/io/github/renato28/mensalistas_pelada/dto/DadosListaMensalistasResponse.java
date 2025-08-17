package io.github.renato28.mensalistas_pelada.dto;

import io.github.renato28.mensalistas_pelada.model.Mensalista;

public record DadosListaMensalistasResponse(Long id, String nome, String telefone) {
    public DadosListaMensalistasResponse(Mensalista mensalista) {
        this(mensalista.getId(), mensalista.getNome(), mensalista.getTelefone());
    }
}
