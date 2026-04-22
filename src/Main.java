import javax.swing.*;
import java.awt.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Choose to Start X/ O");
        String response = scanner.nextLine();
        scanner.close();

        String player;

        if (response.equals("X")) {
            player = "X";
            start(player);
        } else if (response.equals("O")) {
            player = "O";
            start(player);
        } else {
            System.out.println("Enter a valid choice from the above");
        }
    }

    public static void start(String player) {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 300);

        JPanel panel = new JPanel();
        JLabel label = new JLabel();
        label.setText("Turn of " + player);
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setFont(new Font("Fira Code", Font.BOLD, 20));

        panel.setLayout(new GridLayout(3, 3, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JButton[][] grid = new JButton[3][3];
        String[] currentPlayer = {player};

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {

                grid[row][col] = new JButton("");
                grid[row][col].setFont(new Font("Arial", Font.BOLD, 30));
                grid[row][col].setFocusPainted(false);
                grid[row][col].setBackground(Color.BLUE);

                int r = row;
                int c = col;

                grid[row][col].addActionListener(e -> {
                    if (grid[r][c].getText().equals("")) {
                        grid[r][c].setText(currentPlayer[0]);

                        String winner = checkWinner(grid);

                        if (winner != null) {
                            label.setText("Winner: " + winner);
                        } else {
                            if (currentPlayer[0].equals("X")) {
                                currentPlayer[0] = "O";
                            } else {
                                currentPlayer[0] = "X";
                            }
                            label.setText("Turn of " + currentPlayer[0]);
                        }
                    }
                });

                panel.add(grid[row][col]);
            }
        }

        frame.add(label, BorderLayout.NORTH);
        frame.add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    public static String checkWinner(JButton[][] grid) {

        // rows
        for (int i = 0; i < 3; i++) {
            if (!grid[i][0].getText().equals("") &&
                    grid[i][0].getText().equals(grid[i][1].getText()) &&
                    grid[i][1].getText().equals(grid[i][2].getText())) {
                return grid[i][0].getText();
            }
        }

        // columns
        for (int i = 0; i < 3; i++) {
            if (!grid[0][i].getText().equals("") &&
                    grid[0][i].getText().equals(grid[1][i].getText()) &&
                    grid[1][i].getText().equals(grid[2][i].getText())) {
                return grid[0][i].getText();
            }
        }

        // diagonals
        if (!grid[0][0].getText().equals("") &&
                grid[0][0].getText().equals(grid[1][1].getText()) &&
                grid[1][1].getText().equals(grid[2][2].getText())) {
            return grid[0][0].getText();
        }

        if (!grid[0][2].getText().equals("") &&
                grid[0][2].getText().equals(grid[1][1].getText()) &&
                grid[1][1].getText().equals(grid[2][0].getText())) {
            return grid[0][2].getText();
        }

        return null;
    }
}