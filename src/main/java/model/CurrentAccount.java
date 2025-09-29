package model;

import static java.lang.Math.abs;

public class CurrentAccount extends BankAccount{
    protected float overDraft;

    public CurrentAccount(float balance, float anunalRate) {
        super(balance, anunalRate);
        this.overDraft = 0;
    }

    public float getOverDraft() {
        return overDraft;
    }

    public void setOverDraft(float overDraft) {
        this.overDraft = overDraft;
    }

    /**
     * Metodo para retirar dinero de la cuenta corriente.
     * @param amount
     * @return
     */
    public String withdrawMoney(float amount) {
        String result = "Error el monto a retirar es incorrecto";
        if (amount > 0) {
            balance -= amount;
            result= "Operacion exitosa";
        }

        if(balance < 0){
            overDraft += abs(balance);
            balance = 0;
        }
        return result;
    }

    /**
     * Metodo para depositar dinero en la cuenta corriente.
     * @param amount
     * @return
     */
    public String depositMoney(float amount) {
        String result = super.depositMoney(amount);
        if(overDraft > 0){
            overDraft -= amount;
            balance -= amount;
            if(overDraft < 0){
                balance += abs(overDraft);
            }
        }
        return result;
    }

}
