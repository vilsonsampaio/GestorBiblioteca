import java.util.Scanner;

public class Auxiliar {
  private Scanner scanner;

  public Auxiliar() {
    this.scanner = new Scanner(System.in);
  }

  public int imprimeOpcoes() {
    System.out.println("1 - Clientes");
    System.out.println("2 - Produtos");
    System.out.println("0 - Sair\n");
    System.out.print("Selecione qual das áreas do programa você deseja acessar: ");

    int opcaoArea = this.scanner.nextInt();
    System.out.println("");

    return opcaoArea;
  }

}