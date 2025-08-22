package ödevler;

import java.util.Scanner;

public class hesapmakinesi {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.print( "Birinci sayıyı giriniz:");
        double number1= scanner.nextDouble();
        System.out.print( "İkinci sayıyı giriniz:");
        double number2= scanner.nextDouble();
        System.out.print("İşlem seçiniz(+,-,*,/):");
        char islem= scanner.next().charAt(0);

        switch (islem){
            case '+':
                System.out.print("Sonuç:"+(number1+number2));
                break;
            case '-':
                System.out.print("Sonuç:"+(number1-number2));
                break;
            case '*':
                System.out.print("Sonuç:"+(number1*number2));
                break;
            case '/':
                if (number2!=0){
                    System.out.print("Sonuç:"+(number1/number2));
                }
                else {
                    System.out.println("Sonuç:1");
                }


                break;
            default:
                System.out.println("geçersiz seçim ");


        }
    }
}
