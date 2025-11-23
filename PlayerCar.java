package racing;

import java.awt.*;

public class PlayerCar {
    private int x, y, width, height;
    private int targetX;
    private final int lanePositions[] = GamePanel.class.getDeclaredFields().length > 0 ? new int[] {} : new int[]{}; // not used — lane X passed externally
    private int currentLaneIndex = 1; // 0-left,1-center,2-right
    private final int[] lanes = new int[] { GamePanel.WIDTH/4 - 40, GamePanel.WIDTH/2 - 40, 3*GamePanel.WIDTH/4 - 40 };

    private double speed = 0; // for display (not used for vertical movement)
    private double lerpSpeed = 0.2; // smoothing for lane switch

    public PlayerCar(int x, int y, int w, int h) {
        this.x = x;
        this.targetX = x;
        this.y = y;
        this.width = w;
        this.height = h;

        // set current lane by matching x to closest
        for (int i = 0; i < lanes.length; i++) {
            if (lanes[i] == x) {
                currentLaneIndex = i;
                break;
            }
        }
    }

    public void moveLeft() {
        if (currentLaneIndex > 0) {
            currentLaneIndex--;
            targetX = lanes[currentLaneIndex];
        }
    }

    public void moveRight() {
        if (currentLaneIndex < lanes.length - 1) {
            currentLaneIndex++;
            targetX = lanes[currentLaneIndex];
        }
    }

    public void update() {
        // smooth transition to targetX
        int dx = targetX - x;
        if (Math.abs(dx) > 1) {
            x += Math.signum(dx) * Math.max(1, (int)(Math.abs(dx) * lerpSpeed));
        } else {
            x = targetX;
        }

        // speed display increases when changing lane (just cosmetic)
        speed = 8 + Math.abs(dx) * 0.05;
    }

    public void draw(Graphics2D g) {
        // shadow
        g.setColor(new Color(0,0,0,80));
        g.fillRoundRect(x + 8, y + height - 10, width - 10, 10, 10, 10);

        // car body
        g.setColor(new Color(12,160,59)); // greenish
        g.fillRoundRect(x, y, width, height, 18, 18);

        // windows
        g.setColor(new Color(200,230,255,220));
        g.fillRect(x + 12, y + 18, width - 24, 40);

        // wheels
        g.setColor(Color.BLACK);
        g.fillRect(x + 6, y + height - 20, 16, 12);
        g.fillRect(x + width - 22, y + height - 20, 16, 12);
    }

    public Rectangle getBounds() {
        return new Rectangle(x + 8, y + 10, width - 16, height - 20);
    }

    public double getSpeed() {
        return speed;
    }
}
