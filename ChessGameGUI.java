import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ChessGameGUI extends JFrame {

    JButton[][] boardButtons = new JButton[8][8];
    String[][] board = {
            {"r","n","b","q","k","b","n","r"},
            {"p","p","p","p","p","p","p","p"},
            {"","","","","","","",""},
            {"","","","","","","",""},
            {"","","","","","","",""},
            {"","","","","","","",""},
            {"P","P","P","P","P","P","P","P"},
            {"R","N","B","Q","K","B","N","R"}
    };

    boolean whiteTurn = true;
    int selectedRow = -1, selectedCol = -1;

    public ChessGameGUI() {
        setTitle("Chess Game - Java GUI");
        setSize(600, 600);
        setLayout(new GridLayout(8, 8));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        initializeBoard();
        setVisible(true);
    }

    void initializeBoard() {
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                JButton btn = new JButton(board[r][c]);
                btn.setFont(new Font("Arial", Font.BOLD, 24));
                btn.setFocusPainted(false);

                if ((r + c) % 2 == 0)
                    btn.setBackground(new Color(240, 217, 181));
                else
                    btn.setBackground(new Color(181, 136, 99));

                final int row = r, col = c;
                btn.addActionListener(e -> handleClick(row, col));

                boardButtons[r][c] = btn;
                add(btn);
            }
        }
    }

    void handleClick(int r, int c) {
        if (selectedRow == -1) {
            if (board[r][c].equals("")) return;

            if (whiteTurn && Character.isLowerCase(board[r][c].charAt(0))) return;
            if (!whiteTurn && Character.isUpperCase(board[r][c].charAt(0))) return;

            selectedRow = r;
            selectedCol = c;
            boardButtons[r][c].setBorder(BorderFactory.createLineBorder(Color.RED, 3));
        } else {
            movePiece(selectedRow, selectedCol, r, c);
            resetSelection();
        }
    }

    void movePiece(int sr, int sc, int dr, int dc) {
        if (sr == dr && sc == dc) return;

        board[dr][dc] = board[sr][sc];
        board[sr][sc] = "";

        boardButtons[dr][dc].setText(board[dr][dc]);
        boardButtons[sr][sc].setText("");

        whiteTurn = !whiteTurn;
        setTitle("Chess Game - " + (whiteTurn ? "White Turn" : "Black Turn"));
    }

    void resetSelection() {
        for (int r = 0; r < 8; r++)
            for (int c = 0; c < 8; c++)
                boardButtons[r][c].setBorder(null);

        selectedRow = -1;
        selectedCol = -1;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ChessGameGUI::new);
    }
}
