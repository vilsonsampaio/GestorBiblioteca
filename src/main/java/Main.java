import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Filme produtoExemplo = new Filme(1, "Inception", true, "Christopher Nolan", 148);
        Cliente clienteExemplo = new Cliente("Renata", "987.654.321-00");

        clienteExemplo.pegarEmprestado(produtoExemplo);
        produtoExemplo.setStatus(false);

        ArrayList<Produto> produtos = new ArrayList<Produto>();
        produtos.add(produtoExemplo);
        produtos.add(new Livro(2, "O Senhor dos Anéis", true, "J.R.R. Tolkien", 1200, "HarperCollins"));

        ArrayList<Cliente> clientes = new ArrayList<Cliente>();
        clientes.add(clienteExemplo);
        clientes.add(new Cliente("João", "123.456.789-00"));

        System.out.println();
        clienteExemplo.dados();

        Auxiliar aux = new Auxiliar();
        AuxiliarCliente auxCliente = new AuxiliarCliente();
        AuxiliarProduto auxProduto = new AuxiliarProduto();

        System.out.println("Olá! Boas vindas ao programa gestor de biblioteca!\n");
        int opcaoArea = aux.imprimeOpcoes();
        int opcaoCliente, opcaoProduto;

        while (opcaoArea != 0) {
            switch (opcaoArea) {
                case 1:
                    opcaoCliente = auxCliente.imprimeOpcoes();

                    while (opcaoCliente != 0) {
                        switch (opcaoCliente) {
                            case 1:
                                Cliente novoCliente = auxCliente.cadastraCliente(clientes);
                                clientes.add(novoCliente);
                                System.out.println("\nCliente cadastrado com sucesso!");
                                break;
                            case 2:
                                auxCliente.imprimeClientes(clientes);
                                break;
                            case 3:
                                auxCliente.imprimeClientes(clientes);
                                clientes = auxCliente.atualizaCliente(clientes);
                                break;
                            case 4:
                                auxCliente.imprimeClientes(clientes);
                                clientes = auxCliente.removeCliente(clientes);
                                break;
                            default:
                                System.out.println("Opção inválida!");
                        }

                        System.out.println("");

                        opcaoCliente = auxCliente.imprimeOpcoes();
                    }

                    break;
                case 2:
                    opcaoProduto = auxProduto.imprimeOpcoes();
                    while (opcaoProduto != 0) {
                        switch (opcaoProduto) {
                            case 1:
                                Produto novoProduto = auxProduto.cadastraProduto(produtos);
                                produtos.add(novoProduto);
                                System.out.println("\nProduto cadastrado com sucesso!");
                                break;
                            case 2:
                                auxProduto.imprimeProdutos(produtos);
                                break;
                            case 3:
                                auxProduto.imprimeProdutos(produtos);
                                produtos = auxProduto.atualizaProduto(produtos);
                                break;
                            case 4:
                                auxProduto.imprimeProdutos(produtos);
                                produtos = auxProduto.removeProduto(produtos);
                                break;
                            case 5:

                                Pair<ArrayList<Produto>, ArrayList<Cliente>> emprestimo = auxProduto
                                        .pegaEmprestado(produtos, clientes);
                                produtos = emprestimo.getFirst();
                                clientes = emprestimo.getSecond();
                                break;
                            case 6:
                                Pair<ArrayList<Produto>, ArrayList<Cliente>> devolucao = auxProduto
                                        .fazDevolucao(produtos, clientes);
                                produtos = devolucao.getFirst();
                                clientes = devolucao.getSecond();
                                break;
                            default:
                                System.out.println("Opção inválida!");
                        }

                        System.out.println("\n");

                        opcaoProduto = auxProduto.imprimeOpcoes();
                    }
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

            System.out.println("\n");
            opcaoArea = aux.imprimeOpcoes();
        }

    }
}
