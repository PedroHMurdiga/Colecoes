import java.util.ArrayList;
import java.util.Scanner;

public class MenuProduto {

    ArrayList<Produto> Produtos = new ArrayList<>();
    

    public int exibeOpcoes(){
        int opcao =-1;
        Scanner sc = new Scanner(System.in);

        System.out.println("1 - Cadastrar Produto\n2 - Remover Produto\n3 - Listar Produto\n4 - Exibir informações de um Produto\n ou digite 0 para sair");
        if (sc.hasNextInt()) {
            opcao = sc.nextInt();
            this.executaAcao(opcao);
        }else
            System.out.println("Opção Inválida!!");


        return(opcao);
    }

    public void executaAcao(int opcao){
        if (opcao == 1) {
            this.Cadastrar();
        }
    }
        
    public void Cadastrar(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o nome do produto: ");
        String nome = sc.next();
        System.out.print("Digite o valor do produto: ");
        double preco = sc.nextDouble();
        Produto p = new Produto(nome, preco);
        Produtos.add(p);

        System.out.print("Produto adicionado com sucesso.");
    }
}
