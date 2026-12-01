package br.fiap.isabella564803.mapper;

import br.fiap.isabella564803.domain.Bairro;
import br.fiap.isabella564803.domain.Trecho;
import br.fiap.isabella564803.web.dto.TrechoDTO;
import org.springframework.stereotype.Component;

@Component
public class TrechoMapper{
    public Trecho paraEntidade(TrechoDTO dto, Bairro bairro){

        Trecho trecho = new Trecho();
        trecho.setId(dto.getId());
        trecho.setLogradouro(dto.getLogradouro());
        trecho.setTipoCalcada(dto.getTipoCalcada());
        trecho.setAltitude(dto.getAltitude());
        trecho.setBairro(bairro);

        return trecho;
    }

    public TrechoDTO paraDTO(Trecho trecho){

        TrechoDTO dto = new TrechoDTO();
        dto.setId(trecho.getId());
        dto.setLogradouro(trecho.getLogradouro());
        dto.setTipoCalcada(trecho.getTipoCalcada());
        dto.setAltitude(trecho.getAltitude());
        dto.setBairroId(trecho.getBairro().getId());
        dto.setBairroNome(trecho.getBairro().getNome());

        return dto;
    }
}
