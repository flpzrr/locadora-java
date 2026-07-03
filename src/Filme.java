public class Filme {

    private String titulo;
    private String genero;
    private int duracao;
    private boolean disponivel;

    public Filme(String titulo, String genero, int duracao) {
        this.titulo = titulo;
        this.genero = genero;
        this.duracao = duracao;
        this.disponivel = true;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public void exibirFilme(){

        System.out.println("Nome do filme a ser exibido : " + getTitulo());
        System.out.println("Genero do filme a ser exibido : " + getGenero());
        System.out.println("Duração do filme a ser exibido : " + getDuracao());

    }

    public void alugar(){

        disponivel = false;
    }

    public void devolver(){

        disponivel = true;
    }



}
