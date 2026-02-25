import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import javax.swing.Timer;

public class BlockBurst extends JPanel implements ActionListener, MouseListener {

    private class Tile {
        int x, y;
        Tile(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    private class Shape {
        ArrayList<Tile> blocks;
        Color color;

        Shape(ArrayList<Tile> blocks, Color color) {
            this.blocks = blocks;
            this.color = color;
        }
    }

    int boardWidth;
    int boardHeight;
    int tileSize = 30;
    int rows = 15;
    int cols = 20;

    JButton backBtn;
    JButton restartButton;
    JButton quitButton;

    int[][] grid;

    Timer gameLoop;

    ArrayList<Shape> currentShapes;
    Shape selectedShape = null;

    Random random;
    int score = 0;

    boolean gameOver = false;
    int selectedShapeAnchorX = 0;
    int selectedShapeAnchorY = 0;

    CardLayout cardLayout;
    JPanel container;

    BlockBurst(int boardHeight, int boardWidth, CardLayout cardLayout, JPanel container) {

        this.cardLayout = cardLayout;
        this.container = container;

        this.boardHeight = boardHeight;
        this.boardWidth = boardWidth;

        setPreferredSize(new Dimension(boardWidth, boardHeight));
        setBackground(Color.BLACK);
        addMouseListener(this);
        setLayout(null);

        grid = new int[rows][cols];
        random = new Random();

        generateNewShapes();

        gameLoop = new Timer(50, this);
        gameLoop.start();

        //back Button
        backBtn = new JButton("Menu");
        backBtn.setFont(new Font("Sans Serif", Font.BOLD,20));
        backBtn.setBounds(200, 400, 200, 60);
        backBtn.setFocusPainted(false);
        backBtn.setVisible(false);   

        backBtn.addActionListener(e -> {
        gameLoop.stop();
        cardLayout.show(container, "Menu");
    });

        add(backBtn);

        //Quit Button
        quitButton = new JButton("Quit");
        quitButton.setFont(new Font("Sans Serif", Font.BOLD, 16));
        quitButton.setFocusPainted(false);
        quitButton.setBounds(470, 550, 120, 40);
        quitButton.addActionListener(e ->{
        cardLayout.show(container, "Menu");
    });
        add(quitButton);

        restartButton = new JButton("Restart");
        restartButton.setFont(new Font("Sans Serif", Font.BOLD,20));
        restartButton.setFocusPainted(false);
        restartButton.setBounds(200,330,200,60);
        restartButton.setVisible(false);

        restartButton.addActionListener(e -> restartGame());
        add(restartButton);
    }

    // DRAW
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) {

        // Draw grid
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {

                if (grid[r][c] == 1) {
                    g.setColor(Color.CYAN);
                    g.fillRect(c * tileSize, r * tileSize, tileSize, tileSize);
                }

                g.setColor(Color.DARK_GRAY);
                g.drawRect(c * tileSize, r * tileSize, tileSize, tileSize);
            }
        }

        // Draw shapes to choose from
        int startY = rows * tileSize + 20;
        int startX = 50;

        for (Shape shape : currentShapes) {
        g.setColor(shape.color);

        // Draw the shape blocks
        for (Tile t : shape.blocks) {
            g.fill3DRect(startX + t.x * tileSize,
                     startY + t.y * tileSize,
                     tileSize, tileSize, true);
        }

    // If this shape is selected, draw a highlight around it
    /*if (shape == selectedShape) {
        // Compute bounding box
        int maxX = 0;
        int maxY = 0;
        for (Tile t : shape.blocks) {
            if (t.x > maxX) maxX = t.x;
            if (t.y > maxY) maxY = t.y;
        }

        int shapeWidth = (maxX + 1) * tileSize;
        int shapeHeight = (maxY + 1) * tileSize;

        g.setColor(Color.YELLOW); // highlight color
        Graphics2D g2 = (Graphics2D) g;
        g2.setStroke(new BasicStroke(3));
        g2.drawRect(startX - 2, startY - 2, shapeWidth + 4, shapeHeight + 4);
    } */

        startX += 150;
}

        // Score
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.drawString("Score: " + score, 10, boardHeight - 10);

