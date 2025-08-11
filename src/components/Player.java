package components;

import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.IOException;
import java.util.Random;

public class Player {
    private int x;
    private int y;
    private int width;
    private int height;
    private float yVelocity = 0;
    private float gravity = 2;
    
    private final int groundY;
    private BufferedImage image;
    private int defaultWidth = 42;
    private int defaultHeight = 45;

    private final float scaleFactor = 0.5f;
    private final float collisionScale = 0.8f; // Collision box is 80% of image size

    public Player(int screenWidth, int screenHeight) {
        this.groundY = screenHeight - 200;
        this.y = groundY;
        
        Random random = new Random();
        this.x = random.nextInt(screenWidth / 2);
        
        try {
            image = ImageIO.read(getClass().getResourceAsStream("/resources/spaceship.png"));
            if (image != null) {
                this.width = (int) (image.getWidth() * scaleFactor);
                this.height = (int) (image.getHeight() * scaleFactor);
            } else {
                System.err.println("Image not found, using default dimensions.");
                this.width = defaultWidth;
                this.height = defaultHeight;
            }
        } catch (IOException e) {
            System.err.println("Error loading spaceship.png: " + e.getMessage());
            this.width = defaultWidth;
            this.height = defaultHeight;
        }
    }
    
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
    
    // A new method to get a smaller collision box
    public Rectangle getCollisionBounds() {
        int collisionWidth = (int) (width * collisionScale);
        int collisionHeight = (int) (height * collisionScale);
        int collisionX = x + (width - collisionWidth) / 2;
        int collisionY = y + (height - collisionHeight) / 2;
        return new Rectangle(collisionX, collisionY, collisionWidth, collisionHeight);
    }

    public void jump() {
        yVelocity = -25;
    }
    
    public void update(float speedMultiplier) {
        y += yVelocity * speedMultiplier;
        yVelocity += gravity * speedMultiplier;
        
        if (y >= groundY) {
            y = groundY;
            yVelocity = 0;
        }
    }
    
    public void die() {}
    
    public void startRunning() {}
    
    public void create(Graphics g) {
        if (image != null) {
            g.drawImage(image, x, y, width, height, null);
        } else {
            g.setColor(Color.BLUE);
            g.fillRect(x, y, width, height);
        }
    }
}