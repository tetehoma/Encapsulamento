public class Conta{
    
private double saldo;
private double chequeEspecial;
private double depositoInicial;


public Conta(double depositoInicial) {
    this.depositoInicial = depositoInicial;
}

public double getSaldo() {
    return saldo;
}
public double getChequeEspecial() {
    return chequeEspecial;
}

public double getDepositoInicial() {
    return depositoInicial;
}

public void depositar(double valor){
this.saldo = this.saldo + valor;
}

public boolean verificarChequeEspecial(){
    if (this.saldo >= 0) {
        System.out.println("Cheque especial não está sendo utilizado.");
        return false;
    } else {
        System.out.println("Cheque especial está sendo utilizado.");
        return true;
    }
}
    public void sacar(double valor){
        if (valor > (this.saldo + this.chequeEspecial)) {
        System.out.println("Saldo insuficiente");
         } else if (valor <= this.saldo) {
                this.saldo = this.saldo - valor;
            } else {
                    System.out.println("Cheque especial utilizado:");
                    var valorRestante = valor - this.saldo;
                    this.saldo = valorRestante;
                    this.chequeEspecial = this.chequeEspecial - valorRestante;
}
}
public void calcularChequeEspecial(){
    if (this.depositoInicial<=500) {
        this.chequeEspecial = 50;
    } else {
        this.chequeEspecial = this.depositoInicial * 0.5;
    }
}



}



