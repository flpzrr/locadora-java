import javax.xml.transform.Source;
import java.sql.Array;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Scanner;




        public class Main {
            public static void main(String[] args) {

                // Criando a locadora
                Locadora locadora = new Locadora("Locadora Java");

                // Criando filmes
                Filme filme1 = new Filme("Vingadores", "Ação", 180);
                Filme filme2 = new Filme("Batman", "Ação", 170);
                Filme filme3 = new Filme("Avatar", "Ficção Científica", 190);
                Filme filme4 = new Filme("Interestelar", "Ficção Científica", 169);
                Filme filme5 = new Filme("Toy Story", "Animação", 90);

                // Adicionando filmes na locadora
                locadora.adicionarFilme(filme1);
                locadora.adicionarFilme(filme2);
                locadora.adicionarFilme(filme3);
                locadora.adicionarFilme(filme4);
                locadora.adicionarFilme(filme5);

                // Criando clientes
                Cliente cliente1 = new Cliente("Felipe", 123456);
                Cliente cliente2 = new Cliente("Caue", 654321);

                // Cadastrando clientes
                locadora.cadastrarCliente(cliente1);
                locadora.cadastrarCliente(cliente2);

                System.out.println("\n========== FILMES CADASTRADOS ==========");
                locadora.listarFilmes();

                System.out.println("\n========== CLIENTES CADASTRADOS ==========");
                locadora.listarClientes();

                // Alugando filmes
                System.out.println("\n========== ALUGUEL DE FILMES ==========");

                cliente1.alugarFilme(filme1);
                cliente1.alugarFilme(filme3);

                cliente2.alugarFilme(filme2);

                System.out.println("\n========== FILMES ALUGADOS ==========");
                cliente1.listarFilmesAlugados();
                System.out.println();
                cliente2.listarFilmesAlugados();

                // Testando busca de filme
                System.out.println("\n========== BUSCA DE FILME ==========");

                Filme filmeEncontrado = locadora.buscarFilme("Avatar");

                if (filmeEncontrado != null) {
                    System.out.println("Filme encontrado: " + filmeEncontrado.getTitulo());
                } else {
                    System.out.println("Filme não encontrado.");
                }

                // Testando busca de cliente
                System.out.println("\n========== BUSCA DE CLIENTE ==========");

                Cliente clienteEncontrado = locadora.buscarCliente("Felipe");

                if (clienteEncontrado != null) {
                    System.out.println("Cliente encontrado: " + clienteEncontrado.getNome());
                } else {
                    System.out.println("Cliente não encontrado.");
                }

                // Devolvendo filme
                System.out.println("\n========== DEVOLUÇÃO ==========");

                cliente1.devolverFilme(filme3);

                System.out.println("\n========== FILMES ALUGADOS APÓS DEVOLUÇÃO ==========");
                cliente1.listarFilmesAlugados();

                // Exibindo informações de um filme
                System.out.println("\n========== DETALHES DO FILME ==========");
                filme1.exibirFilme();

                // Removendo um filme e um cliente
                System.out.println("\n========== REMOÇÕES ==========");

                locadora.removerFilme(filme5);
                locadora.removerCliente(cliente2);

                System.out.println("\n========== FILMES APÓS REMOÇÃO ==========");
                locadora.listarFilmes();

                System.out.println("\n========== CLIENTES APÓS REMOÇÃO ==========");
                locadora.listarClientes();
            }
        }








