import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Musica {
    private String titulo;
    private String artista;
    private String genero;
    private int anoLancamento;
    private ArrayList<Avaliacao> avaliacoes;


//dedicado a construtores//
    Musica(String titulo, String artista, String genero, int anoLancamento){
        this.titulo = titulo;
        this.artista = artista;
        this.genero = genero;
        this.anoLancamento = anoLancamento;
        this.avaliacoes = new ArrayList<>();
    }
    Musica(String titulo, String artista, String genero){
        this.titulo = titulo;
        this.artista = artista;
        this.genero = genero;
        this.anoLancamento = 0;
        this.avaliacoes = new ArrayList<>();
    }
    Musica(String titulo, String artista){
        this.titulo = titulo;
        this.artista = artista;
        this.genero = null;
        this.anoLancamento = 0;
        this.avaliacoes = new ArrayList<>();
    }
    Musica(String titulo){
        this.titulo = titulo;
        this.artista = null;
        this.genero = null;
        this.anoLancamento = 0;
        this.avaliacoes = new ArrayList<>();
    }
    Musica(){
        this.titulo = null;
        this.artista = null;
        this.genero = null;
        this.anoLancamento = 0;
        this.avaliacoes = new ArrayList<>();
    }

    public String getTitulo() {
        if(titulo == null){
            System.out.println("Nenhum titulo foi adicionado.");
        }
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getArtista() {
        if(artista == null){
            System.out.println("Nenhum artista foi adicionado.");
        }
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public String getGenero() {
        if(genero == null){
            System.out.println("Nenhum gênero foi adicionado.");
        }
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getAnoLancamento() {
        if(anoLancamento == 0){
            System.out.println("Ano de lançamento não definido.");
        }
        return anoLancamento;
    }

    public void setAnoLancamento(int anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    public ArrayList<Avaliacao> getAvaliacoes() {
        return avaliacoes;
    }

    public void setAvaliacoes(Avaliacao a) {
        this.avaliacoes.add(a);
    }

    //dedicado a métodos

    public int getTotalAvaliacoes(){
        return avaliacoes.size();
    }

    public double getMediaAvaliacao(){
        if(avaliacoes.isEmpty()){
            return 0;
        }
        double soma = 0;
        for(Avaliacao a : avaliacoes){
            soma += a.getNota();
        }

        return soma / avaliacoes.size();
    }

    public void adicionarAvaliacao(Avaliacao a){
        avaliacoes.add(a);
    }

    public static void leitorMusicas(){
        try(BufferedReader leitor = new BufferedReader(new FileReader("musicas.txt"))){
            String linha;
            int contador = 0;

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

    @Override
    public String toString() {
        return  "Título: "+this.titulo+"\n"+
                "Artista: "+this.artista+
                "\nAno: "+this.anoLancamento+
                "\nGênero: "+ this.genero;
    }
}