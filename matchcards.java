//package MemoryCard_Game;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
public class matchcards extends JPanel{

    int boardHeight;
    int boardWidth;
    int cardSize;

    CardLayout cardLayout;
    JPanel container;

    JButton menuButton;
    JButton restartButton;
    JButton quitButton;

    class Cards{
        String Cardname;
        ImageIcon Cardimageicon;
        Cards(String Cardname , ImageIcon Cardimageicon){
            this.Cardname = Cardname;
            this.Cardimageicon = Cardimageicon;
        }
        public String toString(){
            return Cardname;
        }
    }
     String[] cardlist = { // for tracking the card names
            "darkness",
            "double",
            "fairy",
            "fighting",
            "fire",
            "grass",
            "lightning",
            "metal",
            "psychic",
            "water"
        };

        //for making the grid of the game
        int rows = 4;
        int columns = 5;
        int cardwidth = 120;
        int cardheight = 140;
        ArrayList<Cards> cardset ; //this is a deck of cards
        ImageIcon cardbackImageIcon;

        //calculating for the constant design
        int boardwidth = columns * cardwidth; //5*120=600px
        int boardheight = rows * cardheight; //4*140=560px

        //JFrame frame = new JFrame("Arcade Match Cards");
        JLabel textLabel = new JLabel();
        JPanel textPanel = new JPanel();
        JPanel BoardPanel = new JPanel();
        //JPanel restartPanel = new JPanel();
        //JButton restartButton = new JButton();
        int errorcount = 0;
        ArrayList<JButton> board;
        Timer hidecardTimer;
        boolean gameready = false;
        JButton selectedcard1;
        JButton selectedcard2;


    matchcards(int boardHeight, int boardWidth, CardLayout cardLayout, JPanel container){

        this.cardLayout = cardLayout;
        this.container = container;
        this.boardHeight = boardHeight;
        this.boardWidth = boardWidth;

        setLayout(null);
        setPreferredSize(new Dimension(this.boardWidth, this.boardHeight));
        setBackground(Color.BLACK);


        SetupCards();
        Shufflecards();

        textLabel.setFont(new Font("Arial" , Font.PLAIN,20));
        textLabel.setHorizontalAlignment(JLabel.CENTER);
        textLabel.setText("Errors:"+ Integer.toString(errorcount));
        textPanel.setBounds(0, 0, boardwidth, 40);
        textPanel.add(textLabel);  
        add(textPanel); 
        


        //card game board
        board = new ArrayList<JButton>();
        BoardPanel.setLayout(new GridLayout(rows,columns));
        for(int i =0; i < cardset.size(); i++){
            JButton tile = new JButton();
            tile.setPreferredSize(new Dimension(cardwidth,cardheight));
            tile.setOpaque(true);
            tile.setIcon(cardset.get(i).Cardimageicon);
            tile.setFocusable(false);
            tile.addActionListener(new ActionListener() {
                
                public void actionPerformed(ActionEvent e) {
                    if (!gameready) {
                        return;
                    }
                    JButton tile = (JButton) e.getSource();
                    if (tile.getIcon() == cardbackImageIcon) {
                        if (selectedcard1 == null) {
                            selectedcard1 = tile;
                            int index = board.indexOf(selectedcard1);
                            selectedcard1.setIcon(cardset.get(index).Cardimageicon);
                        }
                        else if (selectedcard2 == null) {
                            selectedcard2 = tile;
                            int index = board.indexOf(selectedcard2);
                            selectedcard2.setIcon(cardset.get(index).Cardimageicon);

                            if (selectedcard1.getIcon() != selectedcard2.getIcon()) {
                                errorcount += 1;
                                textLabel.setText("Errors: " + Integer.toString(errorcount));
                                hidecardTimer.start();
                            }
                            else {
                                selectedcard1.setBackground(Color.LIGHT_GRAY);
                                selectedcard1.setEnabled(false);

                                selectedcard2.setBackground(Color.LIGHT_GRAY);
                                selectedcard2.setEnabled(false);

                                selectedcard1 = null;
                                selectedcard2 = null;

                                checkGameOver();
                            }
                        }
                    }
                }
            });
            
            board.add(tile);
            BoardPanel.add(tile);
        }
        //frame.add(BoardPanel);
        BoardPanel.setBounds(0, 40, boardwidth, boardheight);
        add(BoardPanel);

        //JPanel bottomPanel = new JPanel();

        //Restart Button
        restartButton = new JButton("Restart");
        restartButton.setFont(new Font("Sans Serif", Font.BOLD, 20));
        restartButton.setFocusPainted(false);
        restartButton.setBounds((boardwidth - 200)/2, (boardheight / 2), 200, 60);
        restartButton.setVisible(false);
        add(restartButton);
        restartButton.addActionListener(e -> resetGame());

        //Menu Button
        menuButton = new JButton("Menu");
        menuButton.setFont(new Font("Sans Serif", Font.BOLD, 20));
        menuButton.setFocusPainted(false);
        menuButton.setBounds((boardwidth - 200)/2, (boardheight / 2)+80, 200, 60);
        menuButton.setVisible(false);
        add(menuButton);

        //Quit Button
        quitButton = new JButton("Quit");
        quitButton.setFont(new Font("Sans Serif", Font.BOLD, 14));
        quitButton.setFocusPainted(false);
        quitButton.setBounds(boardwidth - 110, 5, 100, 30);
        add(quitButton);

        setComponentZOrder(quitButton, 0);
        setComponentZOrder(restartButton, 0);
        setComponentZOrder(menuButton, 0);
        repaint();

        //menu Button
        menuButton.addActionListener(e -> {
            cardLayout.show(container, "Menu");
        });

        quitButton.addActionListener(e -> {
            cardLayout.show(container, "Menu");
        });

        //start game
        hidecardTimer = new Timer(1000, new ActionListener(){
            
            public void actionPerformed(ActionEvent e) {
                hidecards();
                
            }

        });
        hidecardTimer.setRepeats(false);
    }

