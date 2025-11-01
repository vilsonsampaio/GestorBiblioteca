public class Livro extends Produto {
    private String autor;
    private int paginas;
    private String editora;

    public Livro(int id, String titulo, boolean status, String autor, int paginas, String editora) {
        super(id, titulo, status);
        this.autor = autor;
        this.paginas = paginas;
        this.editora = editora;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getPaginas() {
        return paginas;
    }

    public void setPaginas(int paginas) {
        this.paginas = paginas;
    }

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    @Override
    public void dados() {
        super.dados();
        System.out.println("Tipo: Livro");
        System.out.println("Autor: " + this.autor);
        System.out.println("Páginas: " + this.paginas);
        System.out.println("Editora: " + this.editora);
    }
}
