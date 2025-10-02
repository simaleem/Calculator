import javax.swing.*;
import java.awt.*;

public class CalculatorPanel extends JPanel
{
    Color c = Color.WHITE;

    public CalculatorPanel(int w, int h)
    {
        setSize(w,h);
    }

    public void paint(Graphics g)
    {
        g.setColor(c);
        g.fillRect(0,0,getWidth(),getHeight());
        g.setColor(Color.BLACK);
        g.drawRect(20,30,460,50);
    }

    public void setColor(Color c)
    {
        this.c=c;
    }
}