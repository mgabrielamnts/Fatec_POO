public class TestaSmartTV {
    public static void main(String[] args) {
        SmartTV st1 = new SmartTV();
        st1.setVolume(120);
        st1.setVolume(40);
        System.out.println("Volume de ST1: " + st1.getVolume());

        SmartTV st2 = new SmartTV("Samsung", "WideScreen 65''", 0, true);
    }
}