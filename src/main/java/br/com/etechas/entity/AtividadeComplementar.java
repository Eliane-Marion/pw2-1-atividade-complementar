package br.com.etechas.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Setter
@Getter
@Entity
@Table(name = "AtividadeComplementar")
public class AtividadeComplementar {

    @Id
    private Integer id;

    @Column(name = "nomeAluno")
    private String nomeAluno;

    @Column(name = "tituloAtividade")
    private String tituloAtividade;

    @Column(name = "horasDeclaradas")
    private Integer horasDeclaradas;

    @Column(name = "horasAprovadas")
    private Integer horasAprovadas;

    @Column(name = "status")
    private String status;

    public AtividadeComplementar() {
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setNomeAluno(String nomeAluno) {
        this.nomeAluno = nomeAluno;
    }

    public void setTituloAtividade(String tituloAtividade) {
        this.tituloAtividade = tituloAtividade;
    }

    public void setHorasDeclaradas(Integer horasDeclaradas) {
        this.horasDeclaradas = horasDeclaradas;
    }

    public void setHorasAprovadas(Integer horasAprovadas) {
        this.horasAprovadas = horasAprovadas;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
