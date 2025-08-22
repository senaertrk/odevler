package ödevler;

import java.util.Scanner;

public class bkiHesaplama {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        System.out.print("Boyunuzu metre cinsinden giriniz=");
        double boy= scanner.nextDouble();
        System.out.print("Kilonuzu kg cinsinden giriniz=");
        double kg= scanner.nextDouble();

        double bki=kg/(boy*boy);
        System.out.println("BKİ: "+bki);

    }
}
