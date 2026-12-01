package br.fiap.isabella564803.repository;

import br.fiap.isabella564803.domain.Trecho;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TrechoRepository extends JpaRepository<Trecho, Long> {

    List<Trecho> findAllByOrderByBairroNomeAscLogradouroAsc();
    List<Trecho> findByBairroIdOrderByLogradouroAsc(Long bairroId);
    boolean existsByBairroId(Long bairroId);

}
