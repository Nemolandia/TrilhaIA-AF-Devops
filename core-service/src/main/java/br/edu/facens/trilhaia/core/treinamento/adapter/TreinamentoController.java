package br.edu.facens.trilhaia.core.treinamento.adapter;

import br.edu.facens.trilhaia.core.treinamento.application.AcompanharTreinamentoService;
import br.edu.facens.trilhaia.core.treinamento.application.RegistrarSolicitacaoTreinamentoService;
import br.edu.facens.trilhaia.core.treinamento.domain.Treinamento;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/treinamentos")
public class TreinamentoController {
    record NovoTreinamento(int amostras) {}
    private final RegistrarSolicitacaoTreinamentoService registrar;
    private final AcompanharTreinamentoService acompanhar;

    TreinamentoController(RegistrarSolicitacaoTreinamentoService registrar, AcompanharTreinamentoService acompanhar) {
        this.registrar = registrar; this.acompanhar = acompanhar;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    Treinamento criar(@RequestBody NovoTreinamento r) { return registrar.registrar(r.amostras()); }

    @GetMapping List<Treinamento> listar() { return acompanhar.listar(); }
    @GetMapping("/{id}") Treinamento buscar(@PathVariable UUID id) { return acompanhar.buscar(id); }
}
