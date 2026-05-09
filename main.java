import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String nomes;

        System.out.println("Digite os nomes separados por vírgula:");

        nomes = sc.nextLine();

        String[] listaNomes = nomes.split(",");

        Arrays.sort(listaNomes);


        System.out.println("Nomes em ordem alfabética:");

        for (String nome : listaNomes) {

            System.out.println(nome.trim());

        }

        sc.close();

    }

}