    public void startGame() {
        // Hide end-of-game buttons
        restartButton.setVisible(false);
        menuButton.setVisible(false);
        
        // Show Quit button immediately
        quitButton.setVisible(true);

        // Reset game state
        gameready = false;
        selectedcard1 = null;
        selectedcard2 = null;
        errorcount = 0;
        textLabel.setText("Errors: 0");

        // Shuffle cards
        Shufflecards();

        // Reset board buttons
        for (int i = 0; i < board.size(); i++) {
            board.get(i).setIcon(cardbackImageIcon);
            board.get(i).setEnabled(true);
            board.get(i).setBackground(null);
        }

        // Ready to start game
        gameready = true;
    }
    
    void SetupCards() {
            cardset = new ArrayList<>();
            //loading the path
            String folderPath = "C:\\Users\\hp\\OneDrive\\Desktop\\visual code\\java_project\\";
                for (String Cardname : cardlist) {
                    String fullPath = folderPath + Cardname + ".png";
                    Image cardImg = new ImageIcon(fullPath).getImage();
                    ImageIcon cardImageIcon = new ImageIcon(
                            cardImg.getScaledInstance(cardwidth, cardheight, Image.SCALE_SMOOTH)
                    );
                    Cards card = new Cards(Cardname, cardImageIcon);
                    cardset.add(card);
            }
            cardset.addAll(new ArrayList<>(cardset)); // duplicating cards
                //loading the path
                String backPath = "C:\\Users\\hp\\OneDrive\\Desktop\\visual code\\java_project\\back.png"; 
                Image backImg = new ImageIcon(backPath).getImage();
                cardbackImageIcon = new ImageIcon(
                        backImg.getScaledInstance(cardwidth, cardheight, Image.SCALE_SMOOTH)
                );
    }

    void Shufflecards(){
        System.out.println(cardset);
        //shuffling the cards
        for(int i =0; i < cardset.size(); i++){
            int j = (int)(Math.random() * cardset.size());//to get the random index
            //now swap
            Cards temp = cardset.get(i);
            cardset.set(i,cardset.get(j));
            cardset.set(j,temp);
        }
        System.out.println(cardset);
    }
    void hidecards(){
        if(gameready && selectedcard1 != null && selectedcard2 != null){
            selectedcard1.setIcon(cardbackImageIcon);
            selectedcard1=null;
            selectedcard2.setIcon(cardbackImageIcon);
            selectedcard2=null;
        }else{
            for(int i =0; i < board.size(); i++){
            board.get(i).setIcon(cardbackImageIcon);
            }
            gameready = true;

        }   
    }
    
    void checkGameOver() {
        boolean allMatched = true;

        for (JButton tile : board) {
            if (tile.isEnabled()) {
                allMatched = false;
                break;
            }
        }

        if (allMatched) {
            restartButton.setVisible(true);
            menuButton.setVisible(true);
            quitButton.setVisible(false);
            gameready = false;
        }
    }

    public void resetGame() {

        restartButton.setVisible(false);
        menuButton.setVisible(false);

        gameready = false;
        selectedcard1 = null;
        selectedcard2 = null;

        Shufflecards();

        for (int i = 0; i < board.size(); i++) {
            board.get(i).setIcon(cardbackImageIcon);
            board.get(i).setBackground(null);
            board.get(i).setEnabled(true);
        }

        errorcount = 0;
        textLabel.setText("Errors: 0");

        hidecardTimer.start();
    }
}
