package br.fiap.isabella564803.service;

import br.fiap.isabella564803.domain.Bairro;
import br.fiap.isabella564803.domain.Trecho;
import br.fiap.isabella564803.mapper.TrechoMapper;
import br.fiap.isabella564803.repository.LeituraRepository;
import br.fiap.isabella564803.repository.TrechoRepository;
import br.fiap.isabella564803.web.dto.TrechoDTO;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrechoService {
    private final TrechoRepository repo;
    private final LeituraRepository leituraRepo;
    private final BairroService bairroService;
    private final TrechoMapper mapper;

    public TrechoService(TrechoRepository repo, LeituraRepository leituraRepo, BairroService bairroService, TrechoMapper mapper) {
        this.repo = repo;
        this.leituraRepo = leituraRepo;
        this.bairroService = bairroService;
        this.mapper = mapper;
    }

    public List<TrechoDTO> listar() {
        return repo.findAllByOrderByBairroNomeAscLogradouroAsc().stream().map(trecho -> mapper.paraDTO(trecho)).toList();
    }

    public Trecho buscarEntidade(Long id) {
        return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Trecho não encontrado."));
    }

    public TrechoDTO buscarPorId(Long id) {
        return mapper.paraDTO(buscarEntidade(id));
    }

    @Transactional
    public TrechoDTO salvar(TrechoDTO dto) {

        Bairro bairro = bairroService.buscarEntidade(dto.getBairroId());
        Trecho trecho = mapper.paraEntidade(dto, bairro);
        Trecho aux = repo.save(trecho);

        return mapper.paraDTO(aux);
    }

    @Transactional
    public void excluir(Long id) {

        if (leituraRepo.existsByTrechoId(id)) {
            throw new IllegalStateException("Não é possível excluir um trecho que possui leituras registradas.");
        }
        repo.deleteById(id);

    }








}
