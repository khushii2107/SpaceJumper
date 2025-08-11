import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import components.Background;
import components.Player;
import components.Asteroids;

public class GamePanel extends JPanel implements KeyListener, Runnable {
  
  private int WIDTH;
  private int HEIGHT;
  
  private Thread animator;
  private boolean running = false;
  private boolean gameOver = false;
  private boolean gameWon = false;
  
  private Background background;
  private Player player;
  private Asteroids asteroids;

  private int score;
  private int targetScore = 1000;
  private int gameSpeed;
  private float speedMultiplier = 1.0f;
  
  public GamePanel() {
    this.WIDTH = UserInterface.WIDTH;
    this.HEIGHT = UserInterface.HEIGHT;
    this.gameSpeed = UserInterface.selectedSpeed;

    if (gameSpeed == 20) {
        speedMultiplier = 0.5f;
    } else if (gameSpeed == 5) {
        speedMultiplier = 2.0f;
    } else {
        speedMultiplier = 1.0f;
    }
    
    background = new Background(WIDTH, HEIGHT);
    player = new Player(WIDTH, HEIGHT);
    asteroids = new Asteroids(WIDTH, HEIGHT);
    score = 0;
    
    setSize(WIDTH, HEIGHT);
    setVisible(true);
  }
  
  public void paint(Graphics g) {
    super.paint(g);
    
    background.create(g);
    
    if (!running && !gameOver && !gameWon) {
        g.setColor(Color.WHITE);
        
        Font titleFont = new Font("Arial", Font.BOLD, 40);
        Font startFont = new Font("Courier New", Font.BOLD, 30);
        
        // Use FontMetrics to center the text
        FontMetrics fmTitle = g.getFontMetrics(titleFont);
        String titleText = "SPACE JUMPER";
        int titleX = (WIDTH - fmTitle.stringWidth(titleText)) / 2;
        int titleY = HEIGHT / 2 - 80;
        
        FontMetrics fmStart = g.getFontMetrics(startFont);
        String startText = "Press Space to Start";
        int startX = (WIDTH - fmStart.stringWidth(startText)) / 2;
        int startY = HEIGHT / 2;
        
        g.setFont(titleFont);
        g.drawString(titleText, titleX, titleY);
        
        g.setFont(startFont);
        g.drawString(startText, startX, startY);
        
    } else {
        g.setColor(new Color(255, 165, 0));
        g.setFont(new Font("Courier New", Font.BOLD, 25));
        g.drawString("Score: " + score, getWidth()/2 - 50, 50);
        
        player.create(g);
        asteroids.create(g);
    }
    
    g.setColor(Color.RED);
    
    if (gameOver) {
        g.setFont(new Font("Courier New", Font.BOLD, 40));
        String gameOverText = "GAME OVER";
        FontMetrics fmGameOver = g.getFontMetrics();
        int gameOverX = (WIDTH - fmGameOver.stringWidth(gameOverText)) / 2;
        g.drawString(gameOverText, gameOverX, HEIGHT/2 - 20);
    }
    
    if (gameWon) {
        g.setFont(new Font("Courier New", Font.BOLD, 40));
        String winText = "YOU WIN!";
        FontMetrics fmWin = g.getFontMetrics();
        int winX = (WIDTH - fmWin.stringWidth(winText)) / 2;
        g.drawString(winText, winX, HEIGHT/2 - 20);
    }
  }
  
  public void run() {
    running = true;

    while(running) {
      updateGame();
      repaint();
      try {
        Thread.sleep(10);
      } catch(InterruptedException e) {
        e.printStackTrace();
      }
    }
    
    try {
        Thread.sleep(3000);
    } catch(InterruptedException e) {
        e.printStackTrace();
    }
    
    String message = "Would you like to play again?";
    String title = "Game Over";
    if (gameWon) {
        title = "You Win!";
    }
    
    int choice = JOptionPane.showConfirmDialog(
        null,
        message,
        title,
        JOptionPane.YES_NO_OPTION
    );

    if (choice == JOptionPane.YES_OPTION) {
        reset();
        animator = new Thread(this);
        animator.start();
    } else {
        System.exit(0);
    }
  }
  
  public void updateGame() {
    score += 1;
    background.update(speedMultiplier);
    asteroids.update(speedMultiplier);
    // Use the new collision bounds for the check
    if(asteroids.hasCollided(player.getCollisionBounds())) {
      player.die();
      repaint();
      running = false;
      gameOver = true;
    }
    player.update(speedMultiplier);

    if (score >= targetScore) {
        running = false;
        gameWon = true;
    }
  }

  public void reset() {
    score = 0;
    asteroids = new Asteroids(WIDTH, HEIGHT);
    player = new Player(WIDTH, HEIGHT);
    gameOver = false;
    gameWon = false;
    running = true;
  }
  
  public void keyTyped(KeyEvent e) {
    if(e.getKeyChar() == ' ') {    
      if (animator == null || !running) {
        animator = new Thread(this);
        animator.start();     
        player.startRunning();
      } else {
        player.jump();
      }
    }
  }
  
  public void keyPressed(KeyEvent e) {}
  
  public void keyReleased(KeyEvent e) {}
}