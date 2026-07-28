import java.util.ArrayList;

public class Tapshiriq_5 {
    public static void main(String[] args) {
        ArrayList<String> novbe = new ArrayList<>();

        novbe.add("Aysel");
        novbe.add("Elvin");
        novbe.add("Nigar");
        novbe.add("Kamran");

        novbe.add(0, "Vusal (VIP)");

        boolean varmi = novbe.contains("Nigar");
        System.out.println("Nigar növbədədir: " + varmi);

        novbe.set(2, "Rəşad");

        for (int i = 0; i < novbe.size(); i++) {
            System.out.println(i + ": " + novbe.get(i));
        }
    }
}