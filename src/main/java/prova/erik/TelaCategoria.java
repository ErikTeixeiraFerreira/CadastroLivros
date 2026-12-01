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

public class TelaCategoria extends JFrame {

    private final JTextField campoId;
    private final JTextField campoNome;

    private final JButton botaoSalvar;
    private final JButton botaoAlterar;
    private final JButton botaoExcluir;
    private final JButton botaoPesquisar;


    private final JTable tabelaCategoria;


    public TelaCategoria(){
        setTitle("Cadastro de Categoria");
        setSize(600, 600);
        setLayout(null);
        setLocationRelativeTo(null);
        // Ao fechar a tela de cadastro de categoria, apenas essa tela é fechada
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false); // Não é permitido redimensionar

        JLabel labelId = new JLabel("ID:");
        labelId.setBounds(40, 25, 50, 25);
        add(labelId);

        JLabel labelNome = new JLabel("Nome:");
        labelNome.setBounds(40, 65, 100, 25);
        add(labelNome);

        campoId = new JTextField();
        campoId.setBounds(90, 25, 50, 20);
        campoId.setEditable(false); // Não é permitido editar o ID
        add(campoId);

        campoNome = new JTextField();
        campoNome.setBounds(90, 65, 150, 20);
        add(campoNome);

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
        String[] colunas = {"ID", "Nome"};
        modeloTabela.setColumnIdentifiers( colunas );

        tabelaCategoria = new JTable( modeloTabela );
        tabelaCategoria.getSelectionModel().addListSelectionListener( e -> selecionar());
        
        JScrollPane scroll = new JScrollPane(tabelaCategoria);
        scroll.setBounds(40, 160, 500, 360);
        add(scroll);

        limparCampos();
        carregarTabela("");
    }

    private void selecionar(){
        int linhaSelecionada = tabelaCategoria.getSelectedRow();
        
        if( linhaSelecionada < 0){
            return;
        }

        try( PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement("SELECT * FROM categoria WHERE id = ?") ){

            stmt.setInt( 1, (int) tabelaCategoria.getValueAt(linhaSelecionada, 0) );
            
            System.out.println("SQL: " + stmt.toString());

            ResultSet result = stmt.executeQuery();

            if( result.next() ){
                campoId.setText( String.valueOf(result.getInt("id")) );
                campoNome.setText( result.getString("nome") );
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
            sql = "SELECT * FROM categoria WHERE nome ILIKE ?";
        }else{
            sql = "SELECT * FROM categoria";
        }
        
        try( PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement(sql) ){

            DefaultTableModel modeloTabela = (DefaultTableModel) tabelaCategoria.getModel();
            modeloTabela.setRowCount(0);

            if( temFiltro ){
                stmt.setString( index, "%" + filtro + "%" );
            }

            // System.out.println("SQL: " + stmt.toString());

            ResultSet result = stmt.executeQuery();

                while( result.next() ){
                    modeloTabela.addRow(new Object[]{
                        result.getInt("id"),
                        result.getString("nome"),
                    });
                }

        } catch( SQLException ex ){
            JOptionPane.showMessageDialog(this, "Falha na conexão com o banco de dados");
            // System.out.println("Falha na conexão com o banco de dados: " + ex.getMessage());
        }
    }

    private boolean validacoes(){
        if( campoNome.getText().isEmpty() ){
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
            return false;
        }

        return true;
    }

    private void limparCampos() {
        campoId.setText("");
        campoNome.setText("");
    }

    private void salvar(){
        int index = 1;

        String nome = campoNome.getText();

        if( !validacoes() ){
            return;
        }


        try( PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement("INSERT INTO categoria( nome ) VALUES ( ? )") ){

            stmt.setString( index++, nome );

            // System.out.println("SQL: " + stmt.toString());
            if( stmt.executeUpdate() > 0 ){
                JOptionPane.showMessageDialog(this, "Categoria cadastrada com sucesso!");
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

        int linhaSelecionada = tabelaCategoria.getSelectedRow();
        
        if( linhaSelecionada < 0){
            JOptionPane.showMessageDialog(this, "Selecione alguma categoria na tela!");
            return;
        }

        String upt = "UPDATE categoria SET nome = ? WHERE id = ?";

        try( PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement(upt) ){

            stmt.setString( index++, campoNome.getText().trim() );
            stmt.setInt( index++, Integer.parseInt( campoId.getText().trim() ) );

            // System.out.println("SQL: " + stmt.toString());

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
        int linhaSelecionada = tabelaCategoria.getSelectedRow();
        
        if( linhaSelecionada < 0){
            JOptionPane.showMessageDialog(this, "Selecione alguma categoria na tela!");
            return;
        }

        String del = "DELETE FROM categoria WHERE id = ?";
        try( PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement(del ) ){

            stmt.setInt( index++ , Integer.parseInt( campoId.getText() ) );

            int resposta = JOptionPane.showConfirmDialog( this, "Deseja excluir a categoria?", "Excluir", JOptionPane.YES_NO_OPTION );

            if( resposta != JOptionPane.YES_OPTION ){
                return;
            }
            
            if( stmt.executeUpdate() > 0 ){
                JOptionPane.showMessageDialog(this, "Categoria excluída com sucesso!");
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
