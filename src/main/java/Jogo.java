public class Jogo extends Produto {
    private String desenvolvedora;
    private String plataforma;

    public Jogo(int id, String titulo, boolean status, String desenvolvedora, String plataforma) {
        super(id, titulo, status);
        this.desenvolvedora = desenvolvedora;
        this.plataforma = plataforma;
    }

    public String getDesenvolvedora() {
        return desenvolvedora;
    }

    public void setDesenvolvedora(String desenvolvedora) {
        this.desenvolvedora = desenvolvedora;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    @Override
    public void dados() {
        super.dados();
        System.out.println("Tipo: Jogo");
        System.out.println("Desenvolvedora: " + this.desenvolvedora);
        System.out.println("Plataforma: " + this.plataforma);
    }
}
