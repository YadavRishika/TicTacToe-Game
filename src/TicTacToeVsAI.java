import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class TicTacToeVsAI extends JFrame implements ActionListener {
    private JButton[][] buttons = new JButton[3][3];
    private boolean playerTurn = true; // true = Player (X), false = Computer (O)
    private JLabel statusLabel;
    private boolean vsComputer = true;
    private Random rand = new Random();

    public TicTacToeVsAI() {
        setTitle("Tic Tac Toe - Player vs AI");
        setSize(400, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Tic Tac Toe (AI Mode)", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title, BorderLayout.NORTH);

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

        JPanel bottomPanel = new JPanel(new BorderLayout());
        statusLabel = new JLabel("Your Turn (X)", JLabel.CENTER);
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 18));

        JButton restartButton = new JButton("Restart");
        restartButton.addActionListener(e -> resetBoard());

        bottomPanel.add(statusLabel, BorderLayout.CENTER);
        bottomPanel.add(restartButton, BorderLayout.EAST);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!playerTurn) return; // Wait for AI

        JButton btn = (JButton) e.getSource();
        if (!btn.getText().equals("")) return;

        btn.setText("X");
        btn.setForeground(Color.BLUE);
        playerTurn = false;

        if (checkGameOver()) return;

        // Computer turn
        SwingUtilities.invokeLater(() -> {
            computerMove();
            checkGameOver();
            playerTurn = true;
        });
    }

    private void computerMove() {
        // Try to win or block
        if (tryToWinOrBlock("O")) return; // try to win
        if (tryToWinOrBlock("X")) return; // try to block player

        // Else pick a random empty spot
        int i, j;
        do {
            i = rand.nextInt(3);
            j = rand.nextInt(3);
        } while (!buttons[i][j].getText().equals(""));

        buttons[i][j].setText("O");
        buttons[i][j].setForeground(Color.RED);
        statusLabel.setText("Your Turn (X)");
    }

    private boolean tryToWinOrBlock(String mark) {
        for (int i = 0; i < 3; i++) {
            // Check rows
            if (canPlace(i, 0, i, 1, i, 2, mark)) return true;
            // Check columns
            if (canPlace(0, i, 1, i, 2, i, mark)) return true;
        }
        // Check diagonals
        if (canPlace(0, 0, 1, 1, 2, 2, mark)) return true;
        if (canPlace(0, 2, 1, 1, 2, 0, mark)) return true;

        return false;
    }

    private boolean canPlace(int r1, int c1, int r2, int c2, int r3, int c3, String mark) {
        String a = buttons[r1][c1].getText();
        String b = buttons[r2][c2].getText();
        String c = buttons[r3][c3].getText();

        if (a.equals("") && b.equals(mark) && c.equals(mark)) { place(r1, c1); return true; }
        if (b.equals("") && a.equals(mark) && c.equals(mark)) { place(r2, c2); return true; }
        if (c.equals("") && a.equals(mark) && b.equals(mark)) { place(r3, c3); return true; }
        return false;
    }

    private void place(int i, int j) {
        buttons[i][j].setText("O");
        buttons[i][j].setForeground(Color.RED);
        statusLabel.setText("Your Turn (X)");
    }

    private boolean checkGameOver() {
        String winner = getWinner();
        if (!winner.equals("")) {
            statusLabel.setText((winner.equals("Draw") ? "It's a Draw!" :
                    (winner.equals("X") ? "You Win!" : "Computer Wins!")));
            disableButtons();
            return true;
        }
        return false;
    }

    private String getWinner() {
        String[][] b = new String[3][3];
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                b[i][j] = buttons[i][j].getText();

        for (int i = 0; i < 3; i++) {
            if (!b[i][0].equals("") && b[i][0].equals(b[i][1]) && b[i][1].equals(b[i][2])) return b[i][0];
            if (!b[0][i].equals("") && b[0][i].equals(b[1][i]) && b[1][i].equals(b[2][i])) return b[0][i];
        }
        if (!b[0][0].equals("") && b[0][0].equals(b[1][1]) && b[1][1].equals(b[2][2])) return b[0][0];
        if (!b[0][2].equals("") && b[0][2].equals(b[1][1]) && b[1][1].equals(b[2][0])) return b[0][2];

        boolean full = true;
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (b[i][j].equals("")) full = false;

        return full ? "Draw" : "";
    }

    private void disableButtons() {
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
        playerTurn = true;
        statusLabel.setText("Your Turn (X)");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TicTacToeVsAI().setVisible(true));
    }
}
    