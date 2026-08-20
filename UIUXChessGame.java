import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UIUXChessGame extends JFrame {
    private final JButton[][] boardButtons = new JButton[8][8];
    private final String[][] boardState = new String[8][8];
    private boolean isWhiteTurn = true;
    private int selectedRow = -1;
    private int selectedCol = -1;
    private final JLabel statusLabel;

    // Color Palette designed for modern UI accessibility
    private final Color COLOR_LIGHT_SQUARE = new Color(240, 234, 214);
    private final Color COLOR_DARK_SQUARE = new Color(112, 128, 144);
    private final Color COLOR_HIGHLIGHT = new Color(173, 216, 230);
    private final Color COLOR_TEXT_DARK = new Color(40, 40, 40);

    public UIUXChessGame() {
        setTitle("Chess Game - UI/UX Optimized");
        setSize(650, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Header / Status Panel
        JPanel statusPanel = new JPanel();
        statusPanel.setBackground(new Color(245, 245, 245));
        statusPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        statusLabel = new JLabel("Current Turn: White");
        statusLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        statusLabel.setForeground(COLOR_TEXT_DARK);
        statusPanel.add(statusLabel);
        add(statusPanel, BorderLayout.NORTH);

        // Chessboard Grid Panel
        JPanel boardPanel = new JPanel(new GridLayout(8, 8));
        initializeBoardState();

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                JButton button = new JButton();
                button.setFont(new Font("SansSerif", Font.PLAIN, 36));
                button.setFocusPainted(false);
                button.setBorderPainted(false);
                
                final int r = row;
                final int c = col;
                button.addActionListener(e -> handleSquareClick(r, c));

                boardButtons[row][col] = button;
                boardPanel.add(button);
            }
        }

        add(boardPanel, BorderLayout.CENTER);
        renderBoard();
    }

    private void initializeBoardState() {
        String[] mainRowWhite = {"♖", "♘", "♗", "♕", "♔", "♗", "♘", "♖"};
        String[] mainRowBlack = {"♜", "♞", "♝", "♛", "♚", "♝", "♞", "♜"};

        for (int c = 0; c < 8; c++) {
            boardState[0][c] = mainRowBlack[c];
            boardState[1][c] = "♟";
            boardState[6][c] = "♙";
            boardState[7][c] = mainRowWhite[c];
        }
    }

    private void renderBoard() {
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                JButton btn = boardButtons[r][c];
                btn.setText(boardState[r][c] == null ? "" : boardState[r][c]);

                if (r == selectedRow && c == selectedCol) {
                    btn.setBackground(COLOR_HIGHLIGHT);
                } else if ((r + c) % 2 == 0) {
                    btn.setBackground(COLOR_LIGHT_SQUARE);
                } else {
                    btn.setBackground(COLOR_DARK_SQUARE);
                }
            }
        }
    }

    private void handleSquareClick(int row, int col) {
        if (selectedRow == -1 && selectedCol == -1) {
            // Select piece
            if (boardState[row][col] != null) {
                selectedRow = row;
                selectedCol = col;
            }
        } else {
            // Move piece
            if (selectedRow != row || selectedCol != col) {
                boardState[row][col] = boardState[selectedRow][selectedCol];
                boardState[selectedRow][selectedCol] = null;
                isWhiteTurn = !isWhiteTurn;
                statusLabel.setText("Current Turn: " + (isWhiteTurn ? "White" : "Black"));
            }
            selectedRow = -1;
            selectedCol = -1;
        }
        renderBoard();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UIUXChessGame game = new UIUXChessGame();
            game.setLocationRelativeTo(null);
            game.setVisible(true);
        });
    }
}