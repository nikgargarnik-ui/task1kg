package config;

import java.awt.Color;

public final class SceneConfig {
    public static final int WIDTH = 800;
    public static final int HEIGHT = 500;
    public static final String WINDOW_TITLE = "Airplane Animation";

    public static final int TIMER_DELAY_MS = 16;
    public static final double PLANE_SPEED_PX_PER_TICK = 2.5;
    public static final double WAVE_AMPLITUDE_PX = 12.0;
    public static final double WAVE_FREQUENCY = 0.015;

    public static final Color SKY_TOP = new Color(115, 195, 245);
    public static final Color SKY_BOTTOM = new Color(220, 244, 255);
    public static final Color SUN_COLOR = new Color(255, 224, 102);
    public static final Color CLOUD_COLOR = new Color(255, 255, 255);
    public static final Color OUTLINE_COLOR = new Color(35, 45, 60);

    public static final Color FUSELAGE_COLOR = new Color(245, 248, 252);
    public static final Color STRIPE_COLOR = new Color(38, 115, 195);
    public static final Color WING_COLOR = new Color(210, 222, 235);
    public static final Color WINDOW_COLOR = new Color(75, 165, 235);

    private SceneConfig() {
    }
}