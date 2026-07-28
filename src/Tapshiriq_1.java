import java.util.Scanner;

public class Tapshiriq_1 {
    public static void main(String[] args) {
        int umumiXerc = 1240;

        try {
            Scanner sc = new Scanner(System.in);
            System.out.print("Əməliyyat sayını daxil edin: ");
            int emeliyyatSayi = sc.nextInt();

            int orta = umumiXerc / emeliyyatSayi;
            System.out.println("Orta əməliyyat məbləği: " + orta);
        } catch (ArithmeticException e) {
            System.out.println("Xəta: Sıfıra bölmək olmaz");
        } catch (Exception e) {
            System.out.println("Naməlum xəta baş verdi");
        } finally {
            System.out.println("Hesabat tamamlandı");
        }
    }
}