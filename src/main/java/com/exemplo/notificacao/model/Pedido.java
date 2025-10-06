package com.exemplo.notificacao.model;

import com.exemplo.notificacao.observer.NotifierObserver;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private String cliente;
    private double valor;
    private List<NotifierObserver> observers = new ArrayList<>();

    public Pedido(String cliente, double valor) {
        this.cliente = cliente;
        this.valor = valor;
    }

    public void registrarObserver(NotifierObserver observer) {
        this.observers.add(observer);
    }

    public void removerObserver(NotifierObserver observer) {
        this.observers.remove(observer);
    }

    public void notificarObservers() {
        for (NotifierObserver observer : observers) {
            observer.notificar(this);
        }
    }

    public String getCliente() {
        return cliente;
    }

    public double getValor() {
        return valor;
    }
}