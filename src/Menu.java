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
        //alternante para menu
        int altMenu = 0;
        //---------
        while(altMenu!=-1) {
            System.out.println("===========================================TrackList — Menu===========================================");
            System.out.println("1. Cadastrar nova musica");
            System.out.println("2. Avaliar musica (adicionar avaliacao");
            System.out.println("3. Listar todas as musicas");
            System.out.println("4. Busca sequencial por titulo");
            System.out.println("5. Busca binaria por titulo (lista deve estar ordenada)");
            System.out.println("6. Filtrar por genero");
            System.out.println("7. Ranking das musicas mais bem avaliadas");
            System.out.println("8. Exibir media e avaliacoes de uma musica");
            System.out.println("9. Encerrar");
            System.out.println("===========================================");
            int op = input.nextInt();

            switch (op) {
                case 1:
                        Musica m = new Musica();
                        System.out.println("Digite o nome do musica: ");
                        m.setTitulo(input.next());
                        System.out.println("Digite o genero: ");
                        m.setGenero(input.next());
                        System.out.println("Digite o ano de lançamento: ");
                        m.setAnoLancamento(input.nextInt());
                        musicas.add(m);
                        System.out.println("0.Retornar");
                        System.out.println("1.Encerrar");
                    }
            }
        }
}


