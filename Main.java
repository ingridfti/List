import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] vetor = new String[]{"Maria", "João", "Pedro"};

        for (int i = 0; i < vetor.length; i++) {
            System.out.println(vetor[i]);
        }

        System.out.println("===================================");
        for(String obj : vetor){
            System.out.println(obj);
        }

        sc.close();
    }
}