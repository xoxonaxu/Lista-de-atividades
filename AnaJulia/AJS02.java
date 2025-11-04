package AnaJulia;
import java.util.Scanner;

public class AJS02 {
    public static void main (String[] args) {
        // TODO Auto-generated method stub
        Scanner scanner = new Scanner(System.in);

        System.out.println("******************************************");
        System.out.println("* Aluno: Ana Julia dos Santos - RA 0024921");
        System.out.println("* Classe AJS02 - par ou impar");
        System.out.println("******************************************");

        int num;
        System.out.print("Digite um número inteiro:  ");

        num = scanner.nextInt();

        if (num %2 == 0){
            System.out.println("O número " + num + " é PAR.\n");
        } else {
            System.out.println("O número " + num + " é ÍMPAR.\n");
        }

        scanner.close();
    }
}


