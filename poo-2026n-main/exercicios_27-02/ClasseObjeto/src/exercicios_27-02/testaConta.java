public class testaConta {
    public static void main(String args[]) {
    Conta c1 = new Conta(123456, 123, "João Silva");

    System.out.println(c1.toString());
    c1.depositar(500);
    c1.sacar(200);
        System.out.println("--------------");
    // SEGUNDA INSTÂNCIA
    Conta c2 = new Conta();
    c2.nomeCliente = "Maria Souza";
    c2.agencia = 456;
    c2.numeroConta = 654987;
    System.out.println(c2.toString());
    c2.sacar(50);
    System.out.println("--------------");
    c1.encerrarConta();
    System.out.println("--------------");
    c1.sacar(300);
    c1.encerrarConta();
    System.out.println(c1.toString());
    }
}
