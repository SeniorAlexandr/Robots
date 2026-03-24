package gui;

import java.awt.BorderLayout;
import java.util.Observable;
import java.util.Observer;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.BoxLayout;

public class RobotCoordinatesWindow extends JInternalFrame implements Observer, WindowStateRemember
{
    private final RobotModel m_robotModel;
    private JLabel xCoordLabel;
    private JLabel yCoordLabel;
    private JLabel directionLabel;
    private JLabel targetXLabel;
    private JLabel targetYLabel;

    public RobotCoordinatesWindow(RobotModel robotModel)
    {
        super("Координаты робота", true, true, true, true);
        this.m_robotModel = robotModel;
        this.m_robotModel.addObserver(this);
        JPanel mainPanel = new JPanel(new BorderLayout());
        JPanel labelsPanel = new JPanel();
        labelsPanel.setLayout(new BoxLayout(labelsPanel, BoxLayout.Y_AXIS));
        xCoordLabel = new JLabel();
        yCoordLabel = new JLabel();
        directionLabel = new JLabel();
        targetXLabel = new JLabel();
        targetYLabel = new JLabel();
        labelsPanel.add(xCoordLabel);
        labelsPanel.add(yCoordLabel);
        labelsPanel.add(directionLabel);
        labelsPanel.add(targetXLabel);
        labelsPanel.add(targetYLabel);
        mainPanel.add(labelsPanel, BorderLayout.CENTER);
        add(mainPanel);
        pack();
        updateLabels();
    }

    private void updateLabels() {
        xCoordLabel.setText(String.format("X: %.2f", m_robotModel.getRobotPositionX()));
        yCoordLabel.setText(String.format("Y: %.2f", m_robotModel.getRobotPositionY()));
        directionLabel.setText(String.format("Направление: %.2f°", Math.toDegrees(m_robotModel.getRobotDirection())));
        targetXLabel.setText(String.format("Цель X: %d", m_robotModel.getTargetPositionX()));
        targetYLabel.setText(String.format("Цель Y: %d", m_robotModel.getTargetPositionY()));
    }

    @Override
    public void update(Observable o, Object arg) {
        SwingUtilities.invokeLater(this::updateLabels);
    }
}
