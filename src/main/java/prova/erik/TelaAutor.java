package prova.erik;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;



public class TelaAutor extends JFrame{
    private final JTextField campoId;
    private final JTextField campoNome;
    private final JTextField campoNomeMae;
    private final JTextField campoCidadeNascimento;

    private static JButton botaoSalvar;
    private static JButton botaoAlterar;
    private static JButton botaoExcluir;
    private static JButton botaoPesquisar;

    private final JTable tabelaAutores;


    public TelaAutor() {
        setTitle("Cadastro de Autor");
        setSize(600, 600);
        setLayout(null);
        setLocationRelativeTo(null);
        // Ao fechar a tela de cadastro de autor, apenas essa tela é fechada
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        
        JLabel labelId = new JLabel("ID:");
        labelId.setBounds(40, 25, 50, 25);
        add(labelId);

        JLabel labelNome = new JLabel("Nome:");
        labelNome.setBounds(40, 65, 100, 25);
        add(labelNome);

        JLabel labelNomeMae = new JLabel("Nome da Mãe:");
        labelNomeMae.setBounds(260, 25, 100, 25);
        add(labelNomeMae);

        JLabel labelNascimento = new JLabel("Cidade de Nascimento:");
        labelNascimento.setBounds(260, 65, 150, 25);
        add(labelNascimento);

        campoId = new JTextField();
        campoId.setBounds(90, 25, 50, 20);
        campoId.setEditable(false);
        add(campoId);

        campoNome = new JTextField();
        campoNome.setBounds(90, 65, 150, 20);
        add(campoNome);

        campoNomeMae = new JTextField();
        campoNomeMae.setBounds(350, 25, 150, 25);
        add(campoNomeMae);

        campoCidadeNascimento = new JTextField();
        campoCidadeNascimento.setBounds(390, 65, 70, 25);
        add(campoCidadeNascimento);

        botaoSalvar = new JButton("Salvar");
        botaoSalvar.setBounds(40, 115, 100, 30);
        botaoSalvar.addActionListener(e -> salvar());
        add(botaoSalvar);

        botaoAlterar = new JButton("Alterar");
        botaoAlterar.setBounds(150, 115, 100, 30);
        botaoAlterar.addActionListener(e -> alterar());
        add(botaoAlterar);

        botaoExcluir = new JButton("Excluir");
        botaoExcluir.setBounds(260, 115, 100, 30);
        botaoExcluir.addActionListener(e -> excluir());
        add(botaoExcluir); 

        botaoPesquisar = new JButton("Pesquisar");
        botaoPesquisar.setBounds(370, 115, 100, 30);
        botaoPesquisar.addActionListener(e -> pesquisar());
        add(botaoPesquisar);

        DefaultTableModel modeloTabela = new DefaultTableModel();
        String[] colunas = {"ID", "Nome", "Nome da Mãe", "Cidade de Nascimento"};
        modeloTabela.setColumnIdentifiers(colunas);

        tabelaAutores = new JTable(modeloTabela);
        tabelaAutores.getSelectionModel().addListSelectionListener(e -> selecionar());

        JScrollPane scrollPane = new JScrollPane(tabelaAutores);
        scrollPane.setBounds(40, 160, 500, 360);
        add(scrollPane);


        carregarTabela("");
        limparCampos();
    }

    private void selecionar(){
        int linhaSelecionada = tabelaAutores.getSelectedRow();
        
        if( linhaSelecionada < 0){
            return;
        }

        try( PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement("SELECT * FROM autor WHERE id = ?") ){

            stmt.setInt( 1, (int) tabelaAutores.getValueAt(linhaSelecionada, 0) );
            
            System.out.println("SQL: " + stmt.toString());

            ResultSet result = stmt.executeQuery();

            if( result.next() ){
                campoId.setText( String.valueOf(result.getInt("id")) );
                campoNome.setText( result.getString("nome") );
                campoNomeMae.setText( result.getString("nome_mae") );
                campoCidadeNascimento.setText( result.getString("cidade_nascimento") );
            }

        } catch( SQLException ex ){
            JOptionPane.showMessageDialog(this, "Falha na conexão com o banco de dados");
            System.out.println("Falha na conexão com o banco de dados: " + ex.getMessage());
        }

    }

