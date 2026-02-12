package org.example.strategy;

import org.example.model.Pedido;

public class DescontoCupom implements EstrategiaDeDesconto {
    @Override
    public double aplicarDesconto(Pedido pedido) {
        return pedido.getValorBruto() * 0.90;
    }
}