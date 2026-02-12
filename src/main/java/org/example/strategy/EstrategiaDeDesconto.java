package org.example.strategy;


import org.example.model.Pedido;

public interface EstrategiaDeDesconto {
    double aplicarDesconto(Pedido pedido);
}