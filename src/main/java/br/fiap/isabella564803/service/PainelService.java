package br.fiap.isabella564803.service;

import br.fiap.isabella564803.domain.Leitura;
import br.fiap.isabella564803.domain.Trecho;
import br.fiap.isabella564803.repository.LeituraRepository;
import br.fiap.isabella564803.repository.TrechoRepository;
import br.fiap.isabella564803.web.dto.PainelItemDTO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PainelService {
    private final TrechoRepository trechoRepository;
    private final LeituraRepository leituraRepository;

    public PainelService(TrechoRepository trechoRepository, LeituraRepository leituraRepository) {
        this.trechoRepository = trechoRepository;
        this.leituraRepository = leituraRepository;
    }

    public List<PainelItemDTO> montarPainel (Long bairroId){
        List<Trecho> trechos = trechoRepository.findByBairroIdOrderByLogradouroAsc(bairroId);

        return trechos.stream().map(trecho -> {
            PainelItemDTO dto = new PainelItemDTO();
            dto.setLogradouro(trecho.getLogradouro());
            dto.setTipoCalcada(trecho.getTipoCalcada());
            dto.setAltitude(trecho.getAltitude());

            Optional<Leitura> ultimaLeitura = leituraRepository.findFirstByTrechoIdOrderByDataHoraDesc(trecho.getId());

            if (ultimaLeitura.isPresent()) {
                dto.setUltimaLamina(ultimaLeitura.get().getLaminaCm());
                dto.setUltimoStatus(ultimaLeitura.get().getStatus());
            } else {
                dto.setUltimaLamina(null);
                dto.setUltimoStatus(null);
            }
            return dto;
        }).toList();
    }
}
