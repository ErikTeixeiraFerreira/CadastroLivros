package prova.erik;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;



public class TelaLivro extends JFrame {
    private final JTextField campoId;
    private final JTextField campoIssn;
    private final JTextField campoNome;
    private final JTextField campoResenha;
    private final JTextField campoAnoPublicacao;

    private final JButton botaoSalvar;
    private final JButton botaoAlterar;
    private final JButton botaoExcluir;
    private final JButton botaoPesquisar;
    private final JButton botaoCapitulos;

    private final JTable tabelaLivro;

    private final JComboBox<Categoria> comboCategoria;
    private final JComboBox<Editora> comboEditora;
    private final JComboBox<Autor> comboAutor;

    

    public TelaLivro(){
        setTitle("Cadastro de Livros");
        setSize(680, 600);
        setLayout(null);
        setLocationRelativeTo(null);
        // Ao fechar a tela de cadastro de livro, apenas essa tela é fechada
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false); // Não é permitido redimensionar

        // Labels
        JLabel labelId = new JLabel("ID:");
        labelId.setBounds(40, 25, 20, 25);
        add(labelId);

        JLabel labelIssn = new JLabel("Issn:");
        labelIssn.setBounds(40, 65, 30, 25);
        add(labelIssn);

        JLabel labelNome = new JLabel("Nome:");
        labelNome.setBounds(150, 25, 40, 25);
        add(labelNome);

        JLabel labelResenha = new JLabel("Resenha:");
        labelResenha.setBounds(150, 65, 80, 25);
        add(labelResenha);

        JLabel labelAnoPublicao = new JLabel("Ano da Publicação: ");
        labelAnoPublicao.setBounds(300, 25, 120, 25);
        add(labelAnoPublicao);

        // Labels JComboBox
        JLabel labelCategoria = new JLabel("Categoria: ");
        labelCategoria.setBounds(300, 65,80,25);
        add(labelCategoria);

        JLabel labelAutor = new JLabel("Autor: ");
        labelAutor.setBounds(470, 25, 40,25);
        add(labelAutor);

        JLabel labelEditora = new JLabel("Editora: ");
        labelEditora.setBounds( 470, 65, 70, 25 );
        add(labelEditora);

        // Campos
        campoId = new JTextField();
        campoId.setBounds(70, 25, 30, 20);
        campoId.setEditable(false);
        add(campoId);

        campoIssn = new JTextField();
        campoIssn.setBounds(70, 65, 70, 20);
        add(campoIssn);

        campoNome = new JTextField();
        campoNome.setBounds(200, 25, 90, 25);
        add(campoNome);

        campoResenha = new JTextField();
        campoResenha.setBounds(210, 65, 80, 25);
        add(campoResenha);

        campoAnoPublicacao = new JTextField();
        campoAnoPublicacao.setBounds(415, 25, 40, 25);
        add(campoAnoPublicacao);

        // JComboBox
        comboCategoria = new JComboBox<>();
        comboCategoria.setBounds(365, 65, 90, 25);
        carregarCategorias();
        add(comboCategoria);
        
        comboAutor = new JComboBox<>();
        comboAutor.setBounds( 510, 25, 110,25 );
        carregarAutores();
        add(comboAutor);

        comboEditora = new JComboBox<>();
        comboEditora.setBounds(520, 65, 110, 25);
        carregarEditoras();
        add(comboEditora);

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

        botaoCapitulos = new JButton("Capítulos");
        botaoCapitulos.setBounds(480, 115, 100, 30);
        botaoCapitulos.setEnabled(false); // Inativo por padrão
        add(botaoCapitulos);


        // Tabela Livro
        DefaultTableModel modeloTabela = new DefaultTableModel();
        String[] colunas = {"ID", "Issn", "Nome", "Resenha", "Ano da Publicação"};
        modeloTabela.setColumnIdentifiers( colunas );

        tabelaLivro = new JTable( modeloTabela );
        tabelaLivro.getSelectionModel().addListSelectionListener(e -> {
            // Para acionar apenas 1 vez por clique, meu mouse está com double click
            if (!e.getValueIsAdjusting()) {
                selecionar();
            }
        });

