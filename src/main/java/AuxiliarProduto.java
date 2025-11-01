import java.util.Scanner;
import java.util.ArrayList;

public class AuxiliarProduto {
  private Scanner scanner;
  private AuxiliarCliente auxCliente;

  public AuxiliarProduto() {
    this.scanner = new Scanner(System.in).useDelimiter("\\n");
    this.auxCliente = new AuxiliarCliente();
  }

  public int imprimeOpcoes() {
    System.out.println("1 - Cadastrar Produto");
    System.out.println("2 - Listar Produtos");
    System.out.println("3 - Editar Produto");
    System.out.println("4 - Remover Produto");
    System.out.println("5 - Pegar emprestado");
    System.out.println("6 - Fazer devolução");
    System.out.println("0 - Voltar\n");
    System.out.print("Selecione o que você deseja fazer na entidade de Produto: ");

    int opcaoProduto = this.scanner.nextInt();
    System.out.println("");

    return opcaoProduto;
  }

  public Produto cadastraProduto(ArrayList<Produto> produtos, int id) {
    if (id == -1) {
      if (produtos.size() > 0) {
        id = produtos.get(produtos.size() - 1).getId() + 1;
      } else {
        id = 0;
      }
    }

    System.out.println("1 - Livro");
    System.out.println("2 - Filme");
    System.out.println("3 - Revista");
    System.out.println("4 - Jogo");
    System.out.print("Informe o tipo do produto de acordo com os listados acima: ");
    int tipo = this.scanner.nextInt();
    System.out.println("");

    String titulo;
    boolean disponivel = true;

    switch (tipo) {
      case 1:
        System.out.print("Digite o título do livro: ");
        titulo = this.scanner.next();

        System.out.print("Digite o nome do autor: ");
        String autor = this.scanner.next();

        System.out.print("Digite o número de páginas: ");
        int paginas = this.scanner.nextInt();

        System.out.print("Digite o nome da editora: ");
        String editora = this.scanner.next();

        return new Livro(id, titulo, disponivel, autor, paginas, editora);
      case 2:
        System.out.print("Digite o título do filme: ");
        titulo = this.scanner.next();

        System.out.print("Digite o nome do diretor: ");
        String diretor = this.scanner.next();

        System.out.print("Digite a duração (em minutos): ");
        int duracao = this.scanner.nextInt();

        return new Filme(id, titulo, disponivel, diretor, duracao);
      case 3:
        System.out.print("Digite o título da revista: ");
        titulo = this.scanner.next();

        System.out.print("Digite o nome da editora: ");
        String editoraRevista = this.scanner.next();

        System.out.print("Digite a edição: ");
        String edicao = this.scanner.next();

        System.out.print("Digite a data de publicação: ");
        String dataPublicacao = this.scanner.next();

        return new Revista(id, titulo, disponivel, editoraRevista, edicao, dataPublicacao);
      case 4:
        System.out.print("Digite o título do jogo: ");
        titulo = this.scanner.next();

        System.out.print("Digite o nome da empresa desenvolvedora: ");
        String desenvolvedora = this.scanner.next();

        System.out.print("Digite a plataforma: ");
        String plataforma = this.scanner.next();

        return new Jogo(id, titulo, disponivel, desenvolvedora, plataforma);
      default:
        System.out.println("Tipo inválido!\n");
        return this.cadastraProduto(produtos);
    }
  }

  public Produto cadastraProduto(ArrayList<Produto> produtos) {
    return this.cadastraProduto(produtos, -1);
  }

  public void imprimeProdutos(ArrayList<Produto> produtos) {
    System.out.println("---------------- PRODUTOS -----------------\n");

    if (produtos.size() > 0) {
      for (Produto produto : produtos) {
        produto.dados();
        System.out.println("");
      }
    } else {
      System.out.println("Não existem produtos cadastrados!\n");
    }

    System.out.println("-------------------------------------------");
  }

  private boolean idExiste(int id, ArrayList<Produto> produtos) {
    for (Produto produto : produtos) {
      if (produto.getId() == id) {
        return true;
      }
    }

    return false;
  }

  public ArrayList<Produto> atualizaProduto(ArrayList<Produto> produtos) {
    if (produtos.size() == 0) {
      return produtos;
    }

    System.out.print("Digite o ID do produto a ser editado: ");
    int id = this.scanner.nextInt();

    boolean produtoExiste = this.idExiste(id, produtos);
    if (!produtoExiste) {
      System.out.println("Produto não encontrado!\n");
      return this.atualizaProduto(produtos);
    }

    Produto produtoAEditar = this.cadastraProduto(produtos, id);

    ArrayList<Produto> produtosAtualizado = new ArrayList<Produto>();

    for (Produto produto : produtos) {
      if (produto.getId() == id) {
        produtosAtualizado.add(produtoAEditar);
      } else {
        produtosAtualizado.add(produto);
      }
    }

    System.out.println("\nProduto atualizado com sucesso!");

    return produtosAtualizado;
  }

