import java.awt.*;
import javax.swing.*;

public class UserInterface {
  
  public static int WIDTH;
  public static int HEIGHT;
  
  public static int selectedSpeed;

  public void createAndShowGUI() {
    JFrame mainWindow = new JFrame("Space Jumper");
    mainWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    
    Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    WIDTH = (int) screenSize.getWidth();
    HEIGHT = (int) screenSize.getHeight();

    String[] options = {"Slow", "Medium", "Fast"};
    int choice = JOptionPane.showOptionDialog(
        null,
        "How would you like the game speed?",
        "Select Game Speed",
        JOptionPane.DEFAULT_OPTION,
        JOptionPane.QUESTION_MESSAGE,
        null,
        options,
        options[1]
    );

    switch (choice) {
      case 0:
        selectedSpeed = 20;
        break;
      case 1:
        selectedSpeed = 10;
        break;
      case 2:
        selectedSpeed = 5;
        break;
      default:
        selectedSpeed = 10;
        break;
    }
    
    mainWindow.setExtendedState(JFrame.MAXIMIZED_BOTH);
    mainWindow.setUndecorated(true);
    
    Container container = mainWindow.getContentPane();
    
    GamePanel gamePanel = new GamePanel();
    gamePanel.addKeyListener(gamePanel);
    gamePanel.setFocusable(true);
    
    container.setLayout(new BorderLayout());
    container.add(gamePanel, BorderLayout.CENTER);
    
    mainWindow.setVisible(true);
  }
  
  public static void main(String[] args) {
    javax.swing.SwingUtilities.invokeLater(new Runnable() {
      public void run() {
        new UserInterface().createAndShowGUI();
      }
    });
  }
}