public class Tapshiriq_3 {
    public static void main(String[] args) {
        try {
            kocurmeEt(500);
        } catch (IllegalArgumentException e) {
            System.out.println("Xəta: " + e.getMessage());
        }

        try {
            kocurmeEt(-200);
        } catch (IllegalArgumentException e) {
            System.out.println("Xəta: " + e.getMessage());
        }
    }

    public static void kocurmeEt(double mebleg) {
        if (mebleg <= 0) {
            throw new IllegalArgumentException("Məbləğ sıfır və ya mənfi ola bilməz: " + mebleg);
        }
        System.out.println("Köçürüldü: " + mebleg);
    }
}