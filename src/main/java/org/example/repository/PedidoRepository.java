package org.example.repository;

import org.example.model.Pedido;

import java.util.ArrayList;
import java.util.List;

public class PedidoRepository {

    private final List<Pedido> pedidos = new ArrayList<>();

    public void salvar(Pedido pedido) {
        pedidos.add(pedido);
    }

    public List<Pedido> listar() {
        return pedidos;
    }

    public Pedido buscarPorId(String id) {
        for (Pedido p : pedidos) {
            if (p.getId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    public boolean remover(String id) {
        Pedido pedido = buscarPorId(id);
        if (pedido != null) {
            pedidos.remove(pedido);
            return true;
        }
        return false;
    }
}