public class SistemaAr{
    //Atributos
    private String marca,modelo;
    private int temperatura;
    private boolean ligado;


    public SistemaAr (){

    }

    public SistemaAr (String marca, String modelo, int temperatura, boolean ligado){
        this.setMarca(marca);
        this.setModelo(modelo);
        this.setTemperatura(temperatura);
        this.ligado = ligado;
    }


//Métodos

    //***Temperatura***
    public void setTemperatura(int temp){
        if (temp >= 16 && temp <= 30){
            this.temperatura = temp;
        } else{
            System.out.println("Temperatura fora da faixa.");
        }
    }

    //***Marca***
    public void setMarca (String m){
        if (m.length() >= 3){
            this.marca = m;
        } else {
            System.out.println("Informe uma marca válida");
        }
    }

    //***Modelo ***
    public void setModelo(String ml){

        this.modelo = ml;
    }


    //*** Modo turbo ***
    public void AtivarModoTurbo(){
        if(this.verificarCompressor()) {
            this.setTemperatura(16);
        }
    }

    //*** Compressor ***
    private boolean verificarCompressor(){

        int randomico = (int)(Math.random()*10); //gera um número aleatório de 0 a 10 inteiro

        if (randomico > 2){
            return true;
        } else {
            return false;
        }
    }

    public String toString(){
        return " Marca: " + this.marca +
                " Modelo: " + this.modelo +
                " Temperatura: " + this.temperatura +
                " Compressor: " + (this.ligado ? "ligado": "desligado");
    }

}