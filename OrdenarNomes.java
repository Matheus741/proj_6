import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class OrdenarNomes {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite os nomes separados por vírgula:");
        String entrada = scanner.nextLine();

        
        String[] nomesArray = entrada.split(",");

  
        ArrayList<String> listaNomes = new ArrayList<>();

        for (String nome : nomesArray) {
            listaNomes.add(nome.trim());
        }

        
        Collections.sort(listaNomes);

       
        System.out.println("\nNomes em ordem alfabética:");
        for (String nome : listaNomes) {
            System.out.println(nome);
        }

        scanner.close();
    }
}

