package components;

import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

public class Asteroids {

    private class Asteroid {
        Rectangle bounds;
        float xVelocity, yVelocity;
        BufferedImage image;
        
        public Asteroid(Rectangle bounds, float xVelocity, float yVelocity, BufferedImage image) {
            this.bounds = bounds;
            this.xVelocity = xVelocity;
            this.yVelocity = yVelocity;
            this.image = image;
        }
    }

    private ArrayList<Asteroid> asteroids;
    private int screenWidth;
    private int screenHeight;
    private Random random;

    private ArrayList<BufferedImage> asteroidImages;
    private long lastSpawnTime;
    private int spawnInterval = 1000;
    
    private final float scaleFactor = 0.5f;
    private final float collisionScale = 0.7f; // Collision box is 70% of image size

    public Asteroids(int screenWidth, int screenHeight) {
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
        asteroids = new ArrayList<>();
        random = new Random();
        asteroidImages = new ArrayList<>();

        try {
            asteroidImages.add(ImageIO.read(getClass().getResource("/resources/asteroid_1.png")));
            asteroidImages.add(ImageIO.read(getClass().getResource("/resources/asteroid_2.png")));
            asteroidImages.add(ImageIO.read(getClass().getResource("/resources/asteroid_3.png")));
        } catch (IOException e) {
            System.err.println("Error loading asteroid images: " + e.getMessage());
        }
        
        lastSpawnTime = System.currentTimeMillis();
    }

    private void addAsteroid() {
        int size = 0;
        BufferedImage selectedImage = null;

        if (!asteroidImages.isEmpty()) {
            selectedImage = asteroidImages.get(random.nextInt(asteroidImages.size()));
            size = (int) (selectedImage.getWidth() * scaleFactor);
        } else {
            size = random.nextInt(70) + 30;
        }
        
        int side = random.nextInt(4);
        int x, y;
        float xVel, yVel;

        switch (side) {
            case 0:
                x = random.nextInt(screenWidth);
                y = -size;
                xVel = (float) (random.nextBoolean() ? random.nextFloat() * 2 - 1 : random.nextFloat() * 2 - 1);
                yVel = random.nextFloat() * 5 + 1;
                break;
            case 1:
                x = screenWidth + size;
                y = random.nextInt(screenHeight);
                xVel = -(random.nextFloat() * 5 + 1);
                yVel = (float) (random.nextBoolean() ? random.nextFloat() * 2 - 1 : random.nextFloat() * 2 - 1);
                break;
            case 2:
                x = random.nextInt(screenWidth);
                y = screenHeight + size;
                xVel = (float) (random.nextBoolean() ? random.nextFloat() * 2 - 1 : random.nextFloat() * 2 - 1);
                yVel = -(random.nextFloat() * 5 + 1);
                break;
            case 3:
            default:
                x = -size;
                y = random.nextInt(screenHeight);
                xVel = random.nextFloat() * 5 + 1;
                yVel = (float) (random.nextBoolean() ? random.nextFloat() * 2 - 1 : random.nextFloat() * 2 - 1);
                break;
        }
        
        asteroids.add(new Asteroid(new Rectangle(x, y, size, size), xVel, yVel, selectedImage));
    }

    public void update(float speedMultiplier) {
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastSpawnTime > spawnInterval) {
            addAsteroid();
            lastSpawnTime = currentTime;
        }

        Iterator<Asteroid> iterator = asteroids.iterator();
        while (iterator.hasNext()) {
            Asteroid asteroid = iterator.next();
            asteroid.bounds.x += asteroid.xVelocity * speedMultiplier;
            asteroid.bounds.y += asteroid.yVelocity * speedMultiplier;
            
            if (asteroid.bounds.x + asteroid.bounds.width < 0 || asteroid.bounds.x > screenWidth ||
                asteroid.bounds.y + asteroid.bounds.height < 0 || asteroid.bounds.y > screenHeight) {
                iterator.remove();
            }
        }
    }

    public void create(Graphics g) {
        if (!asteroidImages.isEmpty()) {
            for (Asteroid asteroid : asteroids) {
                g.drawImage(asteroid.image, asteroid.bounds.x, asteroid.bounds.y, asteroid.bounds.width, asteroid.bounds.height, null);
            }
        } else {
            g.setColor(Color.DARK_GRAY);
            for (Asteroid asteroid : asteroids) {
                g.fillRect(asteroid.bounds.x, asteroid.bounds.y, asteroid.bounds.width, asteroid.bounds.height);
            }
        }
    }

    public boolean hasCollided(Rectangle playerBounds) {
        for (Asteroid asteroid : asteroids) {
            // A new collision box that is 70% of the asteroid's total size
            int collisionBoxWidth = (int) (asteroid.bounds.width * collisionScale);
            int collisionBoxHeight = (int) (asteroid.bounds.height * collisionScale);
            int collisionBoxX = asteroid.bounds.x + (asteroid.bounds.width - collisionBoxWidth) / 2;
            int collisionBoxY = asteroid.bounds.y + (asteroid.bounds.height - collisionBoxHeight) / 2;
            
            Rectangle asteroidCollisionBox = new Rectangle(collisionBoxX, collisionBoxY, collisionBoxWidth, collisionBoxHeight);
            
            if (playerBounds.intersects(asteroidCollisionBox)) {
                return true;
            }
        }
        return false;
    }

    public void resume() {}
}