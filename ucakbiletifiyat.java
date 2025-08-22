package ödevler;

import java.util.Scanner;

public class ucakbiletifiyat {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Mesafeyi km türünden giriniz: ");
        double mesafe = scanner.nextDouble();

        System.out.print("Yaşınızı giriniz: ");
        int yas = scanner.nextInt();

        System.out.print("Yolculuk tipini giriniz (1 => Tek Yön , 2 => Gidiş-Dönüş): ");
        int tip = scanner.nextInt();

        // Geçersizlik kontrolü
        if (mesafe <= 0 || yas <= 0 || (tip != 1 && tip != 2)) {
            System.out.println("Hatalı Veri Girdiniz !");
            return;
        }

        double normalTutar = mesafe * 0.10;

        // Yaş indirimi oranı
        double yasIndOran = 0.0;
        if (yas < 12) {
            yasIndOran = 0.50; // %50
        } else if (yas <= 24) { // 12-24 dahil
            yasIndOran = 0.10; // %10
        } else if (yas > 65) {
            yasIndOran = 0.30; // %30
        }

        double yasIndirimi = normalTutar * yasIndOran;
        double indirimliTutar = normalTutar - yasIndirimi;

        // Yolculuk tipi indirimi ve gidiş-dönüş çarpanı
        if (tip == 2) {
            double gdIndirimi = indirimliTutar * 0.20;     // %20
            indirimliTutar = (indirimliTutar - gdIndirimi) * 2; // çift bilet
        }

        System.out.println("Toplam Bilet Fiyatı: " + indirimliTutar + " TL");

        scanner.close();
    }
}
