package prova.erik;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class TelaCapitulos extends JDialog {
    private final JTextField campoId;
    private final JTextField campoNumero;
    private final JTextField campoTitulo;
    private final JTextField campoPaginaInicial;
    private final JTextField campoPaginaFinal;
    private final JTextArea campoResumo;

    private final JButton botaoSalvarCapitulo;
    private final JButton botaoAlterarCapitulo;
    private final JButton botaoExcluirCapitulo;
    private final JButton botaoPesquisarCapitulo;

    private final JTable tabelaCapitulo;

    private int idLivro = 0;

    // Acionada quando o botão Informações é clicado na TelaLivro
    public TelaCapitulos( JFrame dono, int idLivro ) {

        super(dono, "Capítulos do Livro", true);
        
        setSize(650, 600);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        
        // Labels
        JLabel labelId = new JLabel("ID:");
        labelId.setBounds(40, 25, 20, 25);
        add(labelId);

        JLabel labelNumero = new JLabel("Numero:");
        labelNumero.setBounds(40, 65, 30, 25);
        add(labelNumero);

        JLabel labelTitulo = new JLabel("Título:");
        labelTitulo.setBounds(150, 25, 40, 25);
        add(labelTitulo);

        JLabel labelInicial = new JLabel("Página Inicial:");
        labelInicial.setBounds(150, 65, 80, 25);
        add(labelInicial);

        JLabel labelFinal = new JLabel("Página Final: ");
        labelFinal.setBounds(300, 25, 80, 25);
        add(labelFinal);

        JLabel labelResumo = new JLabel("Resumo: ");
        labelResumo.setBounds(290, 65, 60,25);
        add(labelResumo);

        // Campos
        campoId = new JTextField();
        campoId.setBounds(70, 25, 30, 20);
        campoId.setEditable(false);
        add(campoId);

        campoNumero = new JTextField();
        campoNumero.setBounds(70, 65, 70, 20);
        add(campoNumero);

        campoTitulo = new JTextField();
        campoTitulo.setBounds(200, 25, 90, 25);
        add(campoTitulo);

        campoPaginaInicial = new JTextField();
        campoPaginaInicial.setBounds(235, 65, 40, 25);
        add(campoPaginaInicial);

        campoPaginaFinal = new JTextField();
        campoPaginaFinal.setBounds(380, 25, 40, 25);
        add(campoPaginaFinal);

        campoResumo = new JTextArea();
        campoResumo.setLineWrap(true);
        campoResumo.setWrapStyleWord(true);

        JScrollPane scrollCampoResumo = new JScrollPane(campoResumo);
        scrollCampoResumo.setBounds(355, 65, 160, 70);
        add(scrollCampoResumo);
        
        // Botões
        botaoSalvarCapitulo = new JButton("Salvar");
        botaoSalvarCapitulo.setBounds(40, 145, 100, 30);
        botaoSalvarCapitulo.addActionListener(e -> salvar());
        add(botaoSalvarCapitulo);

        botaoAlterarCapitulo = new JButton("Alterar");
        botaoAlterarCapitulo.setBounds(150, 145, 100, 30);
        botaoAlterarCapitulo.addActionListener(e -> alterar());
        add(botaoAlterarCapitulo);

        botaoExcluirCapitulo = new JButton("Excluir");
        botaoExcluirCapitulo.setBounds(260, 145, 100, 30);
        botaoExcluirCapitulo.addActionListener(e -> excluir());
        add(botaoExcluirCapitulo); 

        botaoPesquisarCapitulo = new JButton("Pesquisar");
        botaoPesquisarCapitulo.setBounds(370, 145, 100, 30);
        botaoPesquisarCapitulo.addActionListener(e -> pesquisar());
        add(botaoPesquisarCapitulo);

        this.idLivro = idLivro;
        
        DefaultTableModel modeloTabela = new DefaultTableModel();
        String[] colunas = {"Id", "Número", "Título", "Página Inicial", "Página Final", "Resumo"};
        modeloTabela.setColumnIdentifiers(colunas);

        tabelaCapitulo = new JTable(modeloTabela);
        tabelaCapitulo.getSelectionModel().addListSelectionListener( e -> selecionar() );

        JScrollPane scroll = new JScrollPane(tabelaCapitulo);
        scroll.setBounds(20, 180, 590, 360);
        add(scroll);

        limparCampos();
        carregarTabela("");
    }

private void carregarTabela(String filtro) {
    String sql;
    boolean temFiltro = !filtro.trim().isEmpty();

    if (temFiltro) {
        sql = "SELECT * FROM capitulo WHERE fk_livro = ? AND titulo ILIKE ?";
    } else {
        sql = "SELECT * FROM capitulo WHERE fk_livro = ?";
    }

    try (PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement(sql)) {
        stmt.setInt(1, this.idLivro); 

        if (temFiltro) {
            stmt.setString(2, "%" + filtro + "%"); 
        }

        DefaultTableModel modelo = (DefaultTableModel) tabelaCapitulo.getModel();
        modelo.setRowCount(0);

        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            modelo.addRow(new Object[]{
                rs.getInt("id"),
                rs.getInt("numero"),
                rs.getString("titulo"),
                rs.getInt("pagina_inicial"),
                rs.getInt("pagina_final"),
                rs.getString("resumo")
            });
        }
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, "Erro ao carregar capítulos: " + ex.getMessage());
    }
}

    private void selecionar() {
        int linhaSelecionada = tabelaCapitulo.getSelectedRow();

        if (linhaSelecionada < 0) {
            return;
        }

        String sql = "SELECT * FROM capitulo WHERE id = ?";

        try (PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, (int) tabelaCapitulo.getValueAt(linhaSelecionada, 0));

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                campoId.setText(String.valueOf(rs.getInt("id")));
                campoNumero.setText(String.valueOf(rs.getInt("numero")));
                campoTitulo.setText(rs.getString("titulo"));
                campoPaginaInicial.setText(String.valueOf(rs.getInt("pagina_inicial")));
                campoPaginaFinal.setText(String.valueOf(rs.getInt("pagina_final")));
                campoResumo.setText(rs.getString("resumo"));
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Falha na conexão com o banco de dados");
        }   
    }

    private void limparCampos() {
        campoId.setText("");
        campoNumero.setText("");
        campoTitulo.setText("");
        campoPaginaInicial.setText("");
        campoPaginaFinal.setText("");
        campoResumo.setText("");
    }


    private boolean validacoes(){
        if( campoNumero.getText().trim().isEmpty() || campoTitulo.getText().trim().isEmpty() || campoPaginaInicial.getText().trim().isEmpty() || campoPaginaFinal.getText().trim().isEmpty() || campoResumo.getText().trim().isEmpty() ){
            JOptionPane.showMessageDialog(this, "Preencha os campos vazios!");
            return false;
        }
        try {

            int a = Integer.parseInt(campoNumero.getText().trim());
            int b = Integer.parseInt(campoPaginaInicial.getText().trim());
            int c = Integer.parseInt(campoPaginaFinal.getText().trim());

            // pegando todos os cenários de falhas

            boolean numeroCapituloInvalido = a <= 0; // P
            boolean paginasNegativasOuZero = b <= 0 || c <= 0; // Q
            boolean faixaInvertida = b > c; // R

            // P v Q v R; Sem cenário para De Morgan - eu acho, não fiz teste de mesa.

            if (numeroCapituloInvalido || paginasNegativasOuZero || faixaInvertida) {
                JOptionPane.showMessageDialog(this, "Verifique os números: valores devem ser maiores que zero e a página inicial não pode ser maior que a final.");
                return false;
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Insira os números corretamente!");
            return false;
        }

        return true;
    }

    private void salvar(){

        String sql = "INSERT INTO capitulo(numero, titulo, pagina_inicial, pagina_final, resumo, fk_livro) VALUES(?, ?, ?, ?, ? ,?)";
     
        int index = 1;
        
        String titulo = campoTitulo.getText();
        String resumo = campoResumo.getText();

        if( !validacoes() ){
            return;
        }

        try( PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement( sql ) ){

            stmt.setInt( index++, Integer.parseInt( campoNumero.getText() ) );
            stmt.setString( index++, titulo );
            stmt.setInt( index++, Integer.parseInt( campoPaginaInicial.getText() ) );
            stmt.setInt( index++, Integer.parseInt( campoPaginaFinal.getText() ) );
            stmt.setString( index++, resumo );
            stmt.setInt( index++, idLivro );

            if( stmt.executeUpdate() > 0 ){
                JOptionPane.showMessageDialog(this, "Capitulo cadastrado com sucesso!");
            }

        } catch( SQLException ex ){
            JOptionPane.showMessageDialog(this, "Algo deu errado ao tentar salvar as informações do capitulo");
            
        }

        limparCampos();
        carregarTabela("");
    }

private void alterar() {
        int index = 1;

        if (campoId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione um capítulo na tabela para alterar!");
            return;
        }

        if (!validacoes()) {
            return;
        }

        // Nome da tabela no singular (capitulo) e sem precisar mexer no fk_livro
        String sql = "UPDATE capitulo SET numero = ?, titulo = ?, pagina_inicial = ?, pagina_final = ?, resumo = ? WHERE id = ?";

        try (PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement(sql)) {
        
            stmt.setInt(index++, Integer.parseInt(campoNumero.getText().trim()));
            stmt.setString(index++, campoTitulo.getText());
            stmt.setInt(index++, Integer.parseInt(campoPaginaInicial.getText().trim()));
            stmt.setInt(index++, Integer.parseInt(campoPaginaFinal.getText().trim()));
            stmt.setString(index++, campoResumo.getText());
            stmt.setInt(index++, Integer.parseInt(campoId.getText().trim()));

            if (stmt.executeUpdate() > 0) {
                JOptionPane.showMessageDialog(this, "Informações do capítulo alteradas com sucesso!");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Algo deu errado enquanto alterávamos as informações de um capítulo");
        }

        limparCampos();
        carregarTabela("");
    }

    private void excluir() {
        // 1. Verifica se há um capítulo selecionado
        if (campoId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione algum capítulo na tela!");
            return;
        }

        // 2. Bloqueia antes de perguntar se for o último capítulo restante (regra 1..* do diagrama)
        if (tabelaCapitulo.getRowCount() <= 1) {
            JOptionPane.showMessageDialog(this, "Não é possível excluir: um livro deve ter pelo menos 1 capítulo! (Para remover tudo, exclua o livro).");
            return;
        }

        // 3. Pede confirmação ao usuário
        int resposta = JOptionPane.showConfirmDialog(
            this,
            "Você realmente deseja excluir o capítulo do livro?",
            "Excluir",
            JOptionPane.YES_NO_OPTION
        );

        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }

        // 4. Só agora abre o PreparedStatement e executa o DELETE
        String del = "DELETE FROM capitulo WHERE id = ?";
        try (PreparedStatement stmt = ConexaoBD.getConnection().prepareStatement(del)) {
            stmt.setInt(1, Integer.parseInt(campoId.getText().trim()));

            if (stmt.executeUpdate() > 0) {
                JOptionPane.showMessageDialog(this, "Capítulo excluído com sucesso!");
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Algo deu errado");
        }

        limparCampos();
        carregarTabela("");
    }

    private void pesquisar() {
        if (campoTitulo.getText() != null) {
            carregarTabela(campoTitulo.getText());
        }
    }
}
