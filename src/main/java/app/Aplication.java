package app;

import model.BankAccount;
import model.CurrentAccount;
import model.SaveAccount;

public class Aplication {
    public static void main(String[] args) {
        SaveAccount cuentaAhorros= new SaveAccount(100000, 0.2f);
        cuentaAhorros.setMonthlyCommission(0.1f);
        cuentaAhorros.depositMoney(7000);
        cuentaAhorros.withdrawMoney(3000);
        cuentaAhorros.withdrawMoney(3000);
        cuentaAhorros.withdrawMoney(3000);
        cuentaAhorros.withdrawMoney(3000);
        cuentaAhorros.withdrawMoney(15000);
        cuentaAhorros.withdrawMoney(2500);

        System.out.println(cuentaAhorros.toString());

        System.out.println(cuentaAhorros.generateExtract());





    }
}
