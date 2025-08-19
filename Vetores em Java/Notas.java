//Aluno: Ramiro Augusto Miranda Neto(04182362)
//Criar um vetor com 4 notas e exibir em tela a média aritmética das notas:
import java.util.Scanner;
public class Notas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
     double[] notas = new double[4];
        double soma = 0;
        System.out.println("Digite 4 notas:");
        for (int i = 0; i < 4; i++) {
            notas[i] = sc.nextDouble();
            soma = soma + notas[i];
        }

      double media = soma / 4;
        System.out.println("A média das notas é: " + media);
      sc.close();
    }
}
