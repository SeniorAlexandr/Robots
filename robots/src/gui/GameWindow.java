package gui;

import java.awt.BorderLayout;

import javax.swing.JInternalFrame;
import javax.swing.JPanel;

public class GameWindow extends JInternalFrame implements WindowStateRemember
{
    private final GameVisualizer m_visualizer;
    public final RobotModel m_robotModel;

    public GameWindow()
    {
        super("Игровое поле", true, true, true, true);
        this.m_robotModel = new RobotModel();
        this.m_visualizer = new GameVisualizer(m_robotModel);
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(m_visualizer, BorderLayout.CENTER);
        getContentPane().add(panel);
        pack();
    }
}
