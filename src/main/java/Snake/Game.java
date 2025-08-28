package Snake;

import javax.swing.*;

public class Game extends JFrame {
    public Game(){
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.add(new panel());
        this.pack();
        this.setResizable(false);
        this.setTitle("juego snake");
        this.setVisible(true);

    }

    public static void main(String[] args) {
        new Game();
    }
}
