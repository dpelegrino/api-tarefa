package mapper;

import br.com.tarefa.dto.TarefaDTO;
import br.com.tarefa.entity.Tarefa;
import org.springframework.stereotype.Component;

@Component
public class TarefaMapper {

  public TarefaDTO mapToDTO(Tarefa tarefa) {
    return new TarefaDTO(tarefa.getId(), tarefa.getTitulo(), tarefa.getDescricao(), tarefa.getStatus().name(), tarefa.getDataCriacao(), tarefa.getProjeto().getNome());
  }
}
