package com.exemplo.notificacao.service;

import com.exemplo.notificacao.model.Pedido;
import com.exemplo.notificacao.observer.NotifierObserver;
import org.springframework.stereotype.Service;

@Service
public class PushService implements NotifierObserver {
    @Override
    public void notificar(Pedido pedido) {
        // --- ALTERAÇÃO AQUI ---
        // Formatando a mensagem para incluir o valor do pedido
        System.out.println(String.format(
            "Enviando push notification para %s (Pedido no valor de R$ %.2f)",
            pedido.getCliente(),
            pedido.getValor()
        ));
    }
}