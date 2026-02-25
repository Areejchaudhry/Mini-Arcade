import java.awt.*;
import java.util.Random;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

public class SnakeGame extends JPanel implements ActionListener, KeyListener{

    private class Tile{
        int x;
        int y;

        Tile(int x, int y){
            this.x = x;
            this.y = y;
        }
    }

    JButton btn;
    JButton backBtn;
    JButton quitButton; 

    int boardHeight;
    int boardWidth;
    int tileSize = 25;
    int uiHeight = tileSize;

    //snake
    Tile snakeHead;
    ArrayList<Tile> snakeBody;

    //food
    Tile food;
    Random random;

    //game logic
    Timer gameloop;
    Timer gameloop1;
    int velocityX;
    int velocityY;
    boolean gameOver = false;

    //Poison
    Tile poison;
    Random random2;

    CardLayout cardLayout;
    JPanel container;

    public SnakeGame(int boardHeight, int boardWidth, CardLayout cardLayout, JPanel container){

        this.cardLayout = cardLayout;
        this.container = container;

        //setting the size and color of frame
        this.boardHeight = boardHeight;
        this.boardWidth = boardWidth;
        setPreferredSize(new Dimension(this.boardWidth, this.boardHeight));
        setBackground(Color.BLACK);
        
        addKeyListener(this);
        setFocusable(true);

        //Defining position of snake head
        snakeHead = new Tile(5, 5);
        snakeBody = new ArrayList<Tile>();

        //defining position of food
        food = new Tile(10, 10);
        random = new Random();
        placeFood();

        //defining position of poison
        poison = new Tile(15, 15);
        random2 = new Random();
        placePoison();

        //for the movement of the snake
        velocityX = 0;
        velocityY = 0;

        //decide the time delay in snake movement in millisecond
        gameloop = new Timer(200, this);
        gameloop.start();


        setLayout(null);
        //Restart Button
        btn = new JButton("Restart");
        btn.setFont(new Font("Sans Serif", Font.BOLD,20));
        btn.setFocusPainted(false);
        btn.setBounds(200,330,200,60);
        btn.setVisible(false);

        btn.addActionListener(e -> restartGame());
        add(btn);
        revalidate();
        repaint();

        //back Button
        backBtn = new JButton("Menu");
        backBtn.setFont(new Font("Sans Serif", Font.BOLD,20));
        backBtn.setBounds(200, 400, 200, 60);
        backBtn.setFocusPainted(false);
        backBtn.setVisible(false);   

        backBtn.addActionListener(e -> {
        gameloop.stop();
        cardLayout.show(container, "Menu");
    });

        add(backBtn);

        //Quit Button
        quitButton = new JButton("Quit");
        quitButton.setFont(new Font("Sans Serif", Font.BOLD, 16));
        quitButton.setFocusPainted(false);
        quitButton.setBounds(470, 5, 120, 40);
        quitButton.addActionListener(e ->{
        gameloop.stop();
        cardLayout.show(container, "Menu");
    });
        add(quitButton);


    }

    public void paintComponent(Graphics g){
        super.paintComponent(g);
        draw(g);
    }

    //drawing components of game
    public void draw(Graphics g){

        //Grid
        /*for(int i = 0; i < boardHeight/tileSize; i++){
            g.drawLine(i*tileSize, 0, i*tileSize, boardHeight);
            g.drawLine(0, i*tileSize, boardWidth, i*tileSize);
        }*/

        g.drawLine(0, tileSize*2, boardWidth, tileSize*2);

        //Snake Head
        if(gameOver){
           g.setColor(Color.LIGHT_GRAY);
            g.fill3DRect(snakeHead.x*tileSize, (snakeHead.y+2)*tileSize, tileSize, tileSize, true);


        //Snake Body
        for(int i=0; i<snakeBody.size(); i++){
            Tile snakePart = snakeBody.get(i);
            g.fill3DRect(snakePart.x*tileSize, (snakePart.y+2)*tileSize, tileSize, tileSize, true);
        } 
        }
        else{
            g.setColor(Color.GREEN);
            g.fill3DRect(snakeHead.x*tileSize, (snakeHead.y+2)*tileSize, tileSize, tileSize, true);

            for(int i=0; i<snakeBody.size(); i++){
            Tile snakePart = snakeBody.get(i);
            g.fill3DRect(snakePart.x*tileSize, (snakePart.y+2)*tileSize, tileSize, tileSize, true);
         }
        }

        //Food 
        g.setColor(Color.RED);
        g.fill3DRect(food.x*tileSize, (food.y+2)*tileSize, tileSize, tileSize, true);

        //Poison
        g.setColor(Color.MAGENTA);
        g.fillOval(poison.x*tileSize, (poison.y+2)*tileSize, tileSize, tileSize);


        //Score
        //g.setFont(new Font("Arial", Font.PLAIN, 16));
        if(gameOver){
            g.setColor(Color.RED);
            //g.drawString("Game Over: " + String.valueOf(snakeBody.size()), tileSize-16, tileSize);
            g.setFont(new Font("Arial", Font.PLAIN, 50));
            g.drawString("Game Over" , 170, 275);

            g.setColor(Color.DARK_GRAY);
            g.fill3DRect(food.x*tileSize, (food.y+2)*tileSize, tileSize, tileSize, true);

            //Poison
            g.setColor(Color.LIGHT_GRAY);
            g.fillOval(poison.x*tileSize, (poison.y+2)*tileSize, tileSize, tileSize);


        }
        else{
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            g.drawString("Score: " +String.valueOf(snakeBody.size()), tileSize - 16, tileSize);
        }

    }

