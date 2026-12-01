package br.fiap.isabella564803.web.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class LeituraDTO{
private Long id;

@NotNull(message = "É preciso selecionar um trecho")
private Long trechoId;
private String trechoDescricao;

@NotNull(message = "É preciso informar a data e a hora")
@PastOrPresent(message = "Não é possível cadastrar uma data no futuro")
private LocalDateTime dataHora;

@NotNull(message = "É preciso informar a lâmina de água")
@Min(value = 0, message = "A lamina não pode ser menor que 0cm")
@Max(value = 300, message = "A lâmina não pode passar de 300cm")
private Integer laminaCm;
private String status;
}