        if (gameOver) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.PLAIN, 50));
        g.drawString("Game Over" , 170, 275);
            }
        }
    

    // GENERATE RANDOM SHAPES
    public void generateNewShapes() {
        currentShapes = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
            currentShapes.add(randomShape());
        }
    }

    //restart 
    public void restartGame(){
        grid = new int[rows][cols]; 
        score = 0;
        gameOver = false;
        currentShapes.clear();
        generateNewShapes();
        gameLoop.start();
        restartButton.setVisible(false); 
        backBtn.setVisible(false); 
        quitButton.setVisible(true);
        repaint();
    }

    //generate random shapes for placement
    public Shape randomShape() {
        int type = random.nextInt(9);

        ArrayList<Tile> blocks = new ArrayList<>();

        switch (type) {
            case 0: // single
                blocks.add(new Tile(0, 0));
                break;
            case 1: // 2 horizontal
                blocks.add(new Tile(0, 0));
                blocks.add(new Tile(1, 0));
                break;
            case 2: // 3 vertical
                blocks.add(new Tile(0, 0));
                blocks.add(new Tile(0, 1));
                blocks.add(new Tile(0, 2));
                break;
            case 3: // square
                blocks.add(new Tile(0, 0));
                blocks.add(new Tile(1, 0));
                blocks.add(new Tile(0, 1));
                blocks.add(new Tile(1, 1));
                break;
            case 4: // L shape
                blocks.add(new Tile(0, 0));
                blocks.add(new Tile(0, 1));
                blocks.add(new Tile(1, 1));
                break;
            case 5: // Reverse L shape
                blocks.add(new Tile(1, 0));
                blocks.add(new Tile(1, 1));
                blocks.add(new Tile(0, 1));
                break;
            case 6: // 3 horizontal
                blocks.add(new Tile(0, 0));
                blocks.add(new Tile(1, 0));
                blocks.add(new Tile(2, 0));
                break;
            case 7: // 2 vertical
                blocks.add(new Tile(0, 0));
                blocks.add(new Tile(0, 1));
                break;
            case 8: // Reverse L shape
                blocks.add(new Tile(0, 0));
                blocks.add(new Tile(1, 0));
                blocks.add(new Tile(1, 1));
        }

        return new Shape(blocks,
                new Color(random.nextInt(255),
                        random.nextInt(255),
                        random.nextInt(255)));
    }

    // CHECK IF SHAPE CAN BE PLACED
    public boolean canPlace(Shape shape, int row, int col) {
        for (Tile t : shape.blocks) {
            int r = row + t.y;
            int c = col + t.x;

            if (r < 0 || c < 0 || r >= rows || c >= cols)
                return false;

            if (grid[r][c] == 1)
                return false;
        }
        return true;
    }

    // PLACE SHAPE
    public void placeShape(Shape shape, int row, int col) {
        for (Tile t : shape.blocks) {
            grid[row + t.y][col + t.x] = 1;
        }
        score += shape.blocks.size();
        clearLines();
    }


    public boolean hasValidMove() {
    for (Shape shape : currentShapes) {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (canPlace(shape, r, c)) {
                    return true; // At least one move is possible
                }
            }
        }
    }
    return false; // No moves possible
    }

    // CLEAR FULL ROWS/COLUMNS
    public void clearLines() {

        // Rows
        for (int r = 0; r < rows; r++) {
            boolean full = true;
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 0) {
                    full = false;
                    break;
                }
            }
            if (full) {
                for (int c = 0; c < cols; c++)
                    grid[r][c] = 0;
                score += 10;
            }
        }

        // Columns
        for (int c = 0; c < cols; c++) {
            boolean full = true;
            for (int r = 0; r < rows; r++) {
                if (grid[r][c] == 0) {
                    full = false;
                    break;
                }
            }
            if (full) {
                for (int r = 0; r < rows; r++)
                    grid[r][c] = 0;
                score += 10;
            }
        }
    }

    // GAME LOOP
    public void actionPerformed(ActionEvent e) {
        repaint();
    }

    // MOUSE INPUT
    public void mousePressed(MouseEvent e) {

    int mouseX = e.getX();
    int mouseY = e.getY();

    // Check grid click
    if (mouseY < rows * tileSize) {

    if (selectedShape != null) {

        // Adjust placement using clicked tile as anchor
        int col = mouseX / tileSize - selectedShapeAnchorX;
        int row = mouseY / tileSize - selectedShapeAnchorY;

        if (canPlace(selectedShape, row, col)) {
            placeShape(selectedShape, row, col);
            currentShapes.remove(selectedShape);
            selectedShape = null;

            if (currentShapes.isEmpty()) {
                generateNewShapes();

                // Check if there is still space for new shapes
                if (!hasValidMove()) {
                    gameOver = true;
                    gameLoop.stop();
                    backBtn.setVisible(true);
                    quitButton.setVisible(false);
                }
            }
        }
    }

    } else {
    // Shape selection area
    int startY = rows * tileSize + 20;
    int startX = 50;

    for (Shape shape : currentShapes) {
        boolean clicked = false;

        // Check if user clicked on any tile of the shape
        for (Tile t : shape.blocks) {
            int tileX = startX + t.x * tileSize;
            int tileY = startY + t.y * tileSize;

            Rectangle tileRect = new Rectangle(tileX, tileY, tileSize, tileSize);
            if (tileRect.contains(mouseX, mouseY)) {
                selectedShape = shape;
                selectedShapeAnchorX = t.x; // store clicked tile in shape
                selectedShapeAnchorY = t.y;
                clicked = true;
                break;
            }
        }

            if (clicked) break;
            startX += 150;
        }
    }
    }

    public void mouseClicked(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}
}
