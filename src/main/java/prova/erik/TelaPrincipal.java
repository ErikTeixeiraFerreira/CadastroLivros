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

    public static void main(String[] args) {
        new TelaPrincipal().setVisible(true);
    }
}

/*
 * DICA PARA OS ALUNOS: tela de veículo com combobox de marca e categoria
 *
 * Ideia central: o combobox guarda OBJETOS (Marca, Categoria), não textos.
 * O que aparece na tela é o que o toString() do objeto devolve.
 *
 * 1. Modelo
 *    - criar a classe Categoria (igual à Marca) e a classe Veiculo
 *    - no Veiculo, marca e categoria são atributos do tipo do objeto
 *
 * 2. TelaPrincipal
 *    - criar as listas de categoria e de veículo
 *    - criar os contadores de id 
 *    - criar os botões que abrem as novas telas
 *
 * 3. TelaVeiculo (use a TelaMarca ou TelaCategoria como base)
 *    - criar os componentes correspondentes a cada campo
 *    - especialmente para marca e categoria, declarar um combobox para marca
 *      e outro para categoria
 *    - construtor: percorrer a lista de marcas e adicionar cada objeto no
 *      combo (mesma coisa para categorias)
 *    - limpar campos: limpar os textos e deixar os combos sem nada escolhido
 *    - validar: se o combo não tem nada escolhido, avisar e sair
 *    - salvar: criar o veículo, setar os atributos (marca e categoria recebem
 *      o item escolhido no combo), adicionar na lista, incrementar o id,
 *      limpar os campos, recarregar a grid
 *    - alterar: achar o veículo na lista pelo id, setar os atributos,
 *      limpar os campos, recarregar a grid
 *    - carregar a grid: nas colunas Marca e Categoria mostrar o NOME (texto),
 *      que está dentro do objeto
 *    - selecionar (clique na grid): pegar o id da linha, achar o veículo na
 *      lista, preencher os campos e mandar o combo selecionar o objeto que
 *      está dentro do veículo (não o texto da grid)
 *    - data da compra: o campo da tela é texto, mas o atributo do Veiculo é
 *      LocalDate. Ao salvar, converter o texto em LocalDate; ao mostrar na
 *      grid ou no campo, converter o LocalDate em texto. Se o texto não for
 *      uma data válida, avisar e sair (a conversão lança uma exceção)
 *
 * Métodos úteis do JComboBox:
 *   addItem ............ adiciona um item (objeto) no combo
 *   getSelectedItem .... devolve o item escolhido como Object (precisa de cast)
 *   setSelectedItem .... manda o combo selecionar um objeto
 *   getSelectedIndex ... índice do item escolhido (-1 = nada escolhido)
 *   setSelectedIndex ... escolhe pelo índice (-1 limpa a escolha)
 *
 * Métodos úteis da grid (DefaultTableModel, o modelo que guarda os dados):
 *   addColumn .......... cria uma coluna com o título informado
 *   setRowCount(0) ..... apaga todas as linhas (use antes de recarregar)
 *   addRow ............. adiciona uma linha; recebe um array de Object com
 *                        um valor para cada coluna, na ordem das colunas
 *   getValueAt ......... devolve o valor de uma célula (linha, coluna)
 *   getRowCount ........ quantidade de linhas
 *
 * Métodos úteis da grid (JTable, o componente que aparece na tela):
 *   getSelectedRow ..... índice da linha clicada (-1 = nenhuma)
 *   clearSelection ..... tira a seleção da linha
 *   setDefaultEditor ... com null, impede editar direto na grid
 *   getSelectionModel().addListSelectionListener ... avisa quando o usuário
 *                        clica em uma linha (é aqui que se chama o selecionar)
 *
 * Métodos úteis para datas (LocalDate e DateTimeFormatter, do java.time):
 *   DateTimeFormatter.ofPattern ... cria o formato da data, ex. "dd/MM/yyyy"
 *                        (guarde em um atributo para usar na tela inteira)
 *   LocalDate.parse ..... converte texto em LocalDate usando o formato
 *                        (texto inválido lança DateTimeParseException)
 *   format .............. converte o LocalDate em texto usando o formato
 *   LocalDate.now ....... data de hoje
 *   try / catch ......... envolve o parse para avisar o usuário em vez de
 *                        deixar o programa quebrar
 */
