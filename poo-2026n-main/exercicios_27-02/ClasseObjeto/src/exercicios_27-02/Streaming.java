public class Streaming {

    public String usuario;
    public String plano;
    public float mensalidade;
    public boolean ativo;
    public String ultimoFilmeAssistido;

    // Construtor
    public Streaming(String usuario, String plano) {
        this.usuario = usuario;
        this.plano = plano;
        this.ativo = true;
        this.ultimoFilmeAssistido = "";

        switch (plano) {
            case "Básico":
                this.mensalidade = 25.90f;
                break;
            case "Premium":
                this.mensalidade = 45.90f;
                break;
            case "Família":
                this.mensalidade = 60.90f;
                break;
            default:
                System.out.println("Plano inválido");
                this.mensalidade = 0;
        }
    }

    // Método assistir filme
    public void assistirFilme(String nomeFilme) {
        if (ativo) {
            this.ultimoFilmeAssistido = nomeFilme;
            System.out.println( "Assistindo: " + nomeFilme);
        } else {
            System.out.println("Necessário pagar a fatura");
        }
    }

    // Método cancelar assinatura
    public void cancelarAssinatura() {
        this.ativo = false;
        System.out.println("Assinatura cancelada!");
    }

    // Método toString
    public String toString() {
        return "Usuário: " + this.usuario +
                "\nPlano: " + this.plano +
                "\nMensalidade: " + this.mensalidade +
                "\nStatus: " + (this.ativo ? "Ativo" : "Suspenso") +
                "\nÚltimo filme assistido: " + this.ultimoFilmeAssistido;
    }
}