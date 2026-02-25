import javax.swing.*;
import java.awt.*;

public class game extends JFrame {

    int boardHeight = 600;
    int boardWidth = 600;
    CardLayout cardLayout;
    JPanel container;

    public game() {

        setTitle("Mini Arcade");
        setSize(boardWidth, boardHeight);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        cardLayout = new CardLayout();
        container = new JPanel(cardLayout);

        //  Menu Panel 
        JPanel menuPanel = new JPanel();
        menuPanel.setBackground(new Color(20, 20, 50)); 
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));

        // Title
        JLabel titleLabel = new JLabel("Mini Arcade");
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 48));
        titleLabel.setForeground(new Color(0, 255, 255)); 

        // top spacing
        menuPanel.add(Box.createVerticalStrut(50)); 
        menuPanel.add(titleLabel);
        // spacing between title and buttons
        menuPanel.add(Box.createVerticalStrut(80)); 

        // Buttons
        JButton snakebtn = createMenuButton("Snake Game");
        JButton blockbtn = createMenuButton("Block Burst");
        JButton cardbtn = createMenuButton("Match Card");

        menuPanel.add(snakebtn);
        menuPanel.add(Box.createVerticalStrut(20));
        menuPanel.add(blockbtn);
        menuPanel.add(Box.createVerticalStrut(20));
        menuPanel.add(cardbtn);

        container.add(menuPanel, "Menu");

        // Add game panels 
        SnakeGame snakeGame = new SnakeGame(boardHeight, boardWidth, cardLayout, container);
        BlockBurst blockBurst = new BlockBurst(boardHeight, boardWidth, cardLayout, container);
        matchcards cards = new matchcards(boardHeight, boardWidth, cardLayout, container);

        container.add(snakeGame, "Snake Game");
        container.add(blockBurst, "Block Burst");
        container.add(cards, "Match card");

        add(container);

        //  Button actions 
        snakebtn.addActionListener(e -> {
            snakeGame.restartGame();
            cardLayout.show(container, "Snake Game");
            snakeGame.requestFocusInWindow();
            pack();
        });
        blockbtn.addActionListener(e -> { 
            cardLayout.show(container, "Block Burst"); 
            blockBurst.restartGame(); 
            pack(); 
        });

        cardbtn.addActionListener(e -> { 
            cards.startGame(); 
            cardLayout.show(container, "Match card"); 
            pack(); 
        });

        setVisible(true);
    }

    //create styled buttons
    private JButton createMenuButton(String text) {
        JButton btn = new JButton(text);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setFont(new Font("SansSerif", Font.BOLD, 24));
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(255, 0, 255)); // Steel blue
        btn.setFocusPainted(false);
        btn.setMaximumSize(new Dimension(250, 60)); // uniform button size
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public static void main(String[] args) {
        new game();
    }
}