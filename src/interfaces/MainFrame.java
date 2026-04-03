package interfaces;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import model.Bet;

public class MainFrame extends JFrame {
    private final Color COLOR_BG = new Color(30, 30, 30);
    private final Color COLOR_FG = new Color(240, 240, 240);
    private final Color COLOR_BTN = new Color(50, 50, 50);
    private final Color COLOR_BORDER = new Color(80, 80, 80);

    private List<String> clubs = new ArrayList<>();
    private List<String> participants = new ArrayList<>();
    private Map<String, Integer> matchTimers = new HashMap<>();
    private Map<String, Map<String, String>> userBets = new HashMap<>();

    private JLabel lblTimer;
    private Timer guiTimer;
    private String activeMatch = "";

    private int officialScoreA = -1;
    private int officialScoreB = -1;

    private JPanel buttonPanel;
    private JButton btnAddClub, btnAddGroup, btnAddUser, btnBet, btnEdit, btnFinish, btnReset, btnShowResult;

    public MainFrame() {
        setTitle("Soccer Bet Manager - LPOO Project");
        setSize(500, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(COLOR_BG);
        setLayout(new BorderLayout(10, 10));

        // Título e Timer Visual
        JPanel northPanel = new JPanel(new GridLayout(2, 1));
        northPanel.setBackground(COLOR_BG);

        JLabel title = new JLabel("Football Championship Manager", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(COLOR_FG);

        lblTimer = new JLabel("No active match", SwingConstants.CENTER);
        lblTimer.setFont(new Font("Monospaced", Font.BOLD, 18));
        lblTimer.setForeground(Color.YELLOW);

        northPanel.add(title);
        northPanel.add(lblTimer);
        add(northPanel, BorderLayout.NORTH);

        buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(COLOR_BG);

        initButtons();
        refreshButtonPanel(false);

        add(buttonPanel, BorderLayout.CENTER);
        setLocationRelativeTo(null);

        startClock(); // Inicia o motor do cronômetro
    }

    private void startClock() {
        guiTimer = new Timer(1000, e -> {
            if (!activeMatch.isEmpty()) {
                int timeLeft = matchTimers.get(activeMatch);
                if (timeLeft > 0) {
                    timeLeft--;
                    matchTimers.put(activeMatch, timeLeft);
                    lblTimer.setText("Match: " + activeMatch + " | Lock in: " + timeLeft + "s");

                    if (timeLeft <= 20) {
                        lblTimer.setForeground(Color.RED);
                        lblTimer.setText("LOCKED - 20s RULE APPLIED");
                    } else {
                        lblTimer.setForeground(Color.YELLOW);
                    }
                }
            }
        });
        guiTimer.start();
    }

    private void initButtons() {
        btnAddClub = createDarkButton("1. Register Clubs (Max 8)");
        btnAddGroup = createDarkButton("2. Create Match (40s Timer)");
        btnAddUser = createDarkButton("3. Register Participant (Max 5)");
        btnBet = createDarkButton("4. Place New Bet");
        btnEdit = createDarkButton("4b. Edit Existing Bet");
        btnFinish = createDarkButton("5. Finish Match (Manual)");
        btnShowResult = createDarkButton("VIEW FINAL RESULTS");
        btnReset = createDarkButton("RESET SYSTEM");

        // Validação de limite de clubes (Requisito 1) [cite: 14]
        btnAddClub.addActionListener(e -> {
            if (clubs.size() < 8) {
                String name = showDarkInput("Club Name:");
                if (name != null && !name.trim().isEmpty()) {
                    clubs.add(name.trim());
                    updateFlowState();
                }
            } else { showDarkMessage("Limit: 8 clubs", "Error", 0); }
        });

        // Simulação da Regra de Tempo (Requisito 4)
        btnAddGroup.addActionListener(e -> {
            String gName = showDarkInput("Match Name (Ex: Final):");
            if (gName != null) {
                activeMatch = gName;
                matchTimers.put(gName, 40); // Inicia com 40 segundos
                showDarkMessage("Match started! You have 20s to bet.", "Timer Active", 1);
            }
        });

        btnAddUser.addActionListener(e -> {
            if (participants.size() < 5) {
                String pName = showDarkInput("Name:");
                if (pName != null) {
                    participants.add(pName.trim());
                    userBets.put(pName.trim(), new HashMap<>());
                }
            }
        });

        btnBet.addActionListener(e -> placeBet());
        btnEdit.addActionListener(e -> placeBet());
        btnFinish.addActionListener(e -> finalizeMatch());
        btnShowResult.addActionListener(e -> showFinalReport());

        btnReset.addActionListener(e -> {
            activeMatch = "";
            clubs.clear(); participants.clear(); matchTimers.clear(); userBets.clear();
            refreshButtonPanel(false);
            updateFlowState();
        });
    }

    private void placeBet() {
        if (activeMatch.isEmpty()) return;

        // VALIDAÇÃO CRÍTICA: Se o timer chegar em 20, bloqueia (Regra dos 20 min)
        if (matchTimers.get(activeMatch) <= 20) {
            showDarkMessage("LOCKED! 20s/min rule: No more bets allowed.", "Time Out", 0);
            return;
        }

        String user = (String) JOptionPane.showInputDialog(this, "User:", "Bet", 3, null, participants.toArray(), participants.isEmpty() ? null : participants.get(0));
        if (user == null) return;

        try {
            int sA = Integer.parseInt(showDarkInput("Score A:"));
            int sB = Integer.parseInt(showDarkInput("Score B:"));
            userBets.get(user).put(activeMatch, sA + "-" + sB);
        } catch (Exception ex) { showDarkMessage("Invalid Goals!", "Error", 0); }
    }

    private void finalizeMatch() {
        officialScoreA = (int) (Math.random() * 5);
        officialScoreB = (int) (Math.random() * 5);
        refreshButtonPanel(true);
    }

    private void showFinalReport() {
        StringBuilder sb = new StringBuilder("--- RANKING ---\nOfficial: " + officialScoreA + " x " + officialScoreB + "\n\n");
        userBets.forEach((user, bets) -> {
            sb.append(user).append(":\n");
            bets.forEach((m, s) -> {
                String[] p = s.split("-");
                Bet b = new Bet(Integer.parseInt(p[0]), Integer.parseInt(p[1]));
                int pts = b.calculatePoints(officialScoreA, officialScoreB); // Cálculo automático [cite: 29]
                sb.append("  ").append(m).append(": ").append(s).append(" -> ").append(pts).append(" pts\n");
            });
        });
        showDarkMessage(sb.toString(), "Results", 1);
    }

    private void updateFlowState() {
        boolean hasClubs = clubs.size() >= 2;
        btnAddGroup.setEnabled(hasClubs);
        btnAddUser.setEnabled(hasClubs);
        btnBet.setEnabled(hasClubs);
        btnFinish.setEnabled(hasClubs);
    }

    private void refreshButtonPanel(boolean f) {
        buttonPanel.removeAll();
        if (!f) {
            buttonPanel.add(btnAddClub); buttonPanel.add(btnAddGroup); buttonPanel.add(btnAddUser);
            buttonPanel.add(btnBet); buttonPanel.add(btnEdit); buttonPanel.add(btnFinish);
            updateFlowState();
        } else {
            buttonPanel.add(btnShowResult); buttonPanel.add(btnReset);
        }
        buttonPanel.revalidate(); buttonPanel.repaint();
    }

    private JButton createDarkButton(String t) {
        JButton b = new JButton(t); b.setPreferredSize(new Dimension(380, 45));
        b.setBackground(COLOR_BTN); b.setForeground(COLOR_FG);
        b.setBorder(BorderFactory.createLineBorder(COLOR_BORDER));
        return b;
    }

    private void updateUIColors() {
        UIManager.put("OptionPane.background", COLOR_BG);
        UIManager.put("Panel.background", COLOR_BG);
        UIManager.put("OptionPane.messageForeground", COLOR_FG);
    }

    private void showDarkMessage(String m, String t, int ty) { updateUIColors(); JOptionPane.showMessageDialog(this, m, t, ty); }
    private String showDarkInput(String m) { updateUIColors(); return JOptionPane.showInputDialog(this, m); }
    private int showDarkConfirm(String m, String t) { updateUIColors(); return JOptionPane.showConfirmDialog(this, m, t, JOptionPane.YES_NO_OPTION); }

    public static void main(String[] args) { SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true)); }
}