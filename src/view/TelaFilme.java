package view;
import controller.FilmeController;
import model.Filme;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;

public class TelaFilme extends JFrame {
    private JTextField txtTitulo, txtGenero, txtAno;
    private JTextArea areaLista;
    private FilmeController controller;

    public TelaFilme() throws SQLException {
        setTitle("Catálogo de Filmes");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        try {
            controller = new FilmeController();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro de conexão com o banco: " + e.getMessage());
        }

        add(new JLabel("Título:"));
        txtTitulo = new JTextField(20);
        add(txtTitulo);

        add(new JLabel("Gênero:"));
        txtGenero = new JTextField(20);
        add(txtGenero);

        add(new JLabel("Ano:"));
        txtAno = new JTextField(5);
        add(txtAno);

        JButton btnSalvar = new JButton("Salvar");
        add(btnSalvar);

        areaLista = new JTextArea(10, 30);
        add(new JScrollPane(areaLista));

        btnSalvar.addActionListener(e -> {
            try {
                controller.adicionarFilme(txtTitulo.getText(), txtGenero.getText(), Integer.parseInt(txtAno.getText()));
                listar();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao salvar: " + ex.getMessage());
            }
        });

        listar();
        setVisible(true);
    }

    private void listar() throws SQLException {
        areaLista.setText("");
        for (Filme f : controller.listarFilmes()) {
            areaLista.append(f.getTitulo() + " - " + f.getGenero() + " (" + f.getAno() + ")\n");
        }
    }

    public static void main(String[] args) {
        try {
            new TelaFilme();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
