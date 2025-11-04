package AnaJulia;
import java.util.Scanner;

public class AJS01 {
    public static void main (String[] args) {
        // TODO Auto-generated method stub
        Scanner scanner = new Scanner(System.in);

        System.out.println("******************************************");
        System.out.println("* Aluno: Ana Julia dos Santos - RA 0024921");
        System.out.println("* Classe AJS01 - número positivo e negativo");
        System.out.println("******************************************");

        int num;
        System.out.println("Digite um número:  ");

        num = scanner.nextInt();

        if (num > 0) {
            System.out.println("O número é positivo\n");
        } else if (num < 0) {
            System.out.println("O número é negativo\n");
        }
        scanner.close();
    }
}