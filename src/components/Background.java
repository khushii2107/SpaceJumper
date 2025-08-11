package components;

import java.awt.Graphics;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Random;

public class Background {
    private class Star {
        int x, y, size;
        Color color;
        int speed;
        private int screenWidth;
        private int screenHeight;

        public Star(int screenWidth, int screenHeight) {
            this.screenWidth = screenWidth;
            this.screenHeight = screenHeight;
            Random rand = new Random();
            x = rand.nextInt(screenWidth);
            y = rand.nextInt(screenHeight);
            
            size = rand.nextInt(3) + 1;
            if (size == 1) {
                speed = 1;
                color = new Color(200, 200, 200);
            } else if (size == 2) {
                speed = 2;
                color = new Color(150, 150, 150);
            } else {
                speed = 3;
                color = new Color(100, 100, 100);
            }
        }

        public void update(float speedMultiplier) {
            x -= speed * speedMultiplier;
            if (x < 0) {
                Random rand = new Random();
                x = screenWidth;
                y = rand.nextInt(screenHeight);
            }
        }

        public void draw(Graphics g) {
            g.setColor(color);
            g.fillRect(x, y, size, size);
        }
    }

    private ArrayList<Star> stars;
    private int screenWidth;
    private int screenHeight;

    public Background(int screenWidth, int screenHeight) {
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
        stars = new ArrayList<>();
        for (int i = 0; i < 300; i++) {
            stars.add(new Star(screenWidth, screenHeight));
        }
    }
    
    public void update(float speedMultiplier) {
        for (Star star : stars) {
            star.update(speedMultiplier);
        }
    }
    
    public void create(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, screenWidth, screenHeight);
        for (Star star : stars) {
            star.draw(g);
        }
    }
}