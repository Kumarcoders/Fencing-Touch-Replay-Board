import javax.swing.*;
import java.awt.*;

public class FencingReplayBoard {

    static int scoreA = 0, scoreB = 0, step = 0;

    static final String[] ACTIONS = {
        "Step 1: Fencer A advances with a lunge",
        "Step 2: Fencer B parries the blade",
        "Step 3: Fencer A scores a touch on the chest"
    };

    public static void main(String[] args) {
        JFrame frame = new JFrame("Fencing Touch Replay Board");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(520, 320);
        frame.setLayout(new BorderLayout(10, 10));

        // --- Scoreboard Panel ---
        JPanel scorePanel = new JPanel(new GridLayout(1, 2, 20, 0));
        scorePanel.setBorder(BorderFactory.createTitledBorder("Scoreboard"));
        scorePanel.setBackground(new Color(30, 30, 60));

        JLabel labelA = new JLabel("Fencer A: 0", SwingConstants.CENTER);
        labelA.setFont(new Font("Monospaced", Font.BOLD, 26));
        labelA.setForeground(new Color(100, 200, 255));

        JLabel labelB = new JLabel("Fencer B: 0", SwingConstants.CENTER);
        labelB.setFont(new Font("Monospaced", Font.BOLD, 26));
        labelB.setForeground(new Color(255, 160, 80));

        scorePanel.add(labelA);
        scorePanel.add(labelB);

        // --- Action Display ---
        JLabel actionLabel = new JLabel("Press 'Next Step' to begin replay", SwingConstants.CENTER);
        actionLabel.setFont(new Font("SansSerif", Font.ITALIC, 15));
        actionLabel.setForeground(Color.DARK_GRAY);
        actionLabel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 200), 1),
            BorderFactory.createEmptyBorder(12, 16, 12, 16)
        ));
        actionLabel.setOpaque(true);
        actionLabel.setBackground(new Color(245, 245, 255));

        // --- Button Panel ---
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 8));

        JButton nextBtn = new JButton("Next Step");
        nextBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        nextBtn.setBackground(new Color(60, 120, 220));
        nextBtn.setForeground(Color.WHITE);
        nextBtn.setFocusPainted(false);

        JButton awardBtn = new JButton("Award Touch");
        awardBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        awardBtn.setBackground(new Color(220, 60, 60));
        awardBtn.setForeground(Color.WHITE);
        awardBtn.setFocusPainted(false);
        awardBtn.setEnabled(false);   // enabled only after last step

        // Status bar
        JLabel statusBar = new JLabel(" ", SwingConstants.CENTER);
        statusBar.setFont(new Font("SansSerif", Font.PLAIN, 12));
        statusBar.setForeground(new Color(80, 80, 80));

        // --- Next Step Logic ---
        nextBtn.addActionListener(e -> {
            if (step < ACTIONS.length) {
                actionLabel.setText(ACTIONS[step]);
                step++;
                statusBar.setText("Step " + step + " of " + ACTIONS.length);
                if (step == ACTIONS.length) {
                    awardBtn.setEnabled(true);
                    nextBtn.setEnabled(false);
                }
            }
        });

        // --- Award Touch Logic ---
        awardBtn.addActionListener(e -> {
            scoreA++;   // Fencer A scores per the preset sequence
            labelA.setText("Fencer A: " + scoreA);
            actionLabel.setText("Touch awarded to Fencer A!");
            statusBar.setText("Reset to replay again.");
            awardBtn.setEnabled(false);
            nextBtn.setEnabled(true);
            step = 0;
        });

        btnPanel.add(nextBtn);
        btnPanel.add(awardBtn);

        frame.add(scorePanel, BorderLayout.NORTH);
        frame.add(actionLabel, BorderLayout.CENTER);
        frame.add(btnPanel,   BorderLayout.SOUTH);
        frame.add(statusBar,  BorderLayout.PAGE_END);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
