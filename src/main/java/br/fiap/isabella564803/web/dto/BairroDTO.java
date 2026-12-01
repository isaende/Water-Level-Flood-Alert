package br.fiap.isabella564803.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class BairroDTO{
    private Long id;

    @NotBlank(message = "É necessário informar o nome do bairro.")
    @Size(max = 80, message = "O nome deve ter no máximo 80 caracteres")
    private String nome;
    private String zona;
    private Boolean possuiPiscinao;

}
