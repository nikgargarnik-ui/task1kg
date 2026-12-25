package model;

import config.SceneConfig;
import java.awt.BasicStroke;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;

public class Cloud {
    private double x;
    private final double y;
    private final double scale;
    private final double speed;

    public Cloud(double x, double y, double scale, double speed) {
        this.x = x;
        this.y = y;
        this.scale = scale;
        this.speed = speed;
    }

    public void update() {
        x += speed;
        double cloudWidth = 130 * scale;
        if (x > SceneConfig.WIDTH + cloudWidth) {
            x = -cloudWidth;
        }
    }

    public void draw(Graphics2D g2d) {
        Graphics2D g = (Graphics2D) g2d.create();
        g.translate(x, y);
        g.scale(scale, scale);

        g.setColor(SceneConfig.CLOUD_COLOR);
        g.fill(new Ellipse2D.Double(0, 18, 50, 34));
        g.fill(new Ellipse2D.Double(28, 4, 62, 48));
        g.fill(new Ellipse2D.Double(68, 14, 56, 38));
        g.fillRect(24, 30, 82, 22);

        g.setColor(SceneConfig.OUTLINE_COLOR);
        g.setStroke(new BasicStroke(1.5f));
        g.draw(new Ellipse2D.Double(0, 18, 50, 34));
        g.draw(new Ellipse2D.Double(28, 4, 62, 48));
        g.draw(new Ellipse2D.Double(68, 14, 56, 38));

        g.dispose();
    }
}