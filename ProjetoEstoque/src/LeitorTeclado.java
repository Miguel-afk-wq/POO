import java.util.Scanner;

public class LeitorTeclado {
    private static Scanner input = new Scanner(System.in);

    // Metodo que captura texto puro
    public static String lerTexto(String msg) {
        System.out.print(msg);
        return input.nextLine();
    }

    // Tenta converter o texto para numero inteiro
    public static int lerNumero(String msg) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(msg));
            } catch (NumberFormatException e) {
                System.out.println("(!) Erro: Digite um numero valido.");
            }
        }
    }

    // Tenta converter para decimal e aceita virgula ou ponto
    public static double lerDecimal(String msg) {
        while (true) {
            try {
                String entrada = lerTexto(msg).replace(",", ".");
                return Double.parseDouble(entrada);
            } catch (NumberFormatException e) {
                System.out.println("(!) Erro: Formato de preco invalido.");
            }
        }
    }
}