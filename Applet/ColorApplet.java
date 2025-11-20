import java.applet.*;
import java.awt.*;
public class ColorApplet extends Applet
{
	public void paint (Graphics g)
	{
		g.setColor(new Color(255,0,0));
		g.drawString("Color Demonstration ",50,30);
		g.drawLine(50,50,300,50);
		g.fillRect(50,60,100,100);

		g.setColor(Color.PINK);
		g.fillOval(50,180,100,100);
	}
}