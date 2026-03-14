public class SistemaDrone {
    private String codigo;
    private float altura;
    private int bateria;
    private boolean emVoo;

    //Construtor
    public SistemaDrone(){

    }

    public SistemaDrone(String codigo, float altura, int bateria, boolean emVoo){
        this.setCodigo(codigo);
        this.setAltura(altura);
        this.setBateria(bateria);
        this.emVoo = emVoo;
    }

    public void setCodigo (String cod){
        this.codigo = cod;
    }

    public void setBateria (int bat){
        if (bat >= 0 && bat <= 100)
            this.bateria = bat;
    }

    public void setAltura (float alt){
        if (alt >= 0 && alt <= 120){
            this.altura = alt;
        } else {
            System.out.println("Altura inválida");
        }
    }

    public void decolar(){
        if (this.bateria >20 && testarMotores()){
            this.emVoo = true;
            this.altura = (2);
        }
    }

    private boolean testarMotores(){
        System.out.println("Testando hélices... ");
        System.out.println("Calibrando GPS...");
        int randomico = (int)(Math.random()*10);
        if (randomico < 8 ){
            return true;
        } else {
            System.out.println("Motores falharam...");
            return false;
        }

    }

    public void subir (float x){
        this.setAltura(this.altura + x);
    }

    public void descer (float x){
        this.setAltura(this.altura - x);
    }

    public String toString(){
        return "Código: " + this.codigo +
                "\nBateria: " + this.bateria +
                "\nAltura: " + this.altura +
                "\nVoo: " + (this.emVoo ? "ligado": "desligado");
    }
}
