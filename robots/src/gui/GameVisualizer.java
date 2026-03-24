package gui;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.AffineTransform;
import java.util.Observable;
import java.util.Observer;
import java.util.Timer;
import java.util.TimerTask;

import javax.swing.JPanel;

public class GameVisualizer extends JPanel implements Observer
{
    private final Timer m_redrawTimer = new Timer("redraw timer", true);

    private RobotModel m_robotModel;

    public GameVisualizer(RobotModel robotModel)
    {
        this.m_robotModel = robotModel;
        this.m_robotModel.addObserver(this);

        m_redrawTimer.schedule(new TimerTask()
        {
            @Override
            public void run()
            {
                onRedrawEvent();
            }
        }, 0, 50);

        addMouseListener(new MouseAdapter()
        {
            @Override
            public void mouseClicked(MouseEvent e)
            {
                m_robotModel.setTargetPosition(e.getPoint());
            }
        });
    }

    protected void onRedrawEvent()
    {
        EventQueue.invokeLater(this::repaint);
    }

    @Override
    protected void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D)g;

        double robotX = m_robotModel.getRobotPositionX();
        double robotY = m_robotModel.getRobotPositionY();
        double robotDirection = m_robotModel.getRobotDirection();

        int targetX = m_robotModel.getTargetPositionX();
        int targetY = m_robotModel.getTargetPositionY();

        drawTarget(g2d, targetX, targetY);
        drawRobot(g2d, round(robotX), round(robotY), robotDirection);
    }

    private static int round(double value)
    {
        return (int)(value + 0.5);
    }

    private static void fillOval(Graphics g, int centerX, int centerY, int diam1, int diam2)
    {
        g.fillOval(centerX - diam1/2, centerY - diam2/2, diam1, diam2);
    }

    private static void drawOval(Graphics g, int centerX, int centerY, int diam1, int diam2)
    {
        g.drawOval(centerX - diam1/2, centerY - diam2/2, diam1, diam2);
    }

    private void drawRobot(Graphics2D g, int x, int y, double direction)
    {
        AffineTransform oldTransform = g.getTransform();

        g.translate(x, y);
        g.rotate(direction);

        g.setColor(Color.MAGENTA);
        fillOval(g, 0, 0, 30, 10);
        g.setColor(Color.BLACK);
        drawOval(g, 0, 0, 30, 10);

        g.setColor(Color.WHITE);
        fillOval(g, 10, 0, 5, 5);
        g.setColor(Color.BLACK);
        drawOval(g, 10, 0, 5, 5);

        g.setTransform(oldTransform);
    }

    private void drawTarget(Graphics2D g, int x, int y)
    {
        g.setColor(Color.GREEN);
        fillOval(g, x, y, 5, 5);
        g.setColor(Color.BLACK);
        drawOval(g, x, y, 5, 5);
    }

    @Override
    public void update(Observable o, Object arg) {
        EventQueue.invokeLater(this::repaint);
    }
}
