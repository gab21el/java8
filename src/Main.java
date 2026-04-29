import java.util.Scanner;

public class Main {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] matriz = new int [3][3];
        for (int i = 0; i < matriz.length;i++) {
            for(int j = 0; j < matriz[i].length;j++){
                System.out.println("Digite os valores da matriz em suas respectivas posições: [" + i + "],[" + j + "]");
                matriz[i][j] = Integer.parseInt(scanner.nextLine());
            }
        }
        exibeMatriz(matriz);
    }
    public static void exibeMatriz (int matrez[][]) {
        for (int[] linha : matrez) {
            for (int valorColuna : linha) {
                System.out.print(valorColuna + " ");

            }
            System.out.println();
        }

    }
}