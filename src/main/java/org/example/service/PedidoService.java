package org.example.service;

import org.example.model.Pedido;
import org.example.model.TipoDesconto;
import org.example.repository.PedidoRepository;
import org.example.strategy.*;

import java.util.List;

public class PedidoService {

    private final PedidoRepository repository;

    public PedidoService(PedidoRepository repository) {
        this.repository = repository;
    }

    public void cadastrarPedido(Pedido pedido) {
        repository.salvar(pedido);
    }

    public List<Pedido> listarPedidos() {
        return repository.listar();
    }

    public Pedido buscarPedido(String id) {
        return repository.buscarPorId(id);
    }

    public boolean removerPedido(String id) {
        return repository.remover(id);
    }

    public double calcularValorComDesconto(Pedido pedido) {

        EstrategiaDeDesconto estrategia = escolherEstrategia(pedido.getTipoDesconto());

        return estrategia.aplicarDesconto(pedido);
    }
    private EstrategiaDeDesconto escolherEstrategia(TipoDesconto tipo) {

        if (tipo == TipoDesconto.CUPOM) return new DescontoCupom();
        if (tipo == TipoDesconto.VIP) return new DescontoVip();
        if (tipo == TipoDesconto.SAZONAL) return new DescontoSazonal();
        if (tipo == TipoDesconto.ANIVERSARIO) return new DescontoAniversario();

        return new DescontoSazonal(); // fallback
    }
}