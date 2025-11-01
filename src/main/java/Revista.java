public class Revista extends Produto {
    private String editora;
    private String edicao;
    private String dataPublicacao;

    public Revista(int id, String titulo, boolean status, String editora, String edicao, String dataPublicacao) {
        super(id, titulo, status);
        this.editora = editora;
        this.edicao = edicao;
        this.dataPublicacao = dataPublicacao;
    }

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    public String getEdicao() {
        return edicao;
    }

    public void setEdicao(String edicao) {
        this.edicao = edicao;
    }

    public String getDataPublicacao() {
        return dataPublicacao;
    }

    public void setDataPublicacao(String dataPublicacao) {
        this.dataPublicacao = dataPublicacao;
    }

    @Override
    public void dados() {
        super.dados();
        System.out.println("Tipo: Revista");
        System.out.println("Editora: " + this.editora);
        System.out.println("Edição: " + this.edicao);
        System.out.println("Data de Publicação: " + this.dataPublicacao);
    }
}
