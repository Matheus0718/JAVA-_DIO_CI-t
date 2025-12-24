public class ContaBancaria {
    private float saldo;

    private float chequeEspecial;
    public ContaBancaria(float depositoInicial) {//usando um contrutor no depósito inicial
        this.saldo = depositoInicial;
        if (depositoInicial <= 500) {
            this.chequeEspecial = 50;
        } else {
            this.chequeEspecial = depositoInicial * 0.5f;
        }
    }

    //deposito de dinheiro depois de saldo inicial
    //se o valor for menor ou igual ZERO , o programa encerra
    public void depositarDinheiro(float valorDeposito){
        if(valorDeposito <=0){
            System.out.println("VALOR INVÁLIDO");
            return;
        }
        else{
            this.saldo = valorDeposito + this.saldo;
        }
    };
    public void sacarDinheiro(float valorSaque){
        this.saldo = (this.saldo + this.chequeEspecial) - valorSaque;
    }
    public void pagarBoleto(float valorBoleto){
        if (valorBoleto <=0){
            System.out.println("VALOR INVÁLIDO");
            return;
        }
        this.saldo -= valorBoleto; //pagando o boleto com o saldo
        if(this.saldo < 0){ //se o saldo for negativo, vai usar o cheque especial
         float valorUsadoChequeEspecial = - this.saldo;
         //verificando se usou todo o cheque especial:
            if(valorUsadoChequeEspecial <= this.chequeEspecial) {
                System.out.println("Voce usou parte do cheque especial\n");
            }else {
                System.out.println("VOCE ESTOUROU  O CHEQUE ESPECIAL\n");

                float excedente = valorUsadoChequeEspecial - this.chequeEspecial;
                float taxaChequeEspecial = excedente * 0.2f;

                this.saldo -= taxaChequeEspecial;
                System.out.printf("o valor da taxa do cheque especial é %.2f R$\n", taxaChequeEspecial);// TEM QUE USAR O %f pois a taxa é em float
            }
        }
        System.out.printf("Saldo final: %.2f R$\n", this.saldo);
    };
    private String verificaChequeEspecial;


    //GET , SET COM O SALDO
    public float getSaldo() {
        return this.saldo;
    }
        //GET , SET COM  O CHEQUE ESPECIAL

    public float getChequeEspecial(){
        return this.chequeEspecial;
}
    public void  setChequeEspecial(){
        this.chequeEspecial = chequeEspecial;

}
public boolean estaUsandoChequeEspecial() {
        return this.saldo<0; // se o saldo da conta esta negativo, retorna true
                             // ou seja, o cheque especial foi usado
    }
}

