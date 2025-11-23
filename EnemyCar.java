package racing;

import java.awt.*;

public class EnemyCar {
    private int x, y, width, height;
    private int speed;

    public EnemyCar(int x, int y, int w, int h, int speed) {
        this.x = x;
        this.y = y;
        this.width = w;
        this.height = h;
        this.speed = speed;
    }

    public void update() {
        y += speed;
    }

    public void draw(Graphics2D g) {
        // shadow
        g.setColor(new Color(0,0,0,80));
        g.fillRoundRect(x + 8, y + height - 10, width - 10, 10, 10, 10);

        // car body (red)
        g.setColor(new Color(200, 40, 40));
        g.fillRoundRect(x, y, width, height, 16, 16);

        // windows
        g.setColor(new Color(200,230,255,200));
        g.fillRect(x + 12, y + 18, width - 24, 36);

        // wheels
        g.setColor(Color.BLACK);
        g.fillRect(x + 6, y + height - 20, 16, 12);
        g.fillRect(x + width - 22, y + height - 20, 16, 12);
    }

    public Rectangle getBounds() {
        return new Rectangle(x + 8, y + 10, width - 16, height - 20);
    }

    public int getY() {
        return y;
    }
}
