package br.com.tarefa.vo;


import br.com.tarefa.constants.ParametrosPadrao;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.NotNull;

import java.util.Date;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TarefaVO {

  @JsonProperty("titulo")
  @NotNull(message = "O titulo é obrigatório!")
  private String titulo;

  @JsonProperty("descricao")
  private String descricao;

  @JsonProperty("status")
  private String status;

  @JsonProperty("dataCriacao")
  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = ParametrosPadrao.PADRAO_DATA, timezone = ParametrosPadrao.TIMEZONE)
  private Date dataCriacao;

  @JsonProperty("idProjeto")
  @NotNull(message = "O id_projeto é obrigatório!")
  private Long idProjeto;
}
