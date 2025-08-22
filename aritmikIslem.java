package ödevler;

import java.util.Scanner;

public class aritmikIslem {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.print("Birinci sayı giriniz:");
        int a= scanner.nextInt();
        System.out.print("ikinci sayı giriniz :");
        int b= scanner.nextInt();
        System.out.print("üçüncü sayı giriniz :");
        int c= scanner.nextInt();

        int sonuc=a+b*c-b;
        System.out.print("sonuç :"+sonuc);
    }
}
