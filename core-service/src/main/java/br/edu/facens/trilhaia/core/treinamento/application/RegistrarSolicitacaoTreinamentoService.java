package br.edu.facens.trilhaia.core.treinamento.application;

import br.edu.facens.trilhaia.core.treinamento.domain.Treinamento;

/** Registra uma solicitação para que seu andamento possa ser acompanhado (RF05). */
public class RegistrarSolicitacaoTreinamentoService {
    private final TreinamentoRepositorio repositorio;

    public RegistrarSolicitacaoTreinamentoService(TreinamentoRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public Treinamento registrar(int amostras) {
        return repositorio.salvar(Treinamento.novo(amostras));
    }
}
