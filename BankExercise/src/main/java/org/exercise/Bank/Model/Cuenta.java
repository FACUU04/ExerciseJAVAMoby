package org.exercise.Bank.Model;

public abstract class Cuenta {
    private double saldo;
    private String numeroCuenta;

      public Cuenta(double saldo, String numeroCuenta) {
        this.saldo = saldo;
        this.numeroCuenta = numeroCuenta;
      }

    public void Depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            System.out.println("Deposito realizado correctamente en " + numeroCuenta +
                    ".\nMonto Depositado: $" + monto + "\nSaldo Actualizado: $" + saldo);
        }
    }

    public void Retirar(double monto) {
        if (monto <= saldo) {
            this.saldo -= monto;
            System.out.println("Retiro: $" + monto + " exitoso de " + numeroCuenta + ". Saldo: $" + saldo);
        } else {
            System.out.println("Saldo insuficiente para la extraccion en "
                    + numeroCuenta + ". \nSaldo disponible: $" + saldo);
        }
    }

    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }
    public String getNumeroCuenta() { return numeroCuenta; }

    public static void Transferir(Cuenta origen, Cuenta destino, double monto) {
        if (origen.getSaldo() >= monto) {
            origen.Retirar(monto);
            destino.Depositar(monto);
            System.out.println("Transferencia realizada correctamente" +
                    "\n Remitente: " + origen.getNumeroCuenta() +
                    " \nDestinatario: " + destino.getNumeroCuenta());
        } else {
            System.out.println("Error: Fondos insuficientes para transferir.");
        }
    }
}