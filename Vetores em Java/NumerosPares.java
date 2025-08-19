//Aluno: Ramiro Augusto Miranda Neto(04182362)
//Crie um programa com um vetor de 10 elementos inteiros. Exibir em tela os valores pares:
public class NumerosPares {
    public static void main(String[] args) {
        int numeros[] = {5, 8, 12, 3, 7, 14, 20, 9, 6, 11};
     System.out.println("Números pares no vetor:");
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                System.out.println(numeros[i]);
            }
        }
    }
}