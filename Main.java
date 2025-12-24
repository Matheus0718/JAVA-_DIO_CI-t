/*

**Todos os exercícios devem ter um menu interativo para chamar as funções e ter uma opção de sair para finalizar a execução.**

---

### **1. Escreva um código onde temos uma conta bancária que possa realizar as seguintes operações:**

* Consultar saldo;
* Consultar cheque especial;
* Depositar dinheiro;
* Sacar dinheiro;
* Pagar um boleto;
* Verificar se a conta está usando cheque especial.

---

### **Siga as seguintes regras para implementar:**

* A conta bancária deve ter um limite de cheque especial somado ao saldo da conta;
* O valor do cheque especial é definido no momento da criação da conta, de acordo com o valor depositado na conta em sua criação;
* Se o valor depositado na criação da conta for de **R$500,00 ou menos**, o cheque especial deve ser de **R$50,00**;
* Para valores acima de **R$500,00**, o cheque especial deve ser de **50% do valor depositado**;
* Caso o limite de cheque especial seja usado, assim que possível a conta deve cobrar uma taxa de **20% do valor usado do cheque especial**.

 */

import java.util.Scanner;
public class Main {
    public static void main(String[] args){
       var scanner = new Scanner(System.in);
        System.out.println("Digite o valor inicial da conta:");
        float depositoInicial = scanner.nextFloat();
        var conta = new ContaBancaria(depositoInicial);
        int option ;
        do {
            System.out.println("Escolha uma uma das opções abaixo: ");
            System.out.println("1 - Consultar saldo;\n" +
                    "2 - Consultar cheque especial;\n" +
                    "3-  Depositar dinheiro;\n" +
                    "4 - Sacar dinheiro;\n" +
                    "5 -Pagar um boleto;\n" +
                    "6 - Verificar se a conta está usando cheque especial.,\n" +
                    "0 - DIGITE O NÚMERO 0 PARA SAIR\n"+
                    "------------------------------------------------------------");


            option = scanner.nextInt();
            switch (option) {
                case 1:
                    System.out.printf("seu saldo atual é de %s R$\n", conta.getSaldo());
                    break;
                case 2:
                    System.out.printf("Seu saldo incial foi de %s R$, logo, seu cheque especial é de: %s R$\n", conta.getSaldo(), conta.getChequeEspecial());
                    break;
                case 3:
                    System.out.printf("Digite o valor que deseja depositar: ");
                    float valorDeposito = scanner.nextFloat();// pega o valor do depóito
                    conta.depositarDinheiro(valorDeposito);// aqui, é passado o valor do saque para o método
                    System.out.printf("Voce depositou %s , seu novo saldo é de: %s R$\n",valorDeposito, conta.getSaldo());
                    break;
                case 4:
                    System.out.println("Digite o valor do saque");
                    float valorSaque = scanner.nextFloat();// pega o valor do saque
                    conta.sacarDinheiro(valorSaque);// aqui, é passado o valor do saque para o método
                    System.out.printf("Voce sacou %s R$, agora tem %s na sua conta\n",valorSaque, conta.getSaldo());
                    break;
                case 5:
                    System.out.println("Digite o valor do boleto a pagar\n");
                    float valorBoleto = scanner.nextFloat();
                    conta.pagarBoleto(valorBoleto);
                    System.out.printf("o valor do boleto que vc pagou é de %.2f R$ agora vc tem %s R$ na sua conta\n",valorBoleto, conta.getSaldo());
                    break;
                case 6:
                    if (conta.estaUsandoChequeEspecial()) {
                        System.out.println("A conta ESTÁ usando cheque especial.");
                    } else {
                        System.out.println("A conta NÃO está usando cheque especial.");
                    }
                    break;
            }
        }  while (option != 0) ;
    }
}