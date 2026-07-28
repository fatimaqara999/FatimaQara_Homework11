import java.util.HashMap;
import java.util.Map;

public class Tapshiriq_8 {
    public static void main(String[] args) {
        HashMap<String, Integer> filiallar = new HashMap<>();

        filiallar.put("Nərimanov", 120);
        filiallar.put("Yasamal", 95);
        filiallar.put("Xətai", 80);
        filiallar.put("Sabunçu", 60);
        System.out.println("Cüt sayı: " + filiallar.size());

        for (Map.Entry<String, Integer> cut : filiallar.entrySet()) {
            System.out.println(cut.getKey() + " → " + cut.getValue());
        }

        filiallar.remove("Sabunçu");
        System.out.println("Yeni cüt sayı: " + filiallar.size());
    }
}