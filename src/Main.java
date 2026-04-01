import interfaces.MainFrame; // Importa a janela que você criou
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // O SwingUtilities garante que a interface abra sem travar o programa
        SwingUtilities.invokeLater(() -> {
            try {
                // Cria uma instância da sua janela
                MainFrame frame = new MainFrame();

                // Torna a janela visível para o usuário
                frame.setVisible(true);

            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("Erro ao iniciar a interface visual.");
            }
        });
    }
}