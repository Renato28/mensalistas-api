package io.github.renato28.mensalistas_pelada.model;

import io.github.renato28.mensalistas_pelada.dto.DadosAtualizacaoMensalista;
import io.github.renato28.mensalistas_pelada.dto.DadosCadastroMensalista;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "mensalistas")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Mensalista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String telefone;


    public Mensalista(DadosCadastroMensalista dados) {
        this.nome = dados.nome();
        this.telefone = dados.telefone();
    }

    public Mensalista(DadosAtualizacaoMensalista dados) {
        this.nome = dados.nome();
        this.telefone = dados.telefone();
    }
}
