package com.joao.trabalhobackend.controller;

import com.joao.trabalhobackend.model.Tarefa;
import com.joao.trabalhobackend.repository.TarefaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {
	
	private final TarefaRepository repo;
	
	public TarefaController(TarefaRepository repo) {
	    this.repo = repo;
	}
	
	@GetMapping
	public List<Tarefa> listar() {
	    return repo.findAll();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Tarefa> buscar(@PathVariable Long id) {
	    return repo.findById(id)
	      .map(ResponseEntity::ok)
	      .orElse(ResponseEntity.notFound().build());
	}
	
	@PostMapping
	public ResponseEntity<Tarefa> criar(@RequestBody Tarefa t) {
	    return ResponseEntity.ok(repo.save(t));
	}
	
	@PutMapping("/{id}")
	  public ResponseEntity<Tarefa> atualizar(@PathVariable Long id, @RequestBody Tarefa t) {
	    return repo.findById(id)
	      .map(existente -> {
	        existente.setNome(t.getNome());
	        existente.setDataEntrega(t.getDataEntrega());
	        existente.setResponsavel(t.getResponsavel());
	        return ResponseEntity.ok(repo.save(existente));
	      })
	      .orElse(ResponseEntity.notFound().build());
	  }


	@DeleteMapping("/{id}")
	public ResponseEntity<Void> remover(@PathVariable Long id) {
		if (!repo.existsById(id)) return ResponseEntity.notFound().build();
			repo.deleteById(id);
		return ResponseEntity.noContent().build();
	}

	
	
}