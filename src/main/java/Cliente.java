import java.util.ArrayList;
import java.util.Calendar;
import java.text.SimpleDateFormat;

public class Cliente {
    private String nome;
    private String cpf;
    private ArrayList<Emprestimo> emprestimos;
    private Calendar multa;

    public Cliente() {
    }

    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.emprestimos = new ArrayList<Emprestimo>();
        this.multa = Calendar.getInstance();
        this.multa.add(Calendar.DATE, -1);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public ArrayList<Emprestimo> getEmprestimos() {
        return emprestimos;
    }

    public void setEmprestimos(ArrayList<Emprestimo> emprestimos) {
        this.emprestimos = emprestimos;
    }

    public Produto pegarEmprestado(Produto produto) {
        System.out.println("");
        if (!produto.getStatus()) {
            System.out.println("Produto " + produto.getTitulo() + " não está disponível.");
            return produto;
        }

        Calendar now = Calendar.getInstance();
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getDataDevolucao().before(now)) {
                System.out.println("Cliente com pendências!");
                return produto;
            }
        }

        if (this.multa.after(now)) {
            SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");

            System.out.println("Cliente multado até " + df.format(this.multa.getTime()));
            return produto;
        }

        produto.setStatus(false);
        emprestimos.add(new Emprestimo(produto));
        System.out.println("Produto " + produto.getTitulo() + " emprestado com sucesso.");

        return produto;
    }

    public void calculaMulta(Emprestimo emprestimo) {
        Calendar now = Calendar.getInstance();

        if (emprestimo.getDataDevolucao().before(now)) {
            int yearsBetween = now.get(Calendar.YEAR) - emprestimo.getDataDevolucao().get(Calendar.YEAR);
            int monthsBetween = now.get(Calendar.MONTH) - emprestimo.getDataDevolucao().get(Calendar.MONTH);
            int daysBetween = now.get(Calendar.DAY_OF_MONTH) - emprestimo.getDataDevolucao().get(Calendar.DAY_OF_MONTH);

            int days = Math.abs(yearsBetween * 365 + monthsBetween * 30 + daysBetween);

            SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");

            this.multa = (Calendar) now.clone();
            this.multa.add(Calendar.DATE, days * 2);
            System.out.println("Cliente multado até " + df.format(this.multa.getTime()));
        }
    }

    public Produto devolverProduto(Produto produto) {
        System.out.println("");

        for (Emprestimo emprestimo : emprestimos) {
            if (produto.getId() == emprestimo.getProduto().getId()) {
                this.calculaMulta(emprestimo);

                emprestimos.remove(emprestimo);
                produto.setStatus(true);
                System.out.println("Produto " + produto.getTitulo() + " devolvido com sucesso.");
                return produto;
            }
        }

        System.out.println("Produto " + produto.getTitulo() + " não está na lista de itens emprestados.");

        return produto;
    }

    public void dados() {
        System.out.println("CPF: " + this.cpf);
        System.out.println("Nome: " + this.nome);
        SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");

        if (this.multa.after(Calendar.getInstance())) {
            System.out.println("Multa: " + df.format(this.multa.getTime()));
        } else {
            System.out.println("Multa:");

        }

        System.out.println("Empréstimos:");
        for (Emprestimo emprestimo : emprestimos) {
            emprestimo.dados();
            System.out.println();
        }
    }
}
