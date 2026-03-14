public class testaControlePontuacao {
    public static void main(String[] args) {

        ControlePontuacao placar = new ControlePontuacao("Francana", "São José");

        System.out.println(placar);

        placar.registrarPonto("casa", 2);
        placar.registrarPonto("casa", 3);
        placar.registrarPonto("visitante", 1);
        System.out.println(placar);

        placar.proximoQuarto();
        placar.proximoQuarto();
        placar.proximoQuarto();
        placar.proximoQuarto();

        System.out.println(placar);
    }
}