        JScrollPane scroll = new JScrollPane(tabelaLivro);
        scroll.setBounds(40, 160, 590, 360);
        add(scroll);

        carregarTabela("");
        limparCampos();

    }
    
    private void carregarTabela(String filtro){
        String sql;
        int index = 1;

        if(  !filtro.isEmpty() ){
            sql = "SELECT * FROM livro WHERE nome ILIKE ? ORDER BY id";
        }else{
            sql = "SELECT * FROM livro ORDER BY id;";
        }
        
        try( PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement(sql) ){

            DefaultTableModel modeloTabela = (DefaultTableModel) tabelaLivro.getModel();
            modeloTabela.setRowCount(0);

            if( !filtro.isEmpty() ){
                stmt.setString( index++, "%" + filtro + "%" );
            }

            ResultSet result = stmt.executeQuery();

                while( result.next() ){
                    modeloTabela.addRow(new Object[]{
                        result.getInt("id"),
                        result.getString("issn"),
                        result.getString("nome"),
                        result.getString("resenha"),
                        result.getInt("ano_publicacao")
                    });
                }

        } catch( SQLException ex ){
            JOptionPane.showMessageDialog(this, "Algo deu errado");
            System.out.println("Falha na conexão com o banco de dados: " + ex.getMessage());
        }
    }

    private void limparCampos(){
        campoIssn.setText("");
        campoNome.setText("");
        campoResenha.setText("");
        campoAnoPublicacao.setText("");
    }

    private void buscarComboBox(int idAutor, int idEditora, int idCategoria) {
        for (int i = 0; i < comboAutor.getItemCount(); i++) {
            if (comboAutor.getItemAt(i).getId() == idAutor) {
                comboAutor.setSelectedIndex(i);
                break;
            }
        }

        for (int i = 0; i < comboEditora.getItemCount(); i++) {
            if (comboEditora.getItemAt(i).getId() == idEditora) {
                comboEditora.setSelectedIndex(i);
                break;
            }
        }

        for (int i = 0; i < comboCategoria.getItemCount(); i++) {
            if (comboCategoria.getItemAt(i).getId() == idCategoria) {
                comboCategoria.setSelectedIndex(i);
                break;
            }
        }
    }

    private void selecionar(){
        int index = 1;
        int linhaSelecionada = tabelaLivro.getSelectedRow();
        String sql = "SELECT * FROM livro WHERE id = ?";
        
        if( linhaSelecionada < 0){
            return;
        }
        try( PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement(sql) ){

            stmt.setInt( index++, (int) tabelaLivro.getValueAt(linhaSelecionada, 0) );
            
            ResultSet result = stmt.executeQuery();

            if( result.next() ){

                campoId.setText( String.valueOf(result.getInt("id")) );
                campoIssn.setText( String.valueOf(result.getInt("issn")) );
                campoNome.setText( result.getString("nome") );
                campoResenha.setText( result.getString("resenha") );
                campoAnoPublicacao.setText( String.valueOf( result.getInt("ano_publicacao") ));
                int idAutor = result.getInt("fk_autor");
                int idEditora = result.getInt("fk_editora");
                int idCategoria = result.getInt("fk_categoria");
                
                buscarComboBox(idAutor, idEditora, idCategoria);

                botaoCapitulos.setEnabled(true);
                botaoCapitulos.addActionListener(e -> {
                    int idLivro = Integer.parseInt(campoId.getText());
                    TelaCapitulos dialog = new TelaCapitulos(this, idLivro);
                    dialog.setVisible(true);
                });
            }

        } catch( SQLException ex ){
            JOptionPane.showMessageDialog(this, "Falha na conexão com o banco de dados");
        }        
    }

    private boolean validacoes(){

        if( campoIssn.getText().isEmpty() || campoNome.getText().isEmpty() || campoResenha.getText().isEmpty() || campoAnoPublicacao.getText().isEmpty() ){
            JOptionPane.showMessageDialog(this," Preencha os campos!");
            return false;
        }
        
        try {
            int t1 = Integer.parseInt( campoIssn.getText() );
            int t2 = Integer.parseInt( campoAnoPublicacao.getText() );

            t1 = 0;
            t2 = 0;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Preencha os campos do issn e ano de publicação com números. Exemplo: 1234789 e 1234");
            return false;
        }

        Autor testAutor = (Autor)comboAutor.getSelectedItem();
        Categoria testCategoria = (Categoria)comboCategoria.getSelectedItem();
        Editora testEditora = (Editora)comboEditora.getSelectedItem();

        if ( testAutor == null || testCategoria == null || testEditora == null){
            JOptionPane.showMessageDialog(this, "Selecione um(a) autor, categoria e editora");
            return false;
        }

        return true;
    }

    private void salvar(){
        int index = 1;

        String sql = "INSERT INTO livro( issn, nome, resenha, ano_publicacao, fk_categoria, fk_autor, fk_editora ) VALUES (?, ?, ?, ?, ?, ?, ? )";

        String nome = campoNome.getText();
        String resenha = campoResenha.getText();
   

        if( !validacoes() ){
            return;
        }

        int issn = Integer.parseInt( campoIssn.getText() );
        int ano = Integer.parseInt( campoAnoPublicacao.getText() );

       try (PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {
            Categoria cat = (Categoria) comboCategoria.getSelectedItem();
            Autor aut = (Autor) comboAutor.getSelectedItem();
            Editora edit = (Editora) comboEditora.getSelectedItem();

            stmt.setInt(index++, issn);
            stmt.setString(index++, nome);
            stmt.setString(index++, resenha);
            stmt.setInt(index++, ano);
            stmt.setInt(index++, cat.getId());
            stmt.setInt(index++, aut.getId());
            stmt.setInt(index++, edit.getId());
            
            if (stmt.executeUpdate() > 0) {
                ResultSet rs = stmt.getGeneratedKeys();

                if (rs.next()) {
                    int idLivro = rs.getInt(1); 
                    
                    JOptionPane.showMessageDialog(this, "Livro pré-cadastrado! Agora cadastre pelo menos um capítulo.");
                    
                    TelaCapitulos dialog = new TelaCapitulos(this, idLivro);
                    dialog.setVisible(true);

                    if (!possuiCapitulos(idLivro)) {

                        deletarLivroCancelado(idLivro);
                        JOptionPane.showMessageDialog(this, "Cadastro cancelado: o livro foi removido por não ter capítulos.");
                    } else {

                        JOptionPane.showMessageDialog(this, "Livro e capítulos cadastrados com sucesso!");
                    }
                }
            }

        } catch( SQLException ex ){
            JOptionPane.showMessageDialog(this, "Algo deu errado ao tentar salvar um livro");
            
        }

        carregarTabela("");
        limparCampos();
    }

    private void alterar(){
        int index = 1;

        int linha = tabelaLivro.getSelectedRow();

        String nome = campoNome.getText();
        String resenha = campoResenha.getText();

        if( linha < 0 ){
            JOptionPane.showMessageDialog(this, "Selecione uma linha na tabela de livros!");
            return;
        }

        int issn = Integer.parseInt( campoIssn.getText() );
        int ano = Integer.parseInt( campoAnoPublicacao.getText() );

        String sql = "UPDATE livro SET issn = ?, nome = ?, resenha = ?, ano_publicacao = ?, fk_categoria = ?, fk_autor = ?, fk_editora = ? WHERE id = ?";

        try( PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement(sql) ){
            
            Categoria cat = (Categoria) comboCategoria.getSelectedItem();
            Autor aut = (Autor) comboAutor.getSelectedItem();
            Editora edit = (Editora) comboEditora.getSelectedItem();

            stmt.setInt( index++, issn );
            stmt.setString( index++, nome );
            stmt.setString( index++, resenha );
            stmt.setInt( index++, ano);
            stmt.setInt( index++, cat.getId() );
            stmt.setInt( index++, aut.getId() );
            stmt.setInt( index++, edit.getId() );
            stmt.setInt( index++, Integer.parseInt( campoId.getText() ) );

            if( stmt.executeUpdate() > 0 ){
                JOptionPane.showMessageDialog(this, "Informações do livro alteradas com sucesso! Para alterar das especificações, por favor, aperte no botão Informações.");
            }

        }catch( SQLException e ){
            JOptionPane.showMessageDialog(this, "Algo deu errado enquanto alteravamos um livro");
        }

        carregarTabela("");
        limparCampos();
    }

    private void excluir(){
        int index = 1;
        int linhaSelecionada = tabelaLivro.getSelectedRow();
        
        if( linhaSelecionada < 0){
            JOptionPane.showMessageDialog(this, "Selecione algum livro na tela!");
            return;
        }

        String del = "DELETE FROM livro WHERE id = ?";
        try( PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement(del ) ){

            stmt.setInt( index++ , Integer.parseInt( campoId.getText() ) );

            int resposta = JOptionPane.showConfirmDialog( this, "Você realmente deseja excluir o livro? Seus capitulos serão apagadas junto!", "Excluir", JOptionPane.YES_NO_OPTION );

            if( resposta != JOptionPane.YES_OPTION ){
                return;
            }
            
            if( stmt.executeUpdate() > 0 ){
                JOptionPane.showMessageDialog(this, "Livro e Capitulos excluídas com sucesso!");
            }
            
        } catch( SQLException ex ){
            JOptionPane.showMessageDialog(this, "Algo deu errado");
        }

        carregarTabela("");
        limparCampos();
    }

    private void pesquisar(){
        carregarTabela( campoNome.getText() );
    }

    // Métodos para carregar os JComboBox
    private void carregarAutores(  ){
        comboAutor.removeAllItems();
        String sql = "SELECT * FROM autor";
      
        try( PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement(sql) ){

           
            
            ResultSet result = stmt.executeQuery();
            while( result.next() ){

                Autor autor = new Autor(
                    result.getInt("id"),
                    result.getString("nome"),
                    result.getString("nome_mae"),
                    result.getString("cidade_nascimento")
                ); 
                comboAutor.addItem( autor );
            }
        } catch( SQLException ex ){
            JOptionPane.showMessageDialog(this, "Falha na conexão com o banco de dados");
            
        }

    }

    private void carregarEditoras(  ){

        comboEditora.removeAllItems();
        String sql = "SELECT * FROM editora";

        try( PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement(sql) ){
            ResultSet result = stmt.executeQuery();

            while( result.next() ){
                Editora editora = new Editora(
                    result.getInt("id"),
                    result.getString("nome"),
                    result.getString("editor_chefe"),
                    result.getInt("ano_fundacao")
                );
                comboEditora.addItem( editora );
            }
        }catch( SQLException e){
            JOptionPane.showMessageDialog(this, "Falha na conexão com o banco de dados");
        }
    }

    private void carregarCategorias(  ){
        comboCategoria.removeAllItems();

        String sql = "SELECT * FROM categoria";

        try( PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement(sql) ){

            ResultSet result = stmt.executeQuery();
                while( result.next() ){

                    Categoria cat = new Categoria(
                        result.getInt("id"),
                        result.getString("nome")
                    );

                    comboCategoria.addItem( cat );
                }

        } catch( SQLException ex ){
            JOptionPane.showMessageDialog(this, "Falha na conexão com o banco de dados");

        }
    }

    // Métodos responsáveis por apagar um livro quando um usuário fecha a tela de Especificações do livro(Capitulos)
    private boolean possuiCapitulos(int idLivro) {

        int index = 1;
        String sql = "SELECT COUNT(*) FROM capitulo WHERE fk_livro = ?";

        try (PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement(sql)) {

            stmt.setInt(index++, idLivro);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                return rs.getInt(1) > 0;

            }

        } catch (SQLException ex) {

            System.out.println("Erro ao verificar capítulos: " + ex.getMessage());
        }

        return false;
    }

    private void deletarLivroCancelado(int idLivro) {

    int index = 1;
    String sql = "DELETE FROM livro WHERE id = ?";

    try (PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement(sql)) {

        stmt.setInt(index++, idLivro);
        stmt.executeUpdate();

    } catch (SQLException ex) {

        System.out.println("Erro ao desfazer livro: " + ex.getMessage());
    }
}

}
