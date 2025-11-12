package controller;
import model.Filme;
import model.FilmeDAO;
import java.sql.SQLException;
import java.util.List;

public class FilmeController {
    private FilmeDAO dao;

    public FilmeController() throws SQLException {
        dao = new FilmeDAO();
    }

    public void adicionarFilme(String titulo, String genero, int ano) throws SQLException {
        Filme f = new Filme();
        f.setTitulo(titulo);
        f.setGenero(genero);
        f.setAno(ano);
        dao.inserir(f);
    }

    public List<Filme> listarFilmes() throws SQLException {
        return dao.listar();
    }
}

