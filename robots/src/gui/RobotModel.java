package gui;

import java.util.Observable;
import java.awt.Point;
import java.util.Timer;
import java.util.TimerTask;

public class RobotModel extends Observable {
    private final Timer m_timer = new Timer("robot model updater", true);

    private volatile double m_robotPositionX = 100;
    private volatile double m_robotPositionY = 100;
    private volatile double m_robotDirection = 0;
    private volatile int m_targetPositionX = 150;
    private volatile int m_targetPositionY = 100;

    private static final double maxVelocity = 0.1;
    private static final double maxAngularVelocity = 0.001;

    public RobotModel()
    {
        m_timer.schedule(new TimerTask()
        {
            @Override
            public void run()
            {
                onModelUpdateEvent();
            }
        }, 0, 10);
    }

    public void setTargetPosition(Point p)
    {
        m_targetPositionX = p.x;
        m_targetPositionY = p.y;
        setChanged();
        notifyObservers();
    }

    public double getRobotPositionX(){ return m_robotPositionX;}
    public double getRobotPositionY() { return m_robotPositionY;}
    public double getRobotDirection() { return m_robotDirection;}
    public int getTargetPositionX() { return m_targetPositionX;}
    public int getTargetPositionY() { return m_targetPositionY;}

    protected void onModelUpdateEvent()
    {
        double distance = distance(m_targetPositionX, m_targetPositionY, m_robotPositionX, m_robotPositionY);
        if (distance < 0.5)
        {
            setChanged();
            notifyObservers();
            return;
        }

        double angleToTarget = angleTo(m_robotPositionX, m_robotPositionY, m_targetPositionX, m_targetPositionY);
        double angleDiff = angleToTarget - m_robotDirection;
        while (angleDiff <= -Math.PI) angleDiff += 2 * Math.PI;
        while (angleDiff > Math.PI) angleDiff -= 2 * Math.PI;

        double angularVelocity = 0;
        double velocity = 0;

        if (Math.abs(angleDiff) > 0.05)
        {
            if (angleDiff > 0)
            {
                angularVelocity = maxAngularVelocity;
            }
            else
            {
                angularVelocity = -maxAngularVelocity;
            }
            velocity = 0;
        }
        else
        {
            angularVelocity = 0;
            velocity = maxVelocity;
        }
        moveRobot(velocity, angularVelocity, 10);
        setChanged();
        notifyObservers();
    }

    private void moveRobot(double velocity, double angularVelocity, double duration)
    {
        velocity = applyLimits(velocity, 0, maxVelocity);
        angularVelocity = applyLimits(angularVelocity, -maxAngularVelocity, maxAngularVelocity);
        double newX, newY;
        double currentDirection = m_robotDirection;
        if (Math.abs(angularVelocity) < 1e-9)
        {
            newX = m_robotPositionX + velocity * duration * Math.cos(currentDirection);
            newY = m_robotPositionY + velocity * duration * Math.sin(currentDirection);
        }
        else
        {
            double radius = velocity / angularVelocity;
            double centerOffsetX = m_robotPositionX - radius * Math.sin(currentDirection);
            double centerOffsetY = m_robotPositionY + radius * Math.cos(currentDirection);
            double newDirection = currentDirection + angularVelocity * duration;
            newX = centerOffsetX + radius * Math.sin(newDirection);
            newY = centerOffsetY - radius * Math.cos(newDirection);
        }

        m_robotPositionX = newX;
        m_robotPositionY = newY;
        m_robotDirection = asNormalizedRadians(currentDirection + angularVelocity * duration);
    }

    private static double distance(double x1, double y1, double x2, double y2)
    {
        return Math.sqrt(Math.pow(x1 - x2, 2) + Math.pow(y1 - y2, 2));
    }

    private static double angleTo(double fromX, double fromY, double toX, double toY)
    {
        return asNormalizedRadians(Math.atan2(toY - fromY, toX - fromX));
    }

    private static double asNormalizedRadians(double angle)
    {
        while (angle < 0)
        {
            angle += 2 * Math.PI;
        }
        while (angle >= 2 * Math.PI)
        {
            angle -= 2 * Math.PI;
        }
        return angle;
    }

    private static double applyLimits(double value, double min, double max)
    {
        return Math.max(min, Math.min(max, value));
    }
}
