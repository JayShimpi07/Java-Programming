import java.applet.Applet;
import java.awt.Graphics;
public class FillOval extends Applet
{
	public void paint(Graphics g)
	{
		g.fillOval(50,50,200,200);
		g.fillOval(300,300,250,150);
	}
}