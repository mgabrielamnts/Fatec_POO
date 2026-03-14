public class ControlePontuacao {

    // 1. Atributos
    public String nomeTimeCasa;
    public String nomeTimeVisitante;
    public int pontosCasa;
    public int pontosVisitante;
    public int periodoQuarto;

    // 2. Construtor
    public ControlePontuacao(String nomeTimeCasa, String nomeTimeVisitante) {
        this.nomeTimeCasa = nomeTimeCasa;
        this.nomeTimeVisitante = nomeTimeVisitante;
        this.pontosCasa = 0;
        this.pontosVisitante = 0;
        this.periodoQuarto = 1;
    }

    // 3. Métodos

    public void registrarPonto(String time, int tipo) {
        if (time.equalsIgnoreCase("casa")) {
            pontosCasa += tipo;
        } else if (time.equalsIgnoreCase("visitante")) {
            pontosVisitante += tipo;
        } else {
            System.out.println("Entrada inválida! Entre com 'casa' ou 'visitante'.");
        }
    }

    public void proximoQuarto() {
        if (periodoQuarto < 4) {
            periodoQuarto++;
            System.out.println("Iniciando quarto " + periodoQuarto + "!");
        } else {
            System.out.println("Fim de jogo!!");
        }
    }

    public String toString() {
        return nomeTimeCasa + " " + pontosCasa +
                " x " +
                pontosVisitante + " " + nomeTimeVisitante +
                " - Período: " + periodoQuarto;
    }
}