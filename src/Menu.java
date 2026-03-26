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
        ArrayList<Musica> musicas = new ArrayList<>();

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
                    adicionarMusica(m);//dados permanentes

                    System.out.println("Música cadastrada com sucesso!");
                    break;

                case 2:
                    if(musicas.isEmpty()){
                        System.out.println("Nenhuma musica encontrada!");
                    }
                    for(int i = 0; i < musicas.size(); i++){
                        System.out.println((i+1)+" - "+ musicas.get(i));
                    }
                    System.out.println("Escolha o número da música");
                    int escolha = input.nextInt();
                    input.nextLine();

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
                        leitorMusicas();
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

    public static void leitorMusicas(){
        try(BufferedReader leitor = new BufferedReader(new FileReader("musicas.txt"))){
            String linha;

            while((linha = leitor.readLine()) != null){
                String[] dado = linha.split(";");

                if(dado.length >= 4) {
                    System.out.println("--------------------------------------------------");
                    System.out.println("Título: " + dado[0]);
                    System.out.println("Artista: " + dado[1]);
                    System.out.println("Gênero: " + dado[2]);
                    System.out.println("Ano de lançamento: " + dado[3]);
                    System.out.println("--------------------------------------------------");
                }
            }
        }
        catch(IOException e){
            System.out.println("Erro ao ler musicas!");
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

    public static void rankingAvaliacoes(){
        try{
            BufferedReader leitorAvaliacoes = new BufferedReader(new FileReader("avaliações.txt"));
            String linha;

            ArrayList<String[]> dados = new ArrayList<>();
            ArrayList<String[]> ranking = new ArrayList<>();

            // Ler arquivo
            while((linha = leitorAvaliacoes.readLine()) != null){
                String[] coluna = linha.split(";");
                dados.add(coluna);
            }

            // 🔥 Agrupar por música (soma + quantidade)
            for(String[] ranks : dados){
                String titulo = ranks[0];
                double nota = Double.parseDouble(ranks[2]);

                boolean achou = false;

                for(String[] r : ranking){
                    if(r[0].equalsIgnoreCase(titulo)){
                        double soma = Double.parseDouble(r[1]) + nota;
                        int qtd = Integer.parseInt(r[2]) + 1;

                        r[1] = String.valueOf(soma);
                        r[2] = String.valueOf(qtd);

                        achou = true;
                        break;
                    }
                }

                if(!achou){
                    ranking.add(new String[]{titulo, String.valueOf(nota), "1"});
                }
            }

            // 📊 Calcular média
            for(String[] r : ranking){
                double soma = Double.parseDouble(r[1]);
                int qtd = Integer.parseInt(r[2]);

                double media = soma / qtd;
                r[1] = String.valueOf(media); // agora vira média
            }

            // 🔽 Ordenar (maior → menor)
            ranking.sort((a, b) -> Double.compare(
                    Double.parseDouble(b[1]),
                    Double.parseDouble(a[1])
            ));

            // 🏆 Mostrar TOP 10
            System.out.println("====== RANKING ======");

            int limite = Math.min(10, ranking.size());

            for(int i = 0; i < limite; i++){
                System.out.println((i+1) + "º lugar");
                System.out.println("Título: " + ranking.get(i)[0]);
                System.out.println("Média: " + ranking.get(i)[1]);
                System.out.println("---------------------");
            }

            if(ranking.size() < 10){
                System.out.println("Menos de 10 músicas cadastradas.");
            }

            leitorAvaliacoes.close();

        } catch(IOException e){
            System.out.println("Erro ao gerar ranking!");
        }
    }
}