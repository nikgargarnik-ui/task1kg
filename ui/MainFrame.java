package ui;

import javax.swing.JFrame;

public class MainFrame extends JFrame {
    public MainFrame() {
        setTitle("Airplane Animation");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        DrawingPanel panel = new DrawingPanel();
        setContentPane(panel);
        pack();
        setLocationRelativeTo(null);
    }
}