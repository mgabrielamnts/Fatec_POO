public class Conta {

public int numeroConta, agencia;
public float saldo;
public boolean status;
public String nomeCliente;

//método construtor
public Conta (){
    this.saldo = 0;
    this.status = true;
}

public Conta (int numeroConta, int agencia, String nomeCliente){
    this.numeroConta = numeroConta;
    this.agencia = agencia;
    this.nomeCliente = nomeCliente;
    this.saldo = 0;
    this.status = true;
}

//primeira condição de deposito
 public void depositar (float x){
    if (this.status) {
        this.saldo += x;
        System.out.println("Saldo confirmado! Total: R$" + this.saldo);
    }
    else{
        System.out.println("Conta inativa.");
    }
 }
 
 //sacar o valor
 public void sacar (float x){
     if (!this.status){
         System.out.println("Conta inativa.");
         return;
     }

     if (this.saldo >= x){
         this.saldo -= x;
         System.out.println("Saque realizado! Saldo atual: R$" + this.saldo);
     } else {
         System.out.println("Saldo insuficiente.");
     }
 }

    //encerrar conta
  public void encerrarConta(){
    if (this.status){
        if (this.saldo == 0){
            this.status = false;
        }
        else{
            System.out.println("Necessário sacar os valores antes de encerrar a conta");
        }

    }
  }

    public String toString(){ // converte objeto para String
        // this representa objeto que chama o método
        return  " Nome: " + this.nomeCliente +
                " Conta: " + this.numeroConta +
                " Agência: " + this.agencia +
                " Saldo: " + this.saldo +
                " Status: " + (this.status ? "Ativa": "Inativa");
    }

}
