import java.util.ArrayList;
import java.util.Scanner;

public class Avaliacao {
    private String nomeUsuario;
    private double nota;// 0.0 a 10.0
    private String comentario;

    //construtor
    Avaliacao(String nomeUsuario, double nota, String comentario) {
        this.nomeUsuario = nomeUsuario;
        this.nota = nota;
        this.comentario = comentario;
    }


    //getters e setters
    public String getNomeUsuario() {
        return nomeUsuario;
    }
    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public double getNota() {
        return nota;
    }
    public void setNota(double nota) {
        this.nota = nota;
    }

    public String getComentario() {
        return comentario;
    }
    public void setComentario(String comentario) {
        this.comentario = comentario;
    }



    //métodos
    @Override
    public String toString() {
        return  "Nota: " + this.nota + "\n" +
                this.nomeUsuario+ " comenentou: \n"+
                this.comentario;
    }
}

