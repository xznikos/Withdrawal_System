package models.entities;

import models.exceptions.MainException;

public class Account {
    private Integer number;
    private String name;
    private Double saldo;
    private Double limiteSaque;

    public Account() {
    }

    public Account(Integer number, String name, Double saldo, Double limiteSaque) {
        this.number = number;
        this.name = name;
        this.saldo = saldo;
        this.limiteSaque = limiteSaque;
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }

    public Double getLimiteSaque() {
        return limiteSaque;
    }

    public void setLimiteSaque(Double limiteSaque) {
        this.limiteSaque = limiteSaque;
    }

    public void deposit(Double valor){
        valor += getSaldo();
    }

    public void saque(Double valor){

        if (valor == 0.0) {
            throw new MainException("O saque não pode ser efetuado");
        }
        if (valor > limiteSaque) {
            throw new MainException("O valor é maior que o limite");
        }
        if (valor > saldo) {
            throw new MainException("Saldo insuficiente");
        }
        saldo -= valor;
    }

    @Override
    public String toString() {
        return "Novo Saldo: " + getSaldo();
    }
}
