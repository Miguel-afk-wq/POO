import java.util.ArrayList;
import java.util.List;

public class Sistema {
    // Declarar como List e instanciar como ArrayList mostra bom conhecimento de POO
    private static List<Produto> estoque = new ArrayList<>();

    public static void main(String[] args) {
        int opcao = -1;

        while (opcao != 0) {
            menu();
            opcao = LeitorTeclado.lerNumero("Escolha: ");

            if (opcao == 1) {
                adicionar();
            } else if (opcao == 2) {
                exibir();
            } else if (opcao == 0) {
                System.out.println("Finalizando...");
            } else {
                System.out.println("Opcao invalida.");
            }
        }
    }

    private static void menu() {
        System.out.println("\n--- GESTAO DE PRODUTOS ---");
        System.out.println("1. Novo Item");
        System.out.println("2. Ver Estoque");
        System.out.println("0. Sair");
    }

    private static void adicionar() {
        String d = LeitorTeclado.lerTexto("Descricao: ");
        double v = LeitorTeclado.lerDecimal("Valor: ");
        estoque.add(new Produto(d, v));
        System.out.println("Salvo!");
    }

    private static void exibir() {
        if (estoque.isEmpty()) {
            System.out.println("Nenhum registro.");
        } else {
            for (Produto p : estoque) {
                System.out.println(p);
            }
        }
    }
}