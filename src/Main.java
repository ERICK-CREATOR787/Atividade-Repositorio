import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos produtos deseja cadastrar? ");
        int n = sc.nextInt();
        sc.nextLine();


        Produto[] produtos = new Produto[n];


        for (int i = 0; i < n; i++) {
            produtos[i] = new Produto();
            System.out.println("\nProduto " + (i + 1) + ":");
            System.out.print("Nome: ");
            produtos[i].nome = sc.nextLine();
            System.out.print("Preço: ");
            produtos[i].preco = sc.nextDouble();
            sc.nextLine();
        }


        System.out.println("\n--- Produtos Cadastrados ---");
        for (int i = 0; i < n; i++) {
            produtos[i].imprimirInformacoes();
        }


        Produto maisCaro = produtos[0];
        for (int i = 1; i < n; i++) {
            if (produtos[i].preco > maisCaro.preco) {
                maisCaro = produtos[i];
            }
        }

        System.out.println("\nProduto mais caro: " + maisCaro.nome + " | Preço: " + maisCaro.preco);

        sc.close();
    }
}