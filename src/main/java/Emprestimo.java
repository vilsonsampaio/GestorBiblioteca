import java.util.Calendar;
import java.text.SimpleDateFormat;

public class Emprestimo {
    private Produto produto;
    private Calendar dataEmprestimo;
    private Calendar dataDevolucao;

    public Emprestimo(Produto produto) {
        this.produto = produto;
        this.dataEmprestimo = Calendar.getInstance();
        this.dataEmprestimo.add(Calendar.DATE, -11);

        this.dataDevolucao = (Calendar) this.dataEmprestimo.clone();
        this.dataDevolucao.add(Calendar.DATE, 10);
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public Calendar getDataEmprestimo() {
        return dataEmprestimo;
    }

    public void setDataEmprestimo(Calendar dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
    }

    public Calendar getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(Calendar dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    public void dados() {
        SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");

        System.out.println(" - Produto: " + this.produto.getTitulo());
        System.out.println("   Data empréstimo: " + df.format(this.dataEmprestimo.getTime()));
        System.out.println("   Data devolução: " + df.format(this.dataDevolucao.getTime()));
    }
}