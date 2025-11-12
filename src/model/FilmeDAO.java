package model;

import dao.Conexao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FilmeDAO {

    public void inserir(Filme filme) throws SQLException {
        Connection conn = Conexao.getConnection();
        String sql = "INSERT INTO filmes (titulo, genero, ano) VALUES (?, ?, ?)";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, filme.getTitulo());
        stmt.setString(2, filme.getGenero());
        stmt.setInt(3, filme.getAno());
        stmt.executeUpdate();
        stmt.close();
        conn.close();
    }

    public List<Filme> listar() throws SQLException {
        List<Filme> lista = new ArrayList<>();
        Connection conn = Conexao.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM filmes");

        while (rs.next()) {
            Filme f = new Filme();
            f.setId(rs.getInt("id"));
            f.setTitulo(rs.getString("titulo"));
            f.setGenero(rs.getString("genero"));
            f.setAno(rs.getInt("ano"));
            lista.add(f);
        }

        rs.close();
        stmt.close();
        conn.close();
        return lista;
    }
}
