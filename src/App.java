import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
            Scanner scanner = new Scanner (System.in);
                String i = "";
                var conta = new Conta(500);
            conta.calcularChequeEspecial();
            conta.depositar(conta.getDepositoInicial());

            do {
            
            System.out.println("Digite uma das opções do menu abaixo:");
            System.out.println("1 - Consultar saldo, 2- Consultar cheque especial, 3- Depositar dinheiro, 4- Sacar dinheiro, 5- Pagar um boleto, 6- Verificar se a conta está usando cheque especial, 7- sair");
            var option = scanner.nextInt();
                switch (option) {
            case 1:
            var saldoConta = conta.getSaldo();
            System.out.println(saldoConta);
            System.out.println("Para continuar no programa digite n para sair digite s:");
            i = scanner.next(); 
                break;
            case 2:
            var chequeEspecial = conta.getChequeEspecial();
            System.out.println(chequeEspecial);
            System.out.println("Para continuar no programa digite n para sair digite s:");
            i = scanner.next();     
            break;
            case 3:
            System.out.println("Digite o valor que você deseja depositar:");
            var depositoConta = scanner.nextDouble();
            conta.depositar(depositoConta);   
            System.out.println("Para continuar no programa digite n para sair digite 0:");
            i = scanner.next(); 
                break;
            case 4:
              System.out.println("Digite o valor que você deseja sacar:");
            var saqueConta = scanner.nextDouble();
            conta.sacar(saqueConta);   
            System.out.println("Para continuar no programa digite n para sair digite s:");
            i = scanner.next(); 
                break;
            case 5:
            System.out.println("Digite o valor do boleto:");
            var boleto = scanner.nextDouble();
            conta.sacar(boleto);   
            System.out.println("Para continuar no programa digite n para sair digite s:");
            i = scanner.next(); 
                break;
            case 6:
            System.out.println("Verificar se a conta está usando cheque especial:");
            conta.verificarChequeEspecial();
            System.out.println("Para continuar no programa digite n para sair digite s:");
            i = scanner.next(); 
                break;
            case 7:
              System.out.println("Saindo...:");
            i = "s";
                break;
        } 
    } while (i.equals("n"));

    scanner.close();
    }
       
            
        
        
    }
