package com.exemplo.notificacao.service;

import com.exemplo.notificacao.model.Pedido;
import com.exemplo.notificacao.observer.NotifierObserver;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PedidoService {

    private final List<NotifierObserver> observers;

    public PedidoService(List<NotifierObserver> observers) {
        this.observers = observers;
    }

    public void criarPedido(String cliente, double valor) {
        Pedido pedido = new Pedido(cliente, valor);
        System.out.println("Pedido criado para o cliente: " + cliente);

        observers.forEach(pedido::registrarObserver);

        pedido.notificarObservers();
    }
}