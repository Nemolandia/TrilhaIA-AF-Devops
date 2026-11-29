package br.edu.facens.trilhaia.core.treinamento.adapter;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface TreinamentoJpa extends JpaRepository<TreinamentoEntity, UUID> {
}
