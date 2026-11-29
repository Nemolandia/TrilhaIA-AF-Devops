package br.edu.facens.trilhaia.core;

import br.edu.facens.trilhaia.core.cadastro.application.CadastroRepositorio;
import br.edu.facens.trilhaia.core.cadastro.application.CadastroService;
import br.edu.facens.trilhaia.core.competencia.application.*;
import br.edu.facens.trilhaia.core.treinamento.application.AcompanharTreinamentoService;
import br.edu.facens.trilhaia.core.treinamento.application.RegistrarSolicitacaoTreinamentoService;
import br.edu.facens.trilhaia.core.treinamento.application.TreinamentoRepositorio;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCasesConfig {
    @Bean
    CadastroService cadastroService(CadastroRepositorio repositorio) {
        return new CadastroService(repositorio);
    }

    @Bean
    ClassificacaoService classificacaoService(CadastroService cadastro, ClassificadorCompetencia classificador,
                                              ClassificacaoRepositorio repositorio) {
        return new ClassificacaoService(cadastro, classificador, repositorio);
    }

    @Bean
    AcompanharTreinamentoService acompanharTreinamentoService(TreinamentoRepositorio repositorio) {
        return new AcompanharTreinamentoService(repositorio);
    }

    @Bean
    RegistrarSolicitacaoTreinamentoService registrarSolicitacaoTreinamentoService(TreinamentoRepositorio repositorio) {
        return new RegistrarSolicitacaoTreinamentoService(repositorio);
    }
}
