package org.exercise.Bank.Model;

public class CuentaCorriente extends Cuenta {
    private final double Limite_negativo = -1000.0;

    public CuentaCorriente(double saldo, String numeroCuenta) {
        super(saldo, numeroCuenta);
    }

    @Override
    public void Retirar(double monto) {
        if (getSaldo() - monto >= Limite_negativo) {
            setSaldo(getSaldo() - monto);
            System.out.println("Retiro de Cuenta Corriente exitoso. Saldo actual: " + getSaldo());
        } else {
            System.out.println("ERROR: Limite negativo (-1000) superado.");
        }
    }
}