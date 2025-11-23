package racing;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class GamePanel extends JPanel implements ActionListener {
    // Panel size
    public static final int WIDTH = 400;
    public static final int HEIGHT = 700;

    // Lanes (3 lanes)
    private final int[] laneX = new int[] { WIDTH/4 - 40, WIDTH/2 - 40, 3*WIDTH/4 - 40 };

    private Timer timer;
    private final int DELAY = 16; // ~60 FPS

    private PlayerCar player;
    private final List<EnemyCar> enemies = new ArrayList<>();
    private final Random rand = new Random();

    private int spawnCounter = 0;
    private int spawnInterval = 80; // ticks

    private int score = 0;
    private int highScore = 0;
    private int speedIncreaseCounter = 0;

    private boolean gameOver = false;
    private boolean paused = false;

    public GamePanel() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.DARK_GRAY);

        setFocusable(true);
        requestFocusInWindow();
        initKeyBindings();

        player = new PlayerCar(laneX[1], HEIGHT - 160, 80, 140); // start middle lane

        timer = new Timer(DELAY, this);
    }

    public void startGame() {
        timer.start();
    }

    private void initKeyBindings() {
        InputMap im = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap am = getActionMap();

        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_LEFT, 0), "left");
        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_RIGHT, 0), "right");
        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_P, 0), "pause");
        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_R, 0), "restart");

        am.put("left", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!gameOver && !paused) player.moveLeft();
            }
        });

        am.put("right", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!gameOver && !paused) player.moveRight();
            }
        });

        am.put("pause", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                paused = !paused;
            }
        });

        am.put("restart", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resetGame();
            }
        });
    }

    private void resetGame() {
        enemies.clear();
        player = new PlayerCar(laneX[1], HEIGHT - 160, 80, 140);
        score = 0;
        spawnInterval = 80;
        spawnCounter = 0;
        speedIncreaseCounter = 0;
        gameOver = false;
        paused = false;
        timer.start();
        repaint();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (paused || gameOver) {
            repaint();
            return;
        }

        // Update game objects
        player.update();

        Iterator<EnemyCar> it = enemies.iterator();
        while (it.hasNext()) {
            EnemyCar ec = it.next();
            ec.update();
            if (ec.getY() > HEIGHT + 200) {
                it.remove();
                score += 10;
            }
            // collision
            if (ec.getBounds().intersects(player.getBounds())) {
                gameOver = true;
                timer.stop();
            }
        }

        // spawn logic
        spawnCounter++;
        if (spawnCounter >= spawnInterval) {
            spawnCounter = 0;
            int lane = rand.nextInt(laneX.length);
            int x = laneX[lane];
            int w = 80;
            int h = 140;
            int y = -h - rand.nextInt(200);
            int baseSpeed = 6 + (score / 100); // increase with score
            enemies.add(new EnemyCar(x, y, w, h, baseSpeed + rand.nextInt(3)));
        }

        // accelerate difficulty over time
        speedIncreaseCounter++;
        if (speedIncreaseCounter >= 1000 && spawnInterval > 40) {
            spawnInterval -= 5;
            speedIncreaseCounter = 0;
        }

        repaint();
    }

    @Override
    protected void paintComponent(Graphics g0) {
        super.paintComponent(g0);
        Graphics2D g = (Graphics2D) g0.create();

        // smooth
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw road
        drawRoad(g);

        // Draw player & enemies
        player.draw(g);
        for (EnemyCar ec : enemies) ec.draw(g);

        // HUD
        drawHUD(g);

        if (paused) drawCenterText(g, "PAUSED\nPress P to resume", 36);
        if (gameOver) {
            drawCenterText(g, "GAME OVER\nPress R to restart", 36);
            // show final score
            g.setFont(new Font("SansSerif", Font.BOLD, 18));
            g.setColor(Color.WHITE);
            g.drawString("Final Score: " + score, WIDTH/2 - 60, HEIGHT/2 + 80);
        }

        g.dispose();
    }

    private void drawRoad(Graphics2D g) {
        // road background
        int roadX = WIDTH/8;
        int roadW = WIDTH - 2*(WIDTH/8);
        g.setColor(new Color(30, 30, 30));
        g.fillRect(roadX, 0, roadW, HEIGHT);

        // lane separators (dashed)
        g.setStroke(new BasicStroke(6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND,0, new float[]{20f, 20f}, 0));
        g.setColor(Color.GRAY);
        int lane1 = WIDTH/2 - 1;
        int laneSep = roadW/3;
        // draw two separators
        g.drawLine(roadX + laneSep, 0, roadX + laneSep, HEIGHT);
        g.drawLine(roadX + 2*laneSep, 0, roadX + 2*laneSep, HEIGHT);

        // side borders
        g.setStroke(new BasicStroke(8f));
        g.setColor(Color.LIGHT_GRAY);
        g.drawRect(roadX-2, 0, roadW+4, HEIGHT);
    }

    private void drawHUD(Graphics2D g) {
        g.setFont(new Font("SansSerif", Font.BOLD, 16));
        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 10, 20);
        g.drawString("High: " + highScore, 10, 40);
        g.drawString("Speed: " + (int)player.getSpeed(), 10, 60);

        g.drawString("Controls: ← →  P (pause)  R (restart)", 10, HEIGHT - 10);
    }

    private void drawCenterText(Graphics2D g, String text, int size) {
        String[] lines = text.split("\n");
        g.setFont(new Font("SansSerif", Font.BOLD, size));
        FontMetrics fm = g.getFontMetrics();
        int totalHeight = lines.length * fm.getHeight();
        int y = (HEIGHT - totalHeight) / 2;
        g.setColor(new Color(0, 0, 0, 160));
        g.fillRect(WIDTH/2 - 160, y - 20, 320, totalHeight + 40);
        g.setColor(Color.WHITE);
        int i = 0;
        for (String line : lines) {
            int w = fm.stringWidth(line);
            g.drawString(line, WIDTH/2 - w/2, y + fm.getAscent() + i * fm.getHeight());
            i++;
        }
    }
}