    private void carregarTabela( String filtro ){
        String sql;
        boolean temFiltro = !filtro.isEmpty();
        int index = 1;

        if( temFiltro ){
            sql = "SELECT * FROM autor WHERE nome ILIKE ?";
        }else{
            sql = "SELECT * FROM autor";
        }
        
        try( PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement(sql) ){

            DefaultTableModel modeloTabela = (DefaultTableModel) tabelaAutores.getModel();
            modeloTabela.setRowCount(0);

            if( temFiltro ){
                stmt.setString( index, "%" + filtro + "%" );
            }
            System.out.println("SQL: " + stmt.toString());
            ResultSet result = stmt.executeQuery();

                while( result.next() ){
                    modeloTabela.addRow(new Object[]{
                        result.getInt("id"),
                        result.getString("nome"),
                        result.getString("nome_mae"),
                        result.getString("cidade_nascimento")
                    });
                }

        } catch( SQLException ex ){
            JOptionPane.showMessageDialog(this, "Falha na conexão com o banco de dados");
            // System.out.println("Falha na conexão com o banco de dados: " + ex.getMessage());
        }
    }

    private boolean validacoes(){
        if( campoNome.getText().isEmpty() || campoNomeMae.getText().isEmpty() || campoCidadeNascimento.getText().isEmpty() ){
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
            return false;
        }

        return true;
    }

    private void limparCampos() {
        campoId.setText("");
        campoNome.setText("");
        campoNomeMae.setText("");
        campoCidadeNascimento.setText("");
    }

    private void salvar(){
        int index = 1;
        
        String nome = campoNome.getText();
        String nomeMae = campoNomeMae.getText();
        String cidadeNascimento = campoCidadeNascimento.getText();

        System.out.println("Nome: " + nome + ", Nome da Mãe: " + nomeMae + ", Cidade de Nascimento: " + cidadeNascimento);

        if( !validacoes() ){
            return;
        }

        try( PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement("INSERT INTO autor(nome, nome_mae, cidade_nascimento) VALUES (?, ?, ?)") ){

            stmt.setString( index++, nome );
            stmt.setString( index++, nomeMae ); 
            stmt.setString( index++, cidadeNascimento ); 

            System.out.println("SQL: " + stmt.toString());
            if( stmt.executeUpdate() > 0 ){
                JOptionPane.showMessageDialog(this, "Autor cadastrado com sucesso!");
            }

        } catch( SQLException ex ){
            JOptionPane.showMessageDialog(this, "Falha na conexão com o banco de dados");
            System.out.println("Falha na conexão com o banco de dados: " + ex.getMessage());
        }

        limparCampos();
        carregarTabela("");
    }
  
    private void alterar(){
        int index = 1;

        int linhaSelecionada = tabelaAutores.getSelectedRow();
        
        if( linhaSelecionada < 0){
            JOptionPane.showMessageDialog(this, "Selecione algum autor na tela!");
            return;
        }

        String upt = "UPDATE autor SET nome = ?, nome_mae=?, cidade_nascimento=? WHERE id = ?";

        try( PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement(upt) ){

            stmt.setString( index++, campoNome.getText() ) ;
            stmt.setString( index++, campoNomeMae.getText() );
            stmt.setString( index++, campoCidadeNascimento.getText() );
            stmt.setInt( index++, Integer.parseInt( campoId.getText() ) );

            System.out.println("SQL: " + stmt.toString());

            if( stmt.executeUpdate() > 0 ){
                JOptionPane.showMessageDialog(this, "Cadastro atualizado com sucesso!");
            }

        } catch( SQLException ex ){
            JOptionPane.showMessageDialog(this, "Falha na conexão com o banco de dados");
            System.out.println("Falha na conexão com o banco de dados: " + ex.getMessage());
        }
        
        limparCampos();
        carregarTabela("");
    }

    private void excluir(){

        int index = 1;

        int linhaSelecionada = tabelaAutores.getSelectedRow();
        
        if( linhaSelecionada < 0){
            JOptionPane.showMessageDialog(this, "Selecione algum autor na tela!");
            return;
        }

        String del = "DELETE FROM autor WHERE id = ?";
        try( PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement(del ) ){

            stmt.setInt( index++ , Integer.parseInt( campoId.getText() ) );

            int resposta = JOptionPane.showConfirmDialog( this, "Deseja excluir o autor?", "Excluir", JOptionPane.YES_NO_OPTION );

            if( resposta != JOptionPane.YES_OPTION ){
                return;
            }
            
            if( stmt.executeUpdate() > 0 ){
                JOptionPane.showMessageDialog(this, "Autor excluído com sucesso!");
            }else{
                JOptionPane.showMessageDialog(this, "Algo deu errado!");
            }
            
        } catch( SQLException ex ){
            JOptionPane.showMessageDialog(this, "Falha na conexão com o banco de dados");
            System.out.println("Falha na conexão com o banco de dados: " + ex.getMessage());
        }

        limparCampos();
        carregarTabela("");
    }
    
    private void pesquisar(){
        carregarTabela(campoNome.getText());
    }
}
