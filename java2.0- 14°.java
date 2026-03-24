import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a primeira palavra: ");
        String texto1 = sc.nextLine();

        System.out.print("Digite a segunda palavra: ");
        String texto2 = sc.nextLine();

        if (texto1.equals(texto2)) {
            System.out.println("As Strings são iguais");
        } else {
            System.out.println("As Strings são diferentes");
        }
    }
}