//Aluno: Ramiro Augusto Miranda Neto(04182362)
//Criar um vetor com 10 idades e exibir em tela as idades maiores que 18 anos:
import java.util.Scanner;
public class Idade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
     int[] idades = new int[10];
        System.out.println("Digite 10 idades:");
        for (int i = 0; i < 10; i++) {
            idades[i] = sc.nextInt();
        }
        System.out.println("Idades maiores que 18 anos:");
        for (int i = 0; i < 10; i++) {
            if (idades[i] > 18) {
                System.out.println(idades[i]);
            }
        }
  
    }
    }

