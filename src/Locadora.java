import org.w3c.dom.ls.LSOutput;

import java.util.ArrayList;

public class Locadora {

    private String nome;

    private ArrayList<Filme> filmes;
    private ArrayList<Cliente> clientes;

    public Locadora(String nome) {
        this.nome = nome;
        this.filmes = new ArrayList<>();
        this.clientes = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ArrayList<Filme> getFilmes() {
        return filmes;
    }

    public void setFilmes(ArrayList<Filme> filmes) {
        this.filmes = filmes;
    }

    public ArrayList<Cliente> getClientes() {
        return clientes;
    }

    public void setClientes(ArrayList<Cliente> clientes) {
        this.clientes = clientes;
    }

    public void adicionarFilme(Filme filme){

        filmes.add(filme);
        System.out.println("Filme adicionado com sucesso ! ");

    }

    public void removerFilme(Filme filme){

        filmes.remove(filme);
        System.out.println("Filme removido com sucesso ! ");

    }

    public void cadastrarCliente(Cliente cliente){

        clientes.add(cliente);
        System.out.println("Cliente adicionado com sucesso ! ");

    }

    public void removerCliente(Cliente cliente){

        clientes.remove(cliente);
        System.out.println("Cliente removido com sucesso ! ");

    }

    public void listarFilmes(){



        for(Filme filme : filmes){
            System.out.println("Filmes existentes : " + filme.getTitulo());
        }

    }

    public void listarClientes(){



        for(Cliente cliente : clientes){
            System.out.println("Clientes existentes : " + cliente.getNome());
        }

    }

    public Filme buscarFilme(String titulo){

        for(int i = 0; i < filmes.size(); i++){



            if(filmes.get(i).getTitulo().equals(titulo)){

                return filmes.get(i);



            }

        }

        return null;
    }

    public Cliente buscarCliente(String nome){

        for(int i = 0; i < clientes.size(); i++){

            if(clientes.get(i).getNome().equals(nome)){

                return clientes.get(i);

            }
        }

        return null;
    }



}
