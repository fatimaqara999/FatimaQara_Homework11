import java.util.ArrayList;

public class Tapshiriq_6 {
    public static void main(String[] args) {
        ArrayList<Integer> emeliyyatlar = new ArrayList<>();

        emeliyyatlar.add(150);
        emeliyyatlar.add(320);
        emeliyyatlar.add(75);
        emeliyyatlar.add(500);
        emeliyyatlar.add(210);

        int cemi = 0;
        for (int meblegh : emeliyyatlar) {
            cemi += meblegh;
        }
        System.out.println("Ümumi cəm: " + cemi);

        emeliyyatlar.clear();
        System.out.println("Siyahı boşdur: " + emeliyyatlar.isEmpty());
    }
}