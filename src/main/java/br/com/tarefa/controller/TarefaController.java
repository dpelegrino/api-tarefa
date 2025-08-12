package br.com.tarefa.controller;

import br.com.tarefa.dto.TarefaDTO;
import br.com.tarefa.dto.TarefaPageDTO;
import br.com.tarefa.service.TarefaService;
import br.com.tarefa.vo.TarefaVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tarefas")
@RequiredArgsConstructor
public class TarefaController {

  @Autowired
  private TarefaService tarefaService;

  @PostMapping
  @CrossOrigin(origins = "http://localhost:4200")
  public ResponseEntity<?> salvar(@Valid @RequestBody TarefaVO vo) {
    try {
      return ResponseEntity.ok(tarefaService.save(vo));

    } catch (Exception e) {
      throw new RuntimeException(e);
    }
  }

  @DeleteMapping("/{id}")
  @CrossOrigin(origins = "http://localhost:4200")
  public ResponseEntity<?> deletar(@PathVariable Long id) {
    try {
      return ResponseEntity.ok(tarefaService.delete(id));
    } catch (Exception e) {
      throw new RuntimeException(e);
    }
  }
  @GetMapping
  @CrossOrigin(origins = "http://localhost:4200")
  public ResponseEntity<TarefaPageDTO> getTarefasPageable(@RequestParam(required = false) Long idProjeto,
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "3") int size
  ) {
    try {
      return ResponseEntity.ok(tarefaService.getTarefas(idProjeto, page, size));

    } catch (Exception e) {
      throw new RuntimeException(e);
    }
  }
}
