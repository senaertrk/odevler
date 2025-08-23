package ödevler;

import java.util.Scanner;

public class artkYıl {
    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in);
        System.out.print("Bir yıl giriniz: ");
        int yil = scanner.nextInt();
        if (yil % 400 == 0  ) {
            System.out.println(yil + " artık bir yıldır.");
        }
        else if  (yil % 100 == 0) {
            System.out.println(yil + " artık bir yıl değildir.");
        }
        else if (yil % 4 == 0) {
            System.out.println(yil + " artık bir yıldır.");
        }
        else {
            System.out.println("Artık bir yıl değildir.");
        }
    }
}
