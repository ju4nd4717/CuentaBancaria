package model;

public class SaveAccount extends BankAccount{
    protected boolean status;

    public SaveAccount(float balance, float anunalRate) {
        super(balance, anunalRate);
        if(balance < 10000) {
            status = false;
        }else{
            status = true;
        }
    }

    public boolean getStatus() {
        return status;
    }
    public void setStatus(boolean status) {
        this.status = status;
    }

    /**
     * Metodo para depositar dinero en la cuenta de ahorros.
     * @param amount
     * @return
     */
    public String depositMoney(float amount) {
        String resultado = "Su cuenta se encuentra inactiva";
        if (status == true) {
            resultado= super.depositMoney(amount);
        }
        return resultado;
    }

    /**
     * Metodo para retirar dinero de la cuenta de ahorros.
     * @param amount
     * @return
     */
    public String withdrawMoney(float amount) {
        String resultado = "Error, su cuenta esta inactiva";
        if (status == true) {
            resultado= super.withdrawMoney(amount);
        }
        return resultado;
    }

    /**
     * Metodo para calcular la comision mensual, habra un sobre costo de 1000 si se supera la cantidad limite.
     * @return
     */
    public float monthlyComission() {
        float result = super.monthlyComission();
        if (numWithdrawals > 4) {
            float withdrawsExtraValue = (numWithdrawals - 4) * 1000;
            result += withdrawsExtraValue;
        }
        return result;
    }

    /**
     * Metodo para generar el extracto de la cuenta de ahoroos.
     * @return
     */
    public String generateExtract(){
        String result = "Extracto generado con exito";
        balance += monthlyInterest();
        balance -= monthlyComission();

        if(balance < 10000){
            status = false;
            result= "Su cuenta se ha desactivado";
        }
        result += ", el saldo en su cuenta es de: "+balance;
        return result;
    }

    public String toString(){
        return "\nSaldo en la cuenta: "+ balance+"\nComision mesual: "+monthlyComission()+"\nNumero de transacciones: "+(numWithdrawals+ nmConsignments);
    }












}
