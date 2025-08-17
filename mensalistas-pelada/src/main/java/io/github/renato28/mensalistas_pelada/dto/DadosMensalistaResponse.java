package io.github.renato28.mensalistas_pelada.dto;

import io.github.renato28.mensalistas_pelada.model.Mensalista;

public record DadosMensalistaResponse(Long id, String nome, String telefone) {
    public DadosMensalistaResponse(Mensalista mensalista) {
        this(mensalista.getId(), mensalista.getNome(), mensalista.getNome());
    }
}
