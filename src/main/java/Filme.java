public class Filme extends Produto {
    private String diretor;
    private int duracao;

    public Filme(int id, String titulo, boolean status, String diretor, int duracao) {
        super(id, titulo, status);
        this.diretor = diretor;
        this.duracao = duracao;
    }

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    private String formataDuracao() {
        String duracaoFormatada = "";

        if (this.duracao > 60) {

            int horas = this.duracao / 60;
            duracaoFormatada += horas + "h";
        }

        int minutos = this.duracao % 60;
        duracaoFormatada += minutos + "m";

        return duracaoFormatada;
    }

    @Override
    public void dados() {
        super.dados();
        System.out.println("Tipo: Filme");
        System.out.println("Diretor: " + this.diretor);
        System.out.println("Duração: " + this.formataDuracao());
    }
}
