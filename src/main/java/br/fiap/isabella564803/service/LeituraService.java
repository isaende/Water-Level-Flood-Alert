package br.fiap.isabella564803.service;

import br.fiap.isabella564803.domain.Leitura;
import br.fiap.isabella564803.domain.Trecho;
import br.fiap.isabella564803.mapper.LeituraMapper;
import br.fiap.isabella564803.repository.LeituraRepository;
import br.fiap.isabella564803.web.dto.LeituraDTO;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeituraService {

    private final TrechoService service;
    private final LeituraRepository repo;
    private final LeituraMapper mapper;

    public LeituraService(TrechoService service, LeituraRepository repo, LeituraMapper mapper) {
        this.service = service;
        this.repo = repo;
        this.mapper = mapper;
    }

    public List<LeituraDTO> listar() {
        return repo.findAllByOrderByDataHoraDesc().stream().map(leitura -> mapper.paraDTO(leitura)).toList();
    }

    public LeituraDTO buscarPorId(Long id) {
        Leitura leitura = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Leitura não encontrada."));

        return mapper.paraDTO(leitura);
    }

    @Transactional
    public LeituraDTO salvar(LeituraDTO dto) {

        Trecho trecho = service.buscarEntidade(dto.getTrechoId());
        String status = calcularStatus(dto.getLaminaCm());
        Leitura leitura = mapper.paraEntidade(dto, trecho, status);
        Leitura salva = repo.save(leitura);

        return mapper.paraDTO(salva);
    }

    @Transactional
    public void excluir(Long id) {
        repo.deleteById(id);
    }

    public String calcularStatus(int laminaCm) {

        if (laminaCm >= 16) {
            return "ALERTA";
        }
        if (laminaCm >= 16 / 2) {
            return "ATENCAO";
        }
        return "NORMAL";
    }

}
