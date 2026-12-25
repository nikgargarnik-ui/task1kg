package ui;

import config.SceneConfig;
import java.awt.BasicStroke;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.util.Arrays;
import java.util.List;
import javax.swing.JPanel;
import javax.swing.Timer;
import model.Airplane;
import model.Cloud;

public class DrawingPanel extends JPanel {
    private static final double BASE_PLANE_Y = 260.0;

    private final List<Cloud> clouds;
    private final Airplane airplane;
    private final Timer timer;

    private int ticks;
    private double planeX = -140.0;
    private double pitchRadians;

    public DrawingPanel() {
        setPreferredSize(new Dimension(SceneConfig.WIDTH, SceneConfig.HEIGHT));
        this.clouds = Arrays.asList(
                new Cloud(80, 75, 1.0, 0.35),
                new Cloud(390, 125, 0.75, 0.22),
                new Cloud(640, 65, 1.15, 0.40)
        );
        this.airplane = new Airplane(planeX, BASE_PLANE_Y, 1.0);

        this.timer = new Timer(SceneConfig.TIMER_DELAY_MS, e -> updateScene());
        this.timer.start();
    }

    private void updateScene() {
        ticks++;

        for (Cloud cloud : clouds) {
            cloud.update();
        }

        planeX += SceneConfig.PLANE_SPEED_PX_PER_TICK;
        if (planeX > SceneConfig.WIDTH + 160.0) {
            planeX = -160.0;
        }

        double phase = ticks * SceneConfig.WAVE_FREQUENCY;
        double planeY = BASE_PLANE_Y + Math.sin(phase) * SceneConfig.WAVE_AMPLITUDE_PX;
        pitchRadians = Math.cos(phase) * 0.08;

        airplane.setPosition(planeX, planeY);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        drawSky(g2d);
        drawSun(g2d);
        for (Cloud cloud : clouds) {
            cloud.draw(g2d);
        }
        airplane.draw(g2d, pitchRadians);
        drawCaption(g2d);

        g2d.dispose();
    }

    private void drawSky(Graphics2D g2d) {
        GradientPaint skyGradient = new GradientPaint(
                0, 0, SceneConfig.SKY_TOP,
                0, SceneConfig.HEIGHT, SceneConfig.SKY_BOTTOM
        );
        g2d.setPaint(skyGradient);
        g2d.fillRect(0, 0, SceneConfig.WIDTH, SceneConfig.HEIGHT);
    }

    private void drawSun(Graphics2D g2d) {
        double cx = 680;
        double cy = 95;
        double radius = 38;

        g2d.setColor(SceneConfig.SUN_COLOR);
        g2d.fill(new Ellipse2D.Double(cx - radius, cy - radius, radius * 2, radius * 2));

        g2d.setColor(SceneConfig.OUTLINE_COLOR);
        g2d.setStroke(new BasicStroke(2f));
        g2d.draw(new Ellipse2D.Double(cx - radius, cy - radius, radius * 2, radius * 2));

        for (int i = 0; i < 12; i++) {
            double angle = Math.toRadians(i * 30.0);
            int x1 = (int) Math.round(cx + Math.cos(angle) * (radius + 8));
            int y1 = (int) Math.round(cy + Math.sin(angle) * (radius + 8));
            int x2 = (int) Math.round(cx + Math.cos(angle) * (radius + 20));
            int y2 = (int) Math.round(cy + Math.sin(angle) * (radius + 20));
            g2d.drawLine(x1, y1, x2, y2);
        }
    }

    private void drawCaption(Graphics2D g2d) {
        g2d.setColor(SceneConfig.OUTLINE_COLOR);
        g2d.setFont(new Font("SansSerif", Font.BOLD, 16));
        g2d.drawString("Flight Demo", 20, 32);
    }
}