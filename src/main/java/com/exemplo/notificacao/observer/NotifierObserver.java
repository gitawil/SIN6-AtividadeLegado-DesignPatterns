package com.exemplo.notificacao.observer;

import com.exemplo.notificacao.model.Pedido;

public interface NotifierObserver {
    void notificar(Pedido pedido);
}