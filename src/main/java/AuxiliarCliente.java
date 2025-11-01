import java.util.Scanner;
import java.util.ArrayList;

public class AuxiliarCliente {
  private Scanner scanner;

  public AuxiliarCliente() {
    this.scanner = new Scanner(System.in).useDelimiter("\\n");
  }

  public int imprimeOpcoes() {
    System.out.println("1 - Cadastrar Cliente");
    System.out.println("2 - Listar Clientes");
    System.out.println("3 - Editar Cliente");
    System.out.println("4 - Remover Cliente");
    System.out.println("0 - Voltar\n");
    System.out.print("Selecione o que você deseja fazer na entidade de Cliente: ");

    int opcaoCliente = this.scanner.nextInt();
    System.out.println("");

    return opcaoCliente;
  }

  public boolean validaCPF(String cpf) {
    boolean cpfValido = cpf.matches("^\\d{3}\\.\\d{3}\\.\\d{3}\\-\\d{2}$");

    if (!cpfValido) {
      System.out.println("Formato inválido!\n");

    }
    return cpfValido;
  }

  public boolean cpfExiste(String cpf, ArrayList<Cliente> clientes) {
    for (Cliente cliente : clientes) {
      if (cliente.getCpf().equals(cpf)) {
        return true;
      }
    }

    return false;
  }

  public Cliente cadastraCliente(ArrayList<Cliente> clientes) {
    System.out.print("Digite o CPF do cliente (xxx.xxx.xxx-xx): ");
    String cpf = this.scanner.next();

    boolean cpfValido = this.validaCPF(cpf);
    if (!cpfValido) {
      return this.cadastraCliente(clientes);
    }

    boolean cpfJaCadastrado = this.cpfExiste(cpf, clientes);
    if (cpfJaCadastrado) {
      System.out.println("Cliente já cadastrado!\n");
      return this.cadastraCliente(clientes);
    }

    System.out.print("Digite o nome do cliente: ");
    String nome = this.scanner.next();

    return new Cliente(nome, cpf);
  }

  public void imprimeClientes(ArrayList<Cliente> clientes) {
    System.out.println("---------------- CLIENTES -----------------\n");

    if (clientes.size() > 0) {
      for (Cliente cliente : clientes) {
        cliente.dados();
        System.out.println("");
      }
    } else {
      System.out.println("Não existem clientes cadastrados!\n");
    }

    System.out.println("-------------------------------------------");
  }

  public ArrayList<Cliente> atualizaCliente(ArrayList<Cliente> clientes) {
    if (clientes.size() == 0) {
      return clientes;
    }

    System.out.print("Digite o CPF do cliente a ser editado (xxx.xxx.xxx-xx): ");
    String cpf = this.scanner.next();

    boolean cpfValido = this.validaCPF(cpf);
    if (!cpfValido) {
      return this.atualizaCliente(clientes);
    }

    boolean cpfJaCadastrado = this.cpfExiste(cpf, clientes);
    if (!cpfJaCadastrado) {
      System.out.println("Cliente não encontrado!\n");
      return this.atualizaCliente(clientes);
    }

    Cliente clienteAEditar = this.cadastraCliente(clientes);

    ArrayList<Cliente> clientesAtualizado = new ArrayList<Cliente>();

    for (Cliente cliente : clientes) {
      if (cliente.getCpf().equals(cpf)) {
        clientesAtualizado.add(clienteAEditar);
      } else {
        clientesAtualizado.add(cliente);
      }
    }

    System.out.println("\nCliente atualizado com sucesso!");

    return clientesAtualizado;
  }

  public ArrayList<Cliente> removeCliente(ArrayList<Cliente> clientes) {
    if (clientes.size() == 0) {
      return clientes;
    }

    System.out.print("Digite o CPF do cliente a ser removido (xxx.xxx.xxx-xx): ");
    String cpf = this.scanner.next();

    boolean cpfValido = this.validaCPF(cpf);
    if (!cpfValido) {
      return this.removeCliente(clientes);
    }

    boolean cpfJaCadastrado = this.cpfExiste(cpf, clientes);
    if (!cpfJaCadastrado) {
      System.out.println("Cliente não encontrado!\n");
      return this.removeCliente(clientes);
    }

    ArrayList<Cliente> clientesAtualizado = new ArrayList<Cliente>();

    for (Cliente cliente : clientes) {
      if (!cliente.getCpf().equals(cpf)) {
        clientesAtualizado.add(cliente);
      }
    }

    System.out.println("\nCliente removido com sucesso!");

    return clientesAtualizado;
  }

}