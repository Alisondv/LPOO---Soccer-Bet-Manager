package interfaces;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class MainFrame extends JFrame {
    // Regras de Negócio: Listas para controlar os limites
    private List<String> clubs = new ArrayList<>();
    private int participantCount = 0;

    public MainFrame() {
        // Configuração da Janela
        setTitle("Soccer Bet Manager - LPOO Project");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 1, 10, 10));

        // Componentes Visuais
        JLabel title = new JLabel("Football Championship Manager", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));

        JButton btnAddClub = new JButton("Register Club (Max 8)");
        JButton btnAddUser = new JButton("Register Participant (Max 5)");
        JButton btnMatch = new JButton("Match Management");
        JButton btnRanking = new JButton("View Ranking");

        // Lógica de Cadastro de Clubes (Limite de 8)
        btnAddClub.addActionListener(e -> {
            if (clubs.size() < 8) {
                String name = JOptionPane.showInputDialog(this, "Enter Club Name:");
                if (name != null && !name.trim().isEmpty()) {
                    clubs.add(name);
                    JOptionPane.showMessageDialog(this, "Club registered! Total: " + clubs.size() + "/8");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Error: Maximum of 8 clubs reached!", "Limit Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Lógica de Participantes (Limite de 5)
        btnAddUser.addActionListener(e -> {
            if (participantCount < 5) {
                String name = JOptionPane.showInputDialog(this, "Enter Participant Name:");
                if (name != null && !name.trim().isEmpty()) {
                    participantCount++;
                    JOptionPane.showMessageDialog(this, "Participant added! Total: " + participantCount + "/5");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Error: Maximum of 5 participants reached!", "Limit Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Adicionando componentes ao Frame
        add(title);
        add(btnAddClub);
        add(btnAddUser);
        add(btnMatch);
        add(btnRanking);

        // Centraliza a janela na tela
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        // Inicializa a interface de forma segura
        SwingUtilities.invokeLater(() -> {
            new MainFrame().setVisible(true);
        });
    }
}