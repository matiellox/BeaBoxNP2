package view;

import model.Filme;
import model.FilmeDAO;

public class Main {
    public static void main(String[] args) {
        try {
            Filme filme = new Filme();
            filme.setTitulo("Matrix");
            filme.setGenero("Ficção Científica");
            filme.setAno(1999);

            FilmeDAO dao = new FilmeDAO();
            dao.inserir(filme);

            System.out.println("Filme salvo com sucesso!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
