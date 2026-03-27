import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
    //Musica m1 = new Musica("Garota de Ipanema", "Tom Jobim", "Bossa Nova", 1962);
    // Musica m2 = new Musica("Evidencias", "Chitaozinho e Xororo", "Sertanejo", 1990);
    // Musica m3 = new Musica("My Name Is", "Eminem", "Hip-Hop", 2002);
    // Avaliacao a1 = new Avaliacao("Carlos", 9.5, "Classico atemporal.");
    // Avaliacao a2 = new Avaliacao("Fernanda", 8.0, "Ritmo irresistivel.");
    //===========================================TrackList — Menu===========================================
    // 1. Cadastrar nova musica
    // 2. Avaliar musica (adicionar avaliacao)
    // 3. Listar todas as musicas
    // 4. Busca sequencial por titulo
    // 5. Busca binaria por titulo (lista deve estar ordenada)
    //6. Filtrar por genero
    // 7. Ranking das musicas mais bem avaliadas
    // 8. Exibir media e avaliacoes de uma musica
    // 9. Encerrar
    // ===========================================
    public static  void main(String args[]) {
        Scanner input = new Scanner(System.in);
        ArrayList<Musica> musicas = carregarMusicas();
        carregarAvaliacoes(musicas);
        int op;

        do {
            System.out.println("===========================================TrackList — Menu===========================================");
            System.out.println("1. Cadastrar nova musica");
            System.out.println("2. Avaliar musica (adicionar avaliacao)");
            System.out.println("3. Listar todas as musicas");
            System.out.println("4. Busca sequencial por titulo");
            System.out.println("5. Busca binaria por titulo (lista deve estar ordenada)");
            System.out.println("6. Filtrar por genero");
            System.out.println("7. Ranking das musicas mais bem avaliadas");
            System.out.println("8. Exibir media e avaliacoes de uma musica");
            System.out.println("9. Encerrar");
            System.out.println("===========================================");

            op = input.nextInt();
            input.nextLine();

            switch (op) {

                case 1:
                    Musica m = new Musica();

                    System.out.println("Digite o título da musica: ");
                    m.setTitulo(input.nextLine());

                    System.out.println("Digite o nome do artista: ");
                    m.setArtista(input.nextLine());

                    System.out.println("Digite o genero: ");
                    m.setGenero(input.nextLine());

                    System.out.println("Digite o ano de lançamento: ");
                    m.setAnoLancamento(input.nextInt());
                    input.nextLine();

                    musicas.add(m);//dados temporários
                    adicionarMusica(m);//dados permanentes (txt)

                    System.out.println("Música cadastrada com sucesso!");
                    break;

                case 2:
                    for(int i = 0; i < musicas.size(); i++){
                        System.out.println((i+1)+" - "+ musicas.get(i).getTitulo());
                    }
                    System.out.println("Escolha o número da música");
                    int escolha = input.nextInt();
                    input.nextLine();

                    if(escolha < 1 || escolha > musicas.size()){
                        System.out.println("Escolha inválida!");
                        break;
                    }

                    Musica escolhaMusica = musicas.get(escolha-1);


                    System.out.println("Seu nome: ");
                    String nome = input.nextLine();

                    System.out.println("Nota (0 a 10):");
                    double nota = input.nextDouble();
                    input.nextLine();

                    System.out.println("Comentário:");
                    String comentario = input.nextLine();

                    Avaliacao avaliacao = new Avaliacao(nome, nota, comentario);

                    escolhaMusica.adicionarAvaliacao(avaliacao);//dados temporários
                    adicionarAvaliacao(avaliacao, escolhaMusica);//dados permanentes (txt)

                    System.out.println("Avaliação adicionada com sucesso!");
                    break;

                    case 3:
                        Musica.leitorMusicas();
                    break;

                case 4:
                    System.out.println("Digite o título que está buscando: ");
                    String titulo = input.nextLine();

                    BuscaTituloSeq(titulo);
                    break;


                case 5:
                    System.out.println("Digite o título que está buscando: ");
                    String titulo1 = input.nextLine();
                    BuscaTituloBinaria(titulo1);
                    break;


                case 6:
                    System.out.println("Digite o gênero musical que busca: ");
                    String genero = input.nextLine();
                    buscarGênero(genero);
                    break;

                case 7:
                    rankingAvaliacoes(musicas);
                    break;

                case 8:
                    System.out.println("Digite o título que procura: ");
                    String titulo2 = input.nextLine();
                    exibirMediaEAvaliacoes(titulo2);
                    break;

                case 9:
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }












        }
        //controle de loop
        while (op != 9);
        input.close();
    }











    //adicionando métodos
    public static ArrayList<Musica> carregarMusicas(){
        ArrayList<Musica> musicas = new ArrayList<>();

        try(BufferedReader leitor = new BufferedReader(new FileReader("musicas.txt"))){
            String linha;

            while((linha = leitor.readLine()) != null){
                String[] dados = linha.split(";");

                Musica m = new Musica();
                m.setTitulo(dados[0]);
                m.setArtista(dados[1]);
                m.setGenero(dados[2]);
                m.setAnoLancamento(Integer.parseInt(dados[3]));

                musicas.add(m);
            }

        } catch(IOException e){
            System.out.println("Erro!");
        }

        return musicas;
    }

    public static void carregarAvaliacoes(ArrayList<Musica> musicas){
        try(BufferedReader leitor = new BufferedReader(new FileReader("avaliações.txt"))){

            String linha;

            while((linha = leitor.readLine()) != null){
                String[] dados = linha.split(";");

                String titulo = dados[0];
                String nome = dados[1];
                double nota = Double.parseDouble(dados[2]);
                String comentario = dados[3];

                // procura a música correspondente
                for(Musica m : musicas){
                    if(m.getTitulo().equalsIgnoreCase(titulo)){
                        m.adicionarAvaliacao(new Avaliacao(nome, nota, comentario));
                        break;
                    }
                }
            }

        } catch(IOException e){
            System.out.println("Erro ao carregar avaliações!");
        }
    }
    public static void adicionarMusica(Musica m) {
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter("musicas.txt", true))) {

            String linha = m.getTitulo() + ";" +
                    m.getArtista() + ";" +
                    m.getGenero() + ";" +
                    m.getAnoLancamento();

            escritor.write(linha);
            escritor.newLine();

        } catch (IOException e) {
            System.out.println("Erro ao salvar");
        }
    }

    public static void adicionarAvaliacao(Avaliacao a, Musica m) {
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter("avaliações.txt", true))) {

            String linha = m.getTitulo() + ";" +
                    a.getNomeUsuario() + ";" +
                    a.getNota() + ";" +
                    a.getComentario();

            escritor.write(linha);
            escritor.newLine();

        } catch (IOException e) {
            System.out.println("Erro ao salvar");
        }
    }

    public static void BuscaTituloSeq(String titulo){
       try(BufferedReader leitor = new BufferedReader(new FileReader("musicas.txt"))){
           String linha;
           int comparações =0;
           ArrayList<String[]> dados = new ArrayList<>();

           while((linha = leitor.readLine()) != null){
               String[] coluna = linha.split(";");
               dados.add(coluna);
           }

           boolean encontrado = false;

           for(String[] titulos : dados){
               if(titulos[0].trim().equalsIgnoreCase(titulo)){
                   System.out.println("--------------------------------");
                   System.out.println("Título encontrado!");
                   System.out.println("Título: "+titulos[0]);
                   System.out.println("Número de comparações: "+comparações);
                   System.out.println("--------------------------------");
                   encontrado = true;
                   break;
               }
               comparações++;
           }
           if(!encontrado){
               System.out.println("--------------------------------");
               System.out.println("Nenhuma musica encontrada!");
               System.out.println("--------------------------------");
           }

       }
       catch(IOException e){
           System.out.println("Erro ao buscar musicas!");
       }
    }

    public static void BuscaTituloBinaria(String titulo){
        try(BufferedReader leitor = new BufferedReader(new FileReader("musicas.txt"))){
            ArrayList<String[]> dados = new ArrayList<>();
            String linha;
            int comp = 0;
            while((linha = leitor.readLine())!=null){
                String[] coluna = linha.split(";");
                dados.add(coluna);
            }

            dados.sort((a,b) -> a[0].compareToIgnoreCase(b[0]));

            int inicio = 0;
            int fim = dados.size()-1;
            boolean encontrado = false;

            while(inicio <= fim){
                int meio = (inicio+fim)/2;
                comp++;

                int comparacao = dados.get(meio)[0].compareToIgnoreCase(titulo);

                if(comparacao == 0){
                    System.out.println("--------------------------------");
                    System.out.println("Título encontrado!");
                    System.out.println("Título: " + dados.get(meio)[0]);
                    System.out.println("Comparações: " + comp);
                    System.out.println("--------------------------------");
                    encontrado = true;
                    break;
                }
                else if(comparacao < 0){//resultado procurado mais afrente
                    inicio = meio + 1;
                }

                else{//resultado procurado mais para trás
                    fim = meio - 1;
                }
            }

            if(!encontrado){//não encontrado
                System.out.println("--------------------------------");
                System.out.println("Música não encontrada!");
                System.out.println("--------------------------------");
            }


        } catch (IOException e){
            System.out.println("Erro ao buscar musicas!");
        }
    }

    public static void buscarGênero(String genero){
        try(BufferedReader leitor = new BufferedReader(new FileReader("musicas.txt"))){
            ArrayList<String[]> dados = new ArrayList<>();
            int cont = 0;
            String linha;
            while((linha=leitor.readLine())!=null){
                String[] coluna = linha.split(";");
                dados.add(coluna);
            }
            boolean encontrado = false;
            for(String[] generos : dados){
                cont++;
                if(generos[2].equalsIgnoreCase(genero)){
                    System.out.println("-------------------------------");
                    System.out.println("Genero: " + generos[2]);
                    System.out.println("Título: " + generos[0]);
                    System.out.println("Artista: " + generos[1]);
                    System.out.println("Ano de lançamento:  " + generos[3]);
                    System.out.println("-------------------------------");
                    encontrado = true;

                }
            }
            if(!encontrado){
                System.out.println("-------------------------------");
                System.out.println("Gênero não encontrado!");
                System.out.println("-------------------------------");
            }

    }
    catch(IOException e){
            System.out.println("Erro ao buscar gêneros!");
    }
    }


    public static void rankingAvaliacoes(ArrayList<Musica> musicas){

        musicas.sort((a, b) -> Double.compare(
                b.getMediaAvaliacao(),
                a.getMediaAvaliacao()
        ));

        System.out.println("\n-========-= Ranking =-========-\n");

        int limite = Math.min(10, musicas.size());

        for(int i = 0; i < limite; i++){
            Musica m = musicas.get(i);

            System.out.println("\n" + (i+1) + "º LUGAR 🏆");
            System.out.println("Título   : " + m.getTitulo());
            System.out.println("Artista  : " + m.getArtista());
            System.out.println("Gênero   : " + m.getGenero());
            System.out.println("Média    : " + String.format("%.2f", m.getMediaAvaliacao()));
            System.out.println("Avaliações: " + m.getAvaliacoes().size());
            System.out.println("---------------------------------------------");
        }

        if(musicas.size() < 10){
            System.out.println("\nMenos de 10 músicas cadastradas.");
        }

        System.out.println("=============================================\n");
    }

    public static void exibirMediaEAvaliacoes(String tituloBuscado){
        try(BufferedReader leitor = new BufferedReader(new FileReader("avaliações.txt"))){

            String linha;
            double soma = 0;
            int qtd = 0;
            boolean encontrado = false;

            System.out.println("====== AVALIAÇÕES ======");

            while((linha = leitor.readLine()) != null){
                String[] dados = linha.split(";");

                String titulo = dados[0];
                String nome = dados[1];
                double nota = Double.parseDouble(dados[2]);
                String comentario = dados[3];

                if(titulo.equalsIgnoreCase(tituloBuscado)){
                    System.out.println("-------------------------");
                    System.out.println("Usuário: " + nome);
                    System.out.println("Nota: " + nota);
                    System.out.println("Comentário: " + comentario);

                    soma += nota;
                    qtd++;
                    encontrado = true;
                }
            }

            if(encontrado){
                double media = soma / qtd;

                System.out.println("=========================");
                System.out.println("Média da música: " + media);
                System.out.println("Total de avaliações: " + qtd);
                System.out.println("=========================");
            } else {
                System.out.println("Nenhuma avaliação encontrada para essa música.");
            }

        } catch(IOException e){
            System.out.println("Erro ao ler avaliações!");
        }
    }
}