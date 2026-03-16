package gui;

import java.awt.Rectangle;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public class WindowParameters {
    private boolean m_isIcon;
    private int m_height;
    private int m_width;
    private int m_x;
    private int m_y;

    public WindowParameters()
    {
        m_isIcon = true;
        m_x = m_y = m_width = m_height = 0;
    }
    
    public WindowParameters(DataInputStream dis) throws IOException
    {
        m_isIcon = dis.readBoolean();
        if (!m_isIcon)
        {
            m_x = dis.readInt();
            m_y = dis.readInt();
            m_width = dis.readInt();
            m_height = dis.readInt();
        }
    }

    public void setM_x(int x)
    {
        if (x < 0)
            return;
        m_x = x;
    }

    public void setM_y(int y)
    {
        if (y < 0)
            return;
        m_y = y;
    }

    public void setM_width(int width)
    {
        if (width < 0)
            return;
        m_width = width;
    }

    public void setM_height(int height)
    {
        if (height < 0)
            return;
        m_height = height;
    }

    public void setIconFalse()
    {
        m_isIcon = false;
    }

    public Rectangle getBounds()
    {
        return new Rectangle(m_x, m_y, m_width, m_height);
    }

    public boolean getM_isIcon()
    {
        return m_isIcon;
    }

    public void saveData(DataOutputStream dos) throws IOException
    {
        dos.writeBoolean(m_isIcon);
        if (!m_isIcon)
        {
            dos.writeInt(m_x);
            dos.writeInt(m_y);
            dos.writeInt(m_width);
            dos.writeInt(m_height);
        }
    }
}
