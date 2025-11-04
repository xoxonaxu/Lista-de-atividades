package AnaJulia;
import java.util.Scanner;

public class AJS03 {
    public static void main (String[] args) {
        // TODO Auto-generated method stub
        Scanner scanner = new Scanner(System.in);

        System.out.println("******************************************");
        System.out.println("* Aluno: Ana Julia dos Santos - RA 0024921");
        System.out.println("* Classe AJS03 - maior de dois números");
        System.out.println("******************************************");

        int num1;
        int num2;

        System.out.print("Digite o primeiro número:  ");
        num1 = scanner.nextInt();

        System.out.println("Digite o segundo número:  ");
        num2 = scanner.nextInt();

        if (num1 > num2) {
            System.out.println("\n " + "O primeiro número (" + num1 + ") é o maior. \n");}
            else if (num2 > num1) {
                System.out.println("\n O segundo número (" + num2 + ") é o maior. \n");
            } else {
                System.out.println("\n Os dois números digitados (" + num1 + " e " + num2 + ") são iguais. \n");
            }

            scanner.close();
        }
        }