    //generate random food place
    public void placeFood(){
        food.x = random.nextInt(boardWidth/tileSize-2);
        food.y = random.nextInt(boardHeight/tileSize-2);
    }

    //generate random poison place
    public void placePoison(){
    boolean validPosition = false;

    while(!validPosition){
        poison.x = random2.nextInt(boardWidth/tileSize-2);
        poison.y = random2.nextInt(boardHeight/tileSize-2);

        validPosition = true;

        // not on snake head
        if(collision(poison, snakeHead)){
            validPosition = false;
        }

        // not on snake body
        for(Tile part : snakeBody){
            if(collision(poison, part)){
                validPosition = false;
                break;
            }
        }

        // not on food
        if(collision(poison, food)){
            validPosition = false;
            }
        }
    }

    //check collision
    public boolean collision(Tile tile1, Tile tile2){
        return tile1.x == tile2.x && tile1.y == tile2.y;
    }

    //movement of snake
    public void move(){
        //eat food
        if(collision(snakeHead, food)){
            snakeBody.add(new Tile(food.x, food.y));
            placeFood();
        }

        //Snake Body
        for(int i = snakeBody.size()-1; i>=0; i--){
            Tile snakePart = snakeBody.get(i);
            if(i==0){
                snakePart.x = snakeHead.x;
                snakePart.y = snakeHead.y;
            }
            else{
                Tile prevSnakePart = snakeBody.get(i-1);
                snakePart.x = prevSnakePart.x;
                snakePart.y = prevSnakePart.y;
            }
        }

        //moving snake head
        snakeHead.x += velocityX;
        snakeHead.y += velocityY;

        //game over conditions
        for(int i = 0; i<snakeBody.size(); i++){
            Tile snakePart = snakeBody.get(i);
            //game over if snake hits its own body
            if(collision(snakeHead, snakePart)){
                gameOver = true;
            }
            else if(collision(snakeHead, poison)){
                gameOver = true;
            }

        }
        //game over when snack hits the walls
        if(snakeHead.x*tileSize <= 0 || (snakeHead.x*tileSize)+tileSize >= boardWidth ||
            snakeHead.y*tileSize <= 0 || (snakeHead.y*tileSize)+tileSize >= boardHeight-2){
                gameOver = true;
        }
    }

    //Restart game
    public void restartGame(){

            snakeHead = new Tile(5,5);
            snakeBody.clear();
            velocityX = 0;
            velocityY = 0;
            gameOver = false;
            placeFood();
            placePoison();
            gameloop.start();
            btn.setVisible(false);
            backBtn.setVisible(false);
            quitButton.setVisible(true);
            requestFocusInWindow();
            repaint();

    }

    //draw the panel over and over again
    public void actionPerformed(ActionEvent e) {
        move();
        repaint();

        //stop the game loop
        if(gameOver){
            gameloop.stop();
            btn.setVisible(true);
            backBtn.setVisible(true);
            quitButton.setVisible(false);
        }
    }


    //detect the key press for snake movement
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_UP && velocityY != 1){
            velocityX = 0;
            velocityY = -1;
        }
        else if(e.getKeyCode() == KeyEvent.VK_DOWN && velocityY != -1){
            velocityX = 0;
            velocityY = 1;
        }
        else if(e.getKeyCode() == KeyEvent.VK_LEFT && velocityX != 1){
            velocityX = -1;
            velocityY = 0;
        }
        else if(e.getKeyCode() == KeyEvent.VK_RIGHT && velocityX != -1){
            velocityX = 1;
            velocityY = 0;
        }
    }

    public void keyTyped(KeyEvent e) {}
    public void keyReleased(KeyEvent e) {}
}