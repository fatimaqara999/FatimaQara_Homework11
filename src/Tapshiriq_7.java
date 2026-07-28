import java.util.HashMap;
import java.util.Scanner;

public class Tapshiriq_7 {
    public static void main(String[] args) {
        HashMap<String, String> mushteriler = new HashMap<>();

        mushteriler.put("C001", "Aysel Məmmədova");
        mushteriler.put("C002", "Elvin Həsənov");
        mushteriler.put("C003", "Nigar Əliyeva");
        mushteriler.put("C004", "Kamran Quliyev");

        Scanner sc = new Scanner(System.in);
        System.out.print("Müştəri kodunu daxil edin: ");
        String kod = sc.nextLine();

        if (mushteriler.containsKey(kod)) {
            System.out.println("Müştəri: " + mushteriler.get(kod));
        } else {
            System.out.println("Belə müştəri tapılmadı");
        }
    }
}