  public ArrayList<Produto> removeProduto(ArrayList<Produto> produtos) {
    if (produtos.size() == 0) {
      return produtos;
    }

    System.out.print("Digite o ID do produto a ser removido: ");
    int id = this.scanner.nextInt();

    boolean produtoExiste = this.idExiste(id, produtos);
    if (!produtoExiste) {
      System.out.println("Produto não encontrado!\n");
      return this.removeProduto(produtos);
    }

    ArrayList<Produto> produtosAtualizado = new ArrayList<Produto>();

    for (Produto produto : produtos) {
      if (produto.getId() != id) {
        produtosAtualizado.add(produto);
      }
    }

    System.out.println("\nProduto removido com sucesso!");

    return produtosAtualizado;
  }

  public Pair<ArrayList<Produto>, ArrayList<Cliente>> pegaEmprestado(
      ArrayList<Produto> produtos, ArrayList<Cliente> clientes) {

    Pair<ArrayList<Produto>, ArrayList<Cliente>> pair = new Pair<ArrayList<Produto>, ArrayList<Cliente>>(produtos,
        clientes);

    if (produtos.size() == 0) {
      System.out.println("Não existem produtos cadastrados!\n");
      return pair;
    }

    if (clientes.size() == 0) {
      System.out.println("Não existem clientes cadastrados!\n");
      return pair;
    }

    this.imprimeProdutos(produtos);
    System.out.println("");

    System.out.print("Digite o ID do produto a ser emprestado: ");
    int id = this.scanner.nextInt();

    boolean produtoExiste = this.idExiste(id, produtos);
    if (!produtoExiste) {
      System.out.println("Produto não encontrado!\n");
      return this.pegaEmprestado(produtos, clientes);
    }

    Produto produtoAEmprestar = new Produto();
    for (Produto produto : produtos) {
      if (produto.getId() == id) {
        produtoAEmprestar = produto;
      }
    }

    if (!produtoAEmprestar.getStatus()) {
      System.out.println("Produto " + produtoAEmprestar.getTitulo() + " não está disponível.");
      return this.pegaEmprestado(produtos, clientes);
    }

    System.out.println("");

    auxCliente.imprimeClientes(clientes);
    System.out.println("");

    System.out.print("Digite o CPF do cliente a pegar emprestado (xxx.xxx.xxx-xx): ");
    String cpf = this.scanner.next();

    boolean cpfValido = this.auxCliente.validaCPF(cpf);
    if (!cpfValido) {
      return this.pegaEmprestado(produtos, clientes);
    }

    boolean cpfJaCadastrado = this.auxCliente.cpfExiste(cpf, clientes);
    if (!cpfJaCadastrado) {
      System.out.println("Cliente não encontrado!\n");
      return this.pegaEmprestado(produtos, clientes);
    }

    ArrayList<Cliente> clientesAtualizado = new ArrayList<Cliente>();
    for (Cliente cliente : clientes) {
      if (cliente.getCpf().equals(cpf)) {
        produtoAEmprestar = cliente.pegarEmprestado(produtoAEmprestar);
      }

      clientesAtualizado.add(cliente);
    }

    ArrayList<Produto> produtosAtualizado = new ArrayList<Produto>();
    for (Produto produto : produtos) {
      if (produto.getId() == id) {
        produtosAtualizado.add(produtoAEmprestar);
      } else {
        produtosAtualizado.add(produto);
      }
    }

    pair.setFirst(produtosAtualizado);
    pair.setSecond(clientesAtualizado);

    return pair;
  }

  public Pair<ArrayList<Produto>, ArrayList<Cliente>> fazDevolucao(
      ArrayList<Produto> produtos, ArrayList<Cliente> clientes) {

    Pair<ArrayList<Produto>, ArrayList<Cliente>> pair = new Pair<ArrayList<Produto>, ArrayList<Cliente>>(produtos,
        clientes);

    if (produtos.size() == 0) {
      System.out.println("Não existem produtos cadastrados!\n");
      return pair;
    }

    if (clientes.size() == 0) {
      System.out.println("Não existem clientes cadastrados!\n");
      return pair;
    }

    this.imprimeProdutos(produtos);
    System.out.println("");

    System.out.print("Digite o ID do produto a ser devolvido: ");
    int id = this.scanner.nextInt();

    boolean produtoExiste = this.idExiste(id, produtos);
    if (!produtoExiste) {
      System.out.println("Produto não encontrado!\n");
      return this.fazDevolucao(produtos, clientes);
    }

    Produto produtoEmprestado = new Produto();
    for (Produto produto : produtos) {
      if (produto.getId() == id) {
        produtoEmprestado = produto;
      }
    }

    if (produtoEmprestado.getStatus()) {
      System.out.println("\nProduto " + produtoEmprestado.getTitulo() + " não está emprestado.\n");
      return this.fazDevolucao(produtos, clientes);
    }

    ArrayList<Cliente> clientesAtualizado = new ArrayList<Cliente>();
    for (Cliente cliente : clientes) {
      for (Emprestimo emprestimo : cliente.getEmprestimos()) {
        if (emprestimo.getProduto() == produtoEmprestado) {
          produtoEmprestado = cliente.devolverProduto(produtoEmprestado);
          break;
        }
      }

      clientesAtualizado.add(cliente);
    }

    ArrayList<Produto> produtosAtualizado = new ArrayList<Produto>();
    for (Produto produto : produtos) {
      if (produto.getId() == id) {
        produtosAtualizado.add(produtoEmprestado);
      } else {
        produtosAtualizado.add(produto);
      }
    }

    pair.setFirst(produtosAtualizado);
    pair.setSecond(clientesAtualizado);

    return pair;
  }
}