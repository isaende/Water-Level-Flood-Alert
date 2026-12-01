package br.fiap.isabella564803.service;

import br.fiap.isabella564803.domain.Bairro;
import br.fiap.isabella564803.mapper.BairroMapper;
import br.fiap.isabella564803.repository.BairroRepository;
import br.fiap.isabella564803.repository.TrechoRepository;
import br.fiap.isabella564803.web.dto.BairroDTO;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BairroService {
    private final BairroRepository repository;
    private final TrechoRepository trechoRepository;
    private final BairroMapper mapper;

    public BairroService(BairroRepository repository, TrechoRepository trechoRepository, BairroMapper mapper) {
        this.repository = repository;
        this.trechoRepository = trechoRepository;
        this.mapper = mapper;
    }

    public List<BairroDTO> listar() {
        return repository.findAllByOrderByNomeAsc().stream().map(bairro -> mapper.paraDTO(bairro)).toList();
    }

    public Bairro buscarEntidade(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Bairro não encontrado."));
    }

    public BairroDTO buscarPorId(Long id) {
        return mapper.paraDTO(buscarEntidade(id));
    }

    @Transactional
    public BairroDTO salvar(BairroDTO dto) {

        Bairro bairro = mapper.paraEntidade(dto);
        Bairro aux = repository.save(bairro);

        return mapper.paraDTO(aux);
    }

    @Transactional
    public void excluir(Long id) {

        if (trechoRepository.existsByBairroId(id)) {
            throw new IllegalStateException("Não é possível excluir um bairro que possui trechos cadastrados.");
        }
        repository.deleteById(id);
    }

}
