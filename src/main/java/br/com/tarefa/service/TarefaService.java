package br.com.tarefa.service;

import br.com.tarefa.dto.TarefaDTO;
import br.com.tarefa.dto.TarefaPageDTO;
import br.com.tarefa.entity.Projeto;
import br.com.tarefa.entity.Status;
import br.com.tarefa.entity.Tarefa;
import br.com.tarefa.repository.TarefaRepository;
import br.com.tarefa.vo.TarefaVO;

import jakarta.transaction.Transactional;

import mapper.TarefaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TarefaService {

  @Autowired
  private TarefaRepository repository;

  private TarefaMapper mapper = new TarefaMapper();

  @Transactional
  public TarefaDTO save(TarefaVO vo) {
    Tarefa tarefa = new Tarefa();
    tarefa.setTitulo(vo.getTitulo());
    tarefa.setDescricao(vo.getDescricao());
    tarefa.setStatus(Status.valueOf(vo.getStatus()));
    tarefa.setDataCriacao(vo.getDataCriacao());

    Projeto projeto = new Projeto();
    projeto.setId(vo.getIdProjeto());

    tarefa.setProjeto(projeto);
    tarefa = repository.save(tarefa);

    return mapper.mapToDTO(tarefa);
  }

  public TarefaDTO delete(Long id) {
    Tarefa tarefa = repository.findById(id).orElse(null);
    repository.delete(tarefa);
    return mapper.mapToDTO(tarefa);
  }

  public TarefaPageDTO getTarefas(Long idProjeto, int page, int size) {
    Pageable paging = PageRequest.of(page, size);

    Page<Tarefa> pageTar;

    if (idProjeto == null)
      pageTar = repository.findAll(paging);
    else
      pageTar = repository.findByProjeto(idProjeto, paging);

    List<TarefaDTO> tarefas = pageTar.get().map(mapper::mapToDTO).collect(Collectors.toList());

    return new TarefaPageDTO(tarefas, pageTar.getTotalElements(), pageTar.getTotalPages());
  }

}
