package mainmenu;

import javax.swing.*;
import java.awt.*;

// Import game launchers
import brickbreaker.Main;
import snake.Main1;
import pacman.PacmanGame;

public class MainMenu extends JFrame {

    public MainMenu() {
        setTitle("Game Launcher");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 1, 10, 10));
        setLocationRelativeTo(null); // Center the window

        JLabel title = new JLabel("Choose a Game", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        JButton brickBtn = new JButton("Play Brick Breaker");
        JButton snakeBtn = new JButton("Play Snake");
        JButton pacmanBtn = new JButton("Play Pacman");

        // Add button actions
        brickBtn.addActionListener(e ->{dispose(); Main.main(null);});
        //snakeBtn.addActionListener(e ->{dispose();Main1.main(null);});
        snakeBtn.addActionListener(e -> {
    dispose();
    try {
        Main1.main(null);
    } catch (Exception ex) {
        ex.printStackTrace();
    }
});

        pacmanBtn.addActionListener(e ->{dispose(); PacmanGame.main(null);});

        add(title);
        add(brickBtn);
        add(snakeBtn);
        add(pacmanBtn);

        setVisible(true);
    }

    public static void main(String[] args) {
        new MainMenu();
    }
}

//javac -d out src\brickbreaker\*.java src\snake\*.java src\pacman\*.java src\mainmenu\*.java
//java -cp out mainmenu.MainMenu