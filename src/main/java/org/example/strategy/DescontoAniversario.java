package org.example.strategy;

import org.example.model.Pedido;

public class DescontoAniversario implements EstrategiaDeDesconto {
    @Override
    public double aplicarDesconto(Pedido pedido) {
        return pedido.getValorBruto() * 0.80;
    }
}