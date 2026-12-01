package br.fiap.isabella564803.web.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class TrechoDTO{
    private Long id;

    @NotBlank(message = "É necessário informar o logradouro")
    private String logradouro;

    @NotBlank(message = "Selecione o tipo de calçada")
    private String tipoCalcada;

    @NotNull(message = "É necessário a altitude")
    @Min(value = 0, message = "A altitude deve ser maior que 0m")
    @Max(value = 2000, message = "A altitudo deve ser menor que 0m")
    private Integer altitude;

    @NotNull(message = "É necessário selecionar o bairro")
    private Long bairroId;
    private String bairroNome;
}
