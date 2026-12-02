package br.com.etechas.controller;

import br.com.etechas.entity.AtividadeComplementar;
import br.com.etechas.repository.AtividadeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/atividades")
@CrossOrigin
public class AtividadeController {
    @Autowired
    private AtividadeRepository repository;



    @GetMapping
    public List<AtividadeComplementar> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AtividadeComplementar> buscar(@PathVariable Integer id) {
        Optional<AtividadeComplementar> atividade = repository.findById(id);

        if (atividade.isPresent()) {
            return ResponseEntity.ok(atividade.get());
        }

        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<?> cadastrar(@RequestBody AtividadeComplementar atividade) {
        if (atividade.getId() == null ||
            atividade.getNomeAluno() == null ||
            atividade.getTituloAtividade() == null ||
            atividade.getHorasDeclaradas() == null ||
            atividade.getHorasDeclaradas() < 0) {
            return ResponseEntity.badRequest().body("Preencha os dados corretamente.");
        }

        if (repository.existsById(atividade.getId())) {
            return ResponseEntity.badRequest().body("Ja existe uma atividade com esse ID.");
        }

        atividade.setHorasAprovadas(0);
        atividade.setStatus("PENDENTE");

        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(atividade));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(
            @PathVariable Integer id,
            @RequestBody AtividadeComplementar dados) {

        Optional<AtividadeComplementar> resultado = repository.findById(id);

        if (resultado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        AtividadeComplementar atividade = resultado.get();

        if (!"PENDENTE".equals(atividade.getStatus())) {
            return ResponseEntity.badRequest().body("Nao e possivel editar uma atividade ja avaliada.");
        }

        if (dados.getNomeAluno() == null ||
            dados.getTituloAtividade() == null ||
            dados.getHorasDeclaradas() == null ||
            dados.getHorasDeclaradas() < 0) {
            return ResponseEntity.badRequest().body("Preencha os dados corretamente.");
        }

        atividade.setNomeAluno(dados.getNomeAluno());
        atividade.setTituloAtividade(dados.getTituloAtividade());
        atividade.setHorasDeclaradas(dados.getHorasDeclaradas());

        return ResponseEntity.ok(repository.save(atividade));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> excluir(@PathVariable Integer id) {
        Optional<AtividadeComplementar> resultado = repository.findById(id);

        if (resultado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        if (!"PENDENTE".equals(resultado.get().getStatus())) {
            return ResponseEntity.badRequest().body("Nao e possivel excluir uma atividade ja avaliada.");
        }

        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/avaliar")
    public ResponseEntity<?> avaliar(
            @PathVariable Integer id,
            @RequestBody AvaliacaoRequest dados) {

        Optional<AtividadeComplementar> resultado = repository.findById(id);

        if (resultado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        AtividadeComplementar atividade = resultado.get();

        if (!"PENDENTE".equals(atividade.getStatus())) {
            return ResponseEntity.badRequest().body("Esta atividade ja foi avaliada.");
        }

        if (dados.getAprovada() == null) {
            return ResponseEntity.badRequest().body("Informe se a atividade foi aprovada.");
        }

        if (dados.getAprovada()) {
            if (dados.getHorasAprovadas() == null ||
                dados.getHorasAprovadas() < 0 ||
                dados.getHorasAprovadas() > atividade.getHorasDeclaradas()) {
                return ResponseEntity.badRequest().body("Quantidade de horas invalida.");
            }

            atividade.setHorasAprovadas(dados.getHorasAprovadas());
            atividade.setStatus("DEFERIDA");
        } else {
            atividade.setHorasAprovadas(0);
            atividade.setStatus("INDEFERIDA");
        }

        return ResponseEntity.ok(repository.save(atividade));
    }

    public static class AvaliacaoRequest {
        private Boolean aprovada;
        private Integer horasAprovadas;

        public Boolean getAprovada() {
            return aprovada;
        }

        public void setAprovada(Boolean aprovada) {
            this.aprovada = aprovada;
        }

        public Integer getHorasAprovadas() {
            return horasAprovadas;
        }

        public void setHorasAprovadas(Integer horasAprovadas) {
            this.horasAprovadas = horasAprovadas;
        }
    }
}
