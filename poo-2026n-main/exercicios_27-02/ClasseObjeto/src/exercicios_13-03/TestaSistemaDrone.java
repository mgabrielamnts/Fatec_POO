public class TestaSistemaDrone {
    public static void main(String[] args) {
        SistemaDrone drone = new SistemaDrone("dronera",3,25,true);
        System.out.println(drone.toString());
        System.out.println("************");
        drone.subir(2);
        System.out.println(drone.toString());
        System.out.println("************");
        drone.descer(1);
        System.out.println(drone.toString());

        System.out.println("**************************************************");

        SistemaDrone drone2 = new SistemaDrone("drond",0,80,false);
        System.out.println(drone2.toString());
        System.out.println("************");
        drone2.decolar();
        drone2.subir(12);
        System.out.println(drone2.toString());
    }
}
