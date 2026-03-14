public class TestaSistemaAr {  // T maiúsculo
    public static void main(String[] args) {
        SistemaAr ar = new SistemaAr ("Samsung", "Inverter", 25, true);
        System.out.println(ar.toString());
        System.out.println("----------------");
        ar.AtivarModoTurbo();
        System.out.println(ar.toString());
    }
}