package br.com.tarefa.repository;

import br.com.tarefa.entity.Tarefa;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {

  @Query("FROM tarefa t " +
      "WHERE t.projeto.id = :idProjeto " +
      "ORDER BY t.dataCriacao DESC")
  Page<Tarefa> findByProjeto(@Param("idProjeto") Long irProjeto, Pageable pageable);

  @Query("FROM tarefa t " +
      "ORDER BY t.dataCriacao DESC")
  Page<Tarefa> findAll(Pageable pageable);
}
