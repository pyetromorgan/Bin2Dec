import java.lang.System;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite o número binário que deseja converter: ");
        String user = input.nextLine();

        Aplication aplication = new Aplication();

        System.out.println(aplication.Convert(user));


    }
}
