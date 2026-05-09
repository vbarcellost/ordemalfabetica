import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String entrada;

        System.out.println("Digite nome-sexo:");
        System.out.println("Exemplo: Vitória-F, Lucas-M, Ana-F");

        entrada = sc.nextLine();

        String[] pessoas = entrada.split(",");

        System.out.println("\nGRUPO FEMININO:");

        for (String pessoa : pessoas) {

            String[] dados = pessoa.split("-");

            String nome = dados[0].trim();

            String sexo = dados[1].trim();

            if (sexo.equalsIgnoreCase("F")) {

                System.out.println(nome);

            }

        }

        System.out.println("\nGRUPO MASCULINO:");

        for (String pessoa : pessoas) {

            String[] dados = pessoa.split("-");

            String nome = dados[0].trim();

            String sexo = dados[1].trim();

            if (sexo.equalsIgnoreCase("M")) {

                System.out.println(nome);

            }

        }

        sc.close();

    }

}
