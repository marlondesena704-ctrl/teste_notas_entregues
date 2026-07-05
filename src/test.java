import java.util.Scanner;

public class test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] notasDisponiveis = {200, 100, 50, 20, 10, 5, 2};


        int valor = 1500;
        for (int i = 0; i < notasDisponiveis.length; i++) {

            int quantidade = valor / notasDisponiveis[i];
            valor = valor % notasDisponiveis[i];
            if (quantidade > 0) {
                System.out.println(quantidade + " nota(s) de " + notasDisponiveis[i]);
            }
        }

    }
}
