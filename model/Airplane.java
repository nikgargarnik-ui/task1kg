package model;

import config.SceneConfig;
import java.awt.BasicStroke;
import java.awt.Graphics2D;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;

public class Airplane {
    private double x;
    private double y;
    private final double scale;

    public Airplane(double x, double y, double scale) {
        this.x = x;
        this.y = y;
        this.scale = scale;
    }

    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getScale() {
        return scale;
    }

    public void draw(Graphics2D g2d, double pitchRadians) {
        Graphics2D g = (Graphics2D) g2d.create();
        g.translate(x, y);
        g.scale(scale, scale);
        g.rotate(pitchRadians);

        g.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        // Хвост
        Path2D tail = new Path2D.Double();
        tail.moveTo(-88, -8);
        tail.lineTo(-112, -42);
        tail.lineTo(-84, -42);
        tail.lineTo(-56, -8);
        tail.closePath();
        g.setColor(SceneConfig.STRIPE_COLOR);
        g.fill(tail);
        g.setColor(SceneConfig.OUTLINE_COLOR);
        g.draw(tail);

        // Фюзеляж (кривые Безье)
        Path2D fuselage = new Path2D.Double();
        fuselage.moveTo(-98, -10);
        fuselage.curveTo(-30, -24, 52, -24, 108, -6);
        fuselage.quadTo(126, 2, 108, 16);
        fuselage.curveTo(45, 24, -42, 22, -98, 10);
        fuselage.closePath();
        g.setColor(SceneConfig.FUSELAGE_COLOR);
        g.fill(fuselage);
        g.setColor(SceneConfig.OUTLINE_COLOR);
        g.draw(fuselage);

        // Декоративная полоса
        g.setColor(SceneConfig.STRIPE_COLOR);
        g.fill(new Rectangle2D.Double(-86, 2, 188, 7));

        // Крыло
        Path2D wing = new Path2D.Double();
        wing.moveTo(-28, 6);
        wing.lineTo(-62, 46);
        wing.lineTo(-14, 46);
        wing.lineTo(28, 8);
        wing.closePath();
        g.setColor(SceneConfig.WING_COLOR);
        g.fill(wing);
        g.setColor(SceneConfig.OUTLINE_COLOR);
        g.draw(wing);

        // Дуга на носу (обтекатель)
        g.setColor(SceneConfig.OUTLINE_COLOR);
        g.draw(new Arc2D.Double(86, -14, 34, 28, -65, 130, Arc2D.OPEN));

        // Иллюминаторы
        for (int i = 0; i < 6; i++) {
            double wx = -44 + i * 20;
            Ellipse2D window = new Ellipse2D.Double(wx, -10, 10, 8);
            g.setColor(SceneConfig.WINDOW_COLOR);
            g.fill(window);
            g.setColor(SceneConfig.OUTLINE_COLOR);
            g.draw(window);
        }

        // Линия стабилизатора
        g.drawLine(-96, 0, -68, 0);

        g.dispose();
    }
}