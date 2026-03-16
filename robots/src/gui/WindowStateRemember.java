package gui;

import javax.swing.JInternalFrame;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Map;

public interface WindowStateRemember {
    default void saveCondition(JInternalFrame jFrame, DataOutputStream dos) throws IOException
    {
        WindowParameters parameters = new WindowParameters();
        if (!jFrame.isIcon())
        {
            parameters.setM_x(jFrame.getX());
            parameters.setM_y(jFrame.getY());
            parameters.setM_width(jFrame.getWidth());
            parameters.setM_height(jFrame.getHeight());
            parameters.setIconFalse();
        }
        dos.writeUTF(jFrame.getClass().getName());
        parameters.saveData(dos);
    }
    default void restoreCondition(JInternalFrame jFrame, Map<String, WindowParameters> restoredWindows)
    {
        WindowParameters parameters = restoredWindows.get(jFrame.getClass().getName());
        if (parameters != null)
        {
            if (!parameters.getM_isIcon())
            {
                jFrame.setBounds(parameters.getBounds());
            }
            else
            {
                try
                {
                    jFrame.setIcon(true);
                }
                catch (java.beans.PropertyVetoException e)
                {
                    e.printStackTrace();
                }
            }
        }
    }
}