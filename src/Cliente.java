import java.util.ArrayList;

public class Cliente {

    private String nome;
    private int cpf;

    private ArrayList<Filme> filmesAlugados;

    public Cliente(String nome, int cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.filmesAlugados = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getCpf() {
        return cpf;
    }

    public void setCpf(int cpf) {
        this.cpf = cpf;
    }

    public ArrayList<Filme> getFilmesAlugados() {
        return filmesAlugados;
    }

    public void setFilmesAlugados(ArrayList<Filme> filmesAlugados) {
        this.filmesAlugados = filmesAlugados;
    }

    public void alugarFilme(Filme filme){

        if(filme.isDisponivel()){
            filmesAlugados.add(filme);
            filme.alugar();
        }else{
            System.out.println("Filme indisponivel");
        }
    }

    public void devolverFilme(Filme filme){

        if(filmesAlugados.contains(filme)) {
        filmesAlugados.remove(filme);
        filme.devolver();
            System.out.println("O filme foi devolvido com sucesso !");
        }else{
            System.out.println("Este filme nao foi alugado pelo cliente !");
        }

    }

    public void listarFilmesAlugados(){

        System.out.println("Filmes alugados por " + getNome() + ": ");

        for(Filme filme : filmesAlugados){
            System.out.println(filme.getTitulo());
        }

    }




}
