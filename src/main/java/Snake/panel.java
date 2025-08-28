package Snake;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;


public class panel extends JPanel implements ActionListener {
    public static final int SCREEN_WIDTH = 1300;
    public static final int SCREEN_HEIGHT = 700;
    public static final int UNIT_SIZE = 30;
    public static final int UNITES = (1300*700)/UNIT_SIZE;
    Random random = new Random();
    Timer timer;
    public static int DELAY = 75;
    int appleX;
    int appleY;
    int applesEaten;
    final int[] x = new int[UNITES];
    final int[] y = new int[UNITES];
    int bodyparts = 6;
    char direction = 'R';
    boolean running = false;



    public panel(){
        this.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        this.setBackground(Color.black);
        startgame();
       this.setFocusable(true);
       this.addKeyListener(new KeyAdapter() {
           @Override
           public void keyPressed(KeyEvent e) {
               super.keyPressed(e);
               switch(e.getKeyCode()){
                   case KeyEvent.VK_LEFT : {
                       if (direction != 'R'){
                           direction = 'L';
                           break;
                       }
                   }
                   case KeyEvent.VK_RIGHT:  {
                       if (direction != 'L'){
                           direction = 'R';
                           break;
                       }
                   }
                   case KeyEvent.VK_UP:  {
                       if (direction != 'D'){
                           direction = 'U';
                           break;
                       }
                   }
                   case KeyEvent.VK_DOWN:  {
                       if (direction != 'U'){
                           direction = 'D';
                           break;
                       }
                   }
               }
           }
       });
    }
    public void startgame(){
        running = true;
        timer = new Timer(DELAY, this);
        timer.start();
        newapple();

    }
    public void newapple(){
     appleX = random.nextInt(SCREEN_WIDTH/UNIT_SIZE)*UNIT_SIZE;
     appleY = random.nextInt(SCREEN_HEIGHT/UNIT_SIZE)*UNIT_SIZE;

    }
    public void paintComponent(Graphics g){
     super.paintComponent(g);
     draw(g);
    }
    public void draw(Graphics g){
        if (running){
            g.setColor(Color.red);
            g.setFont(new Font("tribuchet", Font.BOLD, 30));
            g.drawString("score "+ applesEaten, SCREEN_WIDTH/2, 40);
            for (int i = 0; i < (SCREEN_WIDTH/UNIT_SIZE);i++){
                g.setColor(Color.blue);
                g.drawLine(i*UNIT_SIZE, 0, i*UNIT_SIZE, SCREEN_HEIGHT);
                g.drawLine(0, i*UNIT_SIZE,SCREEN_WIDTH, i*UNIT_SIZE);
            }
            g.setColor(Color.RED);
            g.fillOval(appleX, appleY, UNIT_SIZE, UNIT_SIZE);
            for (int i = 0; i< bodyparts; i++){
                if (i == 0){
                    g.setColor(Color.red);
                    g.fillOval(x[i], y[i], UNIT_SIZE, UNIT_SIZE);
                }else{
                    g.setColor(Color.GREEN);
                    g.fillOval(x[i], y[i], UNIT_SIZE, UNIT_SIZE);
                }
            }
        }

    }
    public void colision(){
     //verificacion cuerpo
        for (int i = bodyparts; i>0; i--){
            if ((x[0] == x[i]) && (y[0] == y[i]) ){
                running = false;
            }

        }
        //verificacion paredes
        if(x[0] > SCREEN_WIDTH){
            running = false;
        }
        if (x[0] < 0){
            running = false;
        }
        //verificacion paredes abajo
        if (y[0] < 0){
            running = false;
        }
        if (y[0] > SCREEN_HEIGHT){
            running = false;
        }
    }
    public void move(){
        for (int i = bodyparts; i >0 ; i--) {
            x[i] = x[i-1];
            y[i] = y[i-1];
        }
        switch (direction){
            case 'R' -> x[0] += 30;
            case 'L' -> x[0] -= 30;
            case 'U' -> y[0] -= 30;
            case 'D' -> y[0] += 30;
        }
    }
   void checkApple(){
        if((x[0] == appleX) && (y[0] == appleY)){
            applesEaten++;
            newapple();
            bodyparts++;
        }
   }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running){
           move();
           checkApple();
           colision();
    }
        repaint();
    }


}
