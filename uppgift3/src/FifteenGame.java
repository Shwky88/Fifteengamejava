import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

public class FifteenGame extends JFrame implements ActionListener {

    JButton[][] buttons = new JButton[4][4];
    int[][] board = new int[4][4];
    JButton newGameButton;

    public FifteenGame() {
        setTitle("15-spelet");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 400);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4));

        Font f = new Font("Arial", Font.BOLD, 26);

        // Skapa knappar
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                JButton b = new JButton();
                b.setFont(f);
                b.addActionListener(this);
                buttons[r][c] = b;
                panel.add(b);
            }
        }

        newGameButton = new JButton("Nytt spel");
        newGameButton.addActionListener(e -> newGame());

        add(panel, BorderLayout.CENTER);
        add(newGameButton, BorderLayout.SOUTH);

        newGame();
        setVisible(true);
    }

    // Blandar brickorna
    public void newGame() {
        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < 16; i++) numbers.add(i);
        Collections.shuffle(numbers);

        int index = 0;
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                board[r][c] = numbers.get(index);
                index++;
            }
        }
        updateButtons();
    }

    // Uppdaterar knapptexterna
    public void updateButtons() {
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                int val = board[r][c];
                if (val == 0) {
                    buttons[r][c].setText("");
                    buttons[r][c].setBackground(Color.LIGHT_GRAY);
                } else {
                    buttons[r][c].setText(String.valueOf(val));
                    buttons[r][c].setBackground(null);
                }
            }
        }
    }

    // När man klickar på en knapp
    public void actionPerformed(ActionEvent e) {
        JButton b = (JButton) e.getSource();
        int r = 0, c = 0;

        // hitta klickad knapp
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (buttons[i][j] == b) {
                    r = i;
                    c = j;
                }
            }
        }

        // hitta tom ruta
        int emptyR = 0, emptyC = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (board[i][j] == 0) {
                    emptyR = i;
                    emptyC = j;
                }
            }
        }

        // kolla om klickade rutan är intill den tomma
        if ((Math.abs(r - emptyR) == 1 && c == emptyC) ||
                (Math.abs(c - emptyC) == 1 && r == emptyR)) {

            board[emptyR][emptyC] = board[r][c];
            board[r][c] = 0;
            updateButtons();

            if (isWin()) {
                JOptionPane.showMessageDialog(this, "Grattis, du vann!");
            }
        }
    }

    // kolla om spelet är klart
    public boolean isWin() {
        int count = 1;
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (r == 3 && c == 3) {
                    return board[r][c] == 0;
                }
                if (board[r][c] != count) return false;
                count++;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        new FifteenGame();
    }
}