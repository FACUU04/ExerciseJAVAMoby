package org.exercise.Bank.Service;

import org.exercise.Bank.Model.CajaAhorro;
import org.exercise.Bank.Model.CuentaCorriente;
import org.exercise.Bank.Model.Cuenta;

public class BankService {
    public static void main(String[] args) {
        System.out.println("-------- PROBANDO SISTEMA --------");

        //Inicializacion de las cuentas con saldos predefinidos
        CajaAhorro ahorro = new CajaAhorro(5000.0, "AA-001");
        CuentaCorriente corriente = new CuentaCorriente(2000.0, "AA-101");

        System.out.println("\n[ESTADO INICIAL]");
        System.out.println("Saldo inicial Cuenta Ahorro: $" + ahorro.getSaldo());
        System.out.println("Saldo inicial Cuenta Corriente: $" + corriente.getSaldo());

        System.out.println("\n[OPERACIONES BASICAS]");
        ahorro.Depositar(1000);
        corriente.Retirar(500);

        System.out.println("\n[TRANSFERENCIA]");
        Cuenta.Transferir(ahorro, corriente, 1500);

        System.out.println("\n[PRUEBA DESAFÍO SALDO NEGATIVO]");
        corriente.Retirar(4000); // Debería permitir quedar en negativo
        corriente.Retirar(1000); // Debería fallar por límite

        System.out.println("\n----- RESUMEN RESULTADOS  -----");
        System.out.println("Saldo Ahorro: " + ahorro.getSaldo());
        System.out.println("Saldo Corriente: " + corriente.getSaldo());
    }
}