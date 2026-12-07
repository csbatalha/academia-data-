package view;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import dao.AlunoDAO;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.sql.SQLException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import model.Aluno;

public class TelaCadastroAluno extends JFrame {
    private JTextField txtNome;
    private JTextField txtIdade;
    private JTextField txtPeso;
    private JTextField txtAltura;
    private JTextField txtObjetivo;

    private JButton btnIncluir;
    private JButton btnLimpar;
    private JButton btnApresentaDados;
    private JButton btnSair;

    private final AlunoDAO alunoDAO;
    private final Gson gson;

    public TelaCadastroAluno() {
        this.alunoDAO = new AlunoDAO();
        this.gson = new GsonBuilder().setPrettyPrinting().create();
        inicializarComponentes();
        configurarEventos();
    }

    private void inicializarComponentes() {
        setTitle("Cadastro de Aluno - Academia");
        setSize(480, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel painelCampos = new JPanel(new GridLayout(5, 2, 10, 10));
        painelCampos.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        txtNome = new JTextField();
        txtIdade = new JTextField();
        txtPeso = new JTextField();
        txtAltura = new JTextField();
        txtObjetivo = new JTextField();

        painelCampos.add(new JLabel("Nome:"));
        painelCampos.add(txtNome);

        painelCampos.add(new JLabel("Idade:"));
        painelCampos.add(txtIdade);

        painelCampos.add(new JLabel("Peso (kg):"));
        painelCampos.add(txtPeso);

        painelCampos.add(new JLabel("Altura (m):"));
        painelCampos.add(txtAltura);

        painelCampos.add(new JLabel("Objetivo:"));
        painelCampos.add(txtObjetivo);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        painelBotoes.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        btnIncluir = new JButton("Incluir");
        btnLimpar = new JButton("Limpar");
        btnApresentaDados = new JButton("Apresenta Dados");
        btnSair = new JButton("Sair");

        painelBotoes.add(btnIncluir);
        painelBotoes.add(btnLimpar);
        painelBotoes.add(btnApresentaDados);
        painelBotoes.add(btnSair);

        add(painelCampos, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);
    }

    private void configurarEventos() {
        btnIncluir.addActionListener(e -> incluirAluno());
        btnLimpar.addActionListener(e -> limparCampos());
        btnApresentaDados.addActionListener(e -> apresentarDadosJson());
        btnSair.addActionListener(e -> sair());
    }

    private Aluno capturarDadosDaTela() {
        String nome = txtNome.getText().trim();
        int idade = Integer.parseInt(txtIdade.getText().trim());
        float peso = Float.parseFloat(txtPeso.getText().trim().replace(",", "."));
        float altura = Float.parseFloat(txtAltura.getText().trim().replace(",", "."));
        String objetivo = txtObjetivo.getText().trim();

        return new Aluno(nome, idade, peso, altura, objetivo);
    }

    private void incluirAluno() {
        try {
            Aluno aluno = capturarDadosDaTela();
            alunoDAO.inserir(aluno);
            JOptionPane.showMessageDialog(
                    this,
                    "Aluno incluído no banco de dados com sucesso!",
                    "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Verifique os valores numéricos de Idade, Peso e Altura.",
                    "Erro de Conversão",
                    JOptionPane.ERROR_MESSAGE
            );
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao salvar no banco de dados: " + ex.getMessage(),
                    "Erro de Banco de Dados",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void limparCampos() {
        txtNome.setText("");
        txtIdade.setText("");
        txtPeso.setText("");
        txtAltura.setText("");
        txtObjetivo.setText("");
        txtNome.requestFocus();
    }

    private void apresentarDadosJson() {
        try {
            Aluno aluno = capturarDadosDaTela();
            String json = gson.toJson(aluno);
            JOptionPane.showMessageDialog(
                    this,
                    json,
                    "Dados do Aluno (JSON)",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Preencha corretamente Idade, Peso e Altura para gerar o JSON.",
                    "Erro de Conversão",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void sair() {
        dispose();
        System.exit(0);
    }
}