package com.exemplo.notificacao.service;

import org.springframework.stereotype.Service;

import com.exemplo.notificacao.model.Pedido;
import com.exemplo.notificacao.observer.NotifierObserver;

@Service
public class EmailService implements NotifierObserver {
    @Override
    public void notificar(Pedido pedido) {
        // --- ALTERAÇÃO AQUI ---
        // 1. Criando um e-mail fictício a partir do nome do cliente
        String emailFicticio = pedido.getCliente().toLowerCase() + "@emailficticio.com";

        // 2. Formatando a mensagem para incluir o e-mail e o valor
        System.out.println(String.format(
            "Enviando e-mail para: %s sobre o pedido no valor de R$ %.2f",
            emailFicticio,
            pedido.getValor()
        ));
    }
}