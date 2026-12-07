import javax.swing.SwingUtilities;
import view.TelaCadastroAluno;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TelaCadastroAluno tela = new TelaCadastroAluno();
            tela.setVisible(true);
        });
    }
}