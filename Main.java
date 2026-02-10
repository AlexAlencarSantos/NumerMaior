package dobackaofront;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Didite o primeiro mumero :");
        int numero1 = sc.nextInt();

        System.out.println("Didite o segundo mumero :");
        int numero2 = sc.nextInt();

        System.out.println("Didite o terceiro mumero :");
        int numero3 = sc.nextInt();

        int maior;

        if (numero1 >= numero2 && numero1 >= numero3) {
            maior = numero1;

        } else if (numero2 >= numero1 && numero2 >= numero3) {
            maior = numero2;

        }else {
            maior = numero3;
        }

        System.out.println("O numero maior é " + maior);

        sc.close();

        }
}