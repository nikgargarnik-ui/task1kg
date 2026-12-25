package ui;

import config.SceneConfig;
import javax.swing.JFrame;

public class MainFrame extends JFrame {
    public MainFrame() {
        setTitle(SceneConfig.WINDOW_TITLE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        DrawingPanel panel = new DrawingPanel();
        setContentPane(panel);
        pack();
        setLocationRelativeTo(null);
    }
}