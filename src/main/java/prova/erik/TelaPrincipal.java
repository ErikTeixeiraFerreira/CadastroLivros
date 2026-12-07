package prova.erik;


import java.sql.Connection;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class TelaPrincipal extends JFrame {

    public TelaPrincipal() {
        setTitle("Cadastro de Livros");
        setSize(600, 220);
        setLayout(null);
        setLocationRelativeTo(null);
        setResizable(false);
        // Ao fechar a tela principal, o sistema é encerrado
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel labelTitulo = new JLabel("Escolha um cadastro:");
        labelTitulo.setBounds(40, 25, 270, 25);
        add(labelTitulo);

        JButton botaoMarca = new JButton("Autor");
        botaoMarca.setBounds(40, 65, 120, 40);
        botaoMarca.addActionListener(e -> new TelaAutor().setVisible(true));
        add(botaoMarca);

        JButton botaoCategoria = new JButton("Categorias");
        botaoCategoria.setBounds(165, 65, 120, 40);
        botaoCategoria.addActionListener( e -> new TelaCategoria().setVisible(true));
        add(botaoCategoria);

        JButton botaoVeiculo = new JButton("Editora");
        botaoVeiculo.setBounds(290, 65, 120, 40);
        botaoVeiculo.addActionListener( e -> new TelaEditora().setVisible(true));
        add(botaoVeiculo);

        JButton botaoLivro = new JButton("Livro");
        botaoLivro.setBounds(415, 65, 120, 40); 
        botaoLivro.addActionListener( e -> new TelaLivro().setVisible(true));
        add(botaoLivro);

        JButton testarConexaoBD = new JButton("Testar Conexão BD");
        testarConexaoBD.setBounds(40, 115, 495, 40);
        testarConexaoBD.addActionListener( e -> {
            try(Connection conexao = ConexaoBD.getConnection()){
                if(  conexao != null){
                    JOptionPane.showMessageDialog(this, "Conexão com o banco de dados OK");
                } else {
                    JOptionPane.showMessageDialog(this, "Falha na conexão com o banco de dados");
                }
            } catch( SQLException ex){
                JOptionPane.showMessageDialog(this, "Falha na conexão com o banco de dados: ");
            }
        });
        add(testarConexaoBD);
    }
}
