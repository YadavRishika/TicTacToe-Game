import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToeVsPlayer extends JFrame implements ActionListener {
    private JButton[][] buttons = new JButton[3][3];
    private boolean playerX = true; // true = X's turn, false = O's turn
    private JLabel statusLabel;

    public TicTacToeVsPlayer() {
        setTitle("Tic Tac Toe");
        setSize(400, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Title label
        JLabel title = new JLabel("Tic Tac Toe Game", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title, BorderLayout.NORTH);

        // Game panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 3));
        Font btnFont = new Font("Arial", Font.BOLD, 36);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j] = new JButton("");
                buttons[i][j].setFont(btnFont);
                buttons[i][j].addActionListener(this);
                panel.add(buttons[i][j]);
            }
        }
        add(panel, BorderLayout.CENTER);

        // Status + restart panel
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BorderLayout());
        statusLabel = new JLabel("Player X's Turn", JLabel.CENTER);
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 18));

        JButton resetButton = new JButton("Restart");
        resetButton.addActionListener(e -> resetBoard());

        bottomPanel.add(statusLabel, BorderLayout.CENTER);
        bottomPanel.add(resetButton, BorderLayout.EAST);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton btn = (JButton) e.getSource();

        if (!btn.getText().equals("")) {
            return; // Cell already filled
        }

        btn.setText(playerX ? "X" : "O");
        btn.setForeground(playerX ? Color.BLUE : Color.RED);

        if (checkWin()) {
            statusLabel.setText("Player " + (playerX ? "X" : "O") + " Wins!");
            disableAllButtons();
        } else if (isBoardFull()) {
            statusLabel.setText("It's a Draw!");
        } else {
            playerX = !playerX;
            statusLabel.setText("Player " + (playerX ? "X" : "O") + "'s Turn");
        }
    }

    private boolean checkWin() {
        String[][] b = new String[3][3];
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                b[i][j] = buttons[i][j].getText();

        // Check rows and columns
        for (int i = 0; i < 3; i++) {
            if (!b[i][0].equals("") && b[i][0].equals(b[i][1]) && b[i][1].equals(b[i][2])) return true;
            if (!b[0][i].equals("") && b[0][i].equals(b[1][i]) && b[1][i].equals(b[2][i])) return true;
        }

        // Check diagonals
        if (!b[0][0].equals("") && b[0][0].equals(b[1][1]) && b[1][1].equals(b[2][2])) return true;
        if (!b[0][2].equals("") && b[0][2].equals(b[1][1]) && b[1][1].equals(b[2][0])) return true;

        return false;
    }

    private boolean isBoardFull() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (buttons[i][j].getText().equals("")) return false;
        return true;
    }

    private void disableAllButtons() {
        for (JButton[] row : buttons)
            for (JButton b : row)
                b.setEnabled(false);
    }

    private void resetBoard() {
        for (JButton[] row : buttons)
            for (JButton b : row) {
                b.setText("");
                b.setEnabled(true);
            }
        playerX = true;
        statusLabel.setText("Player X's Turn");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TicTacToeVsPlayer().setVisible(true));
    }
}
