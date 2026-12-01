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

public class TelaEditora extends JFrame {

    private final JTextField campoId;
    private final JTextField campoNome;
    private final JTextField campoEditorChefe;
    private final JTextField campoAnoFundacao;

    private final JButton botaoSalvar;
    private final JButton botaoAlterar;
    private final JButton botaoExcluir;
    private final JButton botaoPesquisar;

    private final JTable tabelaEditora;

    public TelaEditora(){

        setTitle("Cadastro de Editora");
        setSize(600, 600);
        setLayout(null);
        setLocationRelativeTo(null);
        // Ao fechar a tela de cadastro de editora, apenas essa tela é fechada
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false); // Não é permitido redimensionar

        // Labels
        JLabel labelId = new JLabel("ID:");
        labelId.setBounds(40, 25, 50, 25);
        add(labelId);

        JLabel labelNome = new JLabel("Nome:");
        labelNome.setBounds(40, 65, 100, 25);
        add(labelNome);

        JLabel labelNomeMae = new JLabel("Editor Chefe:");
        labelNomeMae.setBounds(260, 25, 100, 25);
        add(labelNomeMae);

        JLabel labelNascimento = new JLabel("Ano de Fundação:");
        labelNascimento.setBounds(260, 65, 150, 25);
        add(labelNascimento);

        // Campos
        campoId = new JTextField();
        campoId.setBounds(90, 25, 50, 20);
        campoId.setEditable(false);
        add(campoId);

        campoNome = new JTextField();
        campoNome.setBounds(90, 65, 150, 20);
        add(campoNome);

        campoEditorChefe = new JTextField();
        campoEditorChefe.setBounds(350, 25, 150, 25);
        add(campoEditorChefe);

        campoAnoFundacao = new JTextField();
        campoAnoFundacao.setBounds(390, 65, 70, 25);
        add(campoAnoFundacao);

        // Botões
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
        String[] colunas = {"ID", "Nome", "Editor Chefe", "Ano de Fundação"};
        modeloTabela.setColumnIdentifiers( colunas );

        tabelaEditora = new JTable(modeloTabela);
        tabelaEditora.getSelectionModel().addListSelectionListener( e -> selecionar() );

        JScrollPane scroll = new JScrollPane( tabelaEditora );
        scroll.setBounds(40, 160, 500, 360);

        add(scroll);

        limparCampos();
        carregarTabela("");
    }

    private void selecionar(){
        int linhaSelecionada = tabelaEditora.getSelectedRow();
        
        if( linhaSelecionada < 0){
            return;
        }

        try( PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement("SELECT * FROM editora WHERE id = ?") ){

            stmt.setInt( 1, (int) tabelaEditora.getValueAt(linhaSelecionada, 0) );

            ResultSet result = stmt.executeQuery();

            if( result.next() ){
                campoId.setText( String.valueOf(result.getInt("id")) );
                campoNome.setText( result.getString("nome") );
                campoEditorChefe.setText( result.getString("editor_chefe") );
                campoAnoFundacao.setText( String.valueOf( result.getInt("ano_fundacao") ) );
            }

        } catch( SQLException ex ){
            JOptionPane.showMessageDialog(this, "Falha na conexão com o banco de dados");
            System.out.println("Falha na conexão com o banco de dados: " + ex.getMessage());
        }

    }

    private boolean validacoes(){
        if( campoNome.getText().isEmpty() || campoEditorChefe.getText().isEmpty() || campoAnoFundacao.getText().isEmpty() ){
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
            return false;
        }

        try{
           int t = Integer.parseInt( campoAnoFundacao.getText() );           
        }catch( NumberFormatException e ){
            JOptionPane.showMessageDialog(this, "Insira um número no campo ano de fundação");
            return false;
        }

        return true;
    }

    private void limparCampos() {
        campoId.setText("");
        campoNome.setText("");
        campoEditorChefe.setText("");
        campoAnoFundacao.setText("");
    }

    private void carregarTabela( String filtro ){
        String sql;
        boolean temFiltro = !filtro.trim().isEmpty();
        int index = 1;

        if( temFiltro ){
            sql = "SELECT * FROM editora WHERE nome ILIKE ?";
        }else{
            sql = "SELECT * FROM editora";
        }
        
        try( PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement(sql) ){

            DefaultTableModel modeloTabela = (DefaultTableModel) tabelaEditora.getModel();
            modeloTabela.setRowCount(0);

            if( temFiltro ){
                stmt.setString( index++, "%" + filtro + "%" );
            }

            ResultSet result = stmt.executeQuery();

                while( result.next() ){
                    modeloTabela.addRow(new Object[]{
                        result.getInt("id"),
                        result.getString("nome"),
                        result.getString("editor_chefe"),
                        result.getString("ano_fundacao")
                    });
                }

        } catch( SQLException ex ){
            JOptionPane.showMessageDialog(this, "Falha na conexão com o banco de dados");
            System.out.println("Falha na conexão com o banco de dados: " + ex.getMessage());
        }
    }

    private void salvar(){
        int index = 1;

        String nome = campoNome.getText();
        String editorChefe = campoEditorChefe.getText();
        String anoFundacao = campoAnoFundacao.getText();

        if( !validacoes() ){
            return;
        }

        try( PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement("INSERT INTO editora(nome, editor_chefe, ano_fundacao) VALUES (?, ?, ?)") ){

            stmt.setString( index++, nome );
            stmt.setString( index++, editorChefe ); 
            stmt.setInt( index++, Integer.parseInt( anoFundacao ) ); 

            System.out.println("SQL: " + stmt.toString());
            if( stmt.executeUpdate() > 0 ){
                JOptionPane.showMessageDialog(this, "Editora cadastrado(a) com sucesso!");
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

        int linhaSelecionada = tabelaEditora.getSelectedRow();
        
        if( linhaSelecionada < 0){
            JOptionPane.showMessageDialog(this, "Selecione algum editora na tela!");
            return;
        }

        String upt = "UPDATE editora SET nome = ?, editor_chefe = ?, ano_fundacao = ? WHERE id = ?";

        try( PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement(upt) ){

            stmt.setString( index++, campoNome.getText() );
            stmt.setString( index++, campoEditorChefe.getText() );
            stmt.setInt( index++, Integer.parseInt( campoAnoFundacao.getText() ) );

            stmt.setInt( index++, Integer.parseInt( campoId.getText() ) );


            if( stmt.executeUpdate() > 0 ){
                JOptionPane.showMessageDialog(this, "Informações atualizadas com sucesso!");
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

        int linhaSelecionada = tabelaEditora.getSelectedRow();
        
        if( linhaSelecionada < 0){
            JOptionPane.showMessageDialog(this, "Selecione alguma editora na tela!");
            return;
        }

        String del = "DELETE FROM editora WHERE id = ?";
        try( PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement(del ) ){

            stmt.setInt( index++ , Integer.parseInt( campoId.getText() ) );

            int resposta = JOptionPane.showConfirmDialog( this, "Deseja excluir a editora selecionada?", "Excluir", JOptionPane.YES_NO_OPTION );

            if( resposta != JOptionPane.YES_OPTION ){
                return;
            }
            
            if( stmt.executeUpdate() > 0 ){
                JOptionPane.showMessageDialog(this, "Editora excluída com sucesso!");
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
