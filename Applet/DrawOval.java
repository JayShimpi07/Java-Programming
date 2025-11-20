import java.applet.Applet;
import java.awt.Graphics;
public class DrawOval extends Applet
{
	public void paint(Graphics g)
	{
		g.drawOval(50,50,200,200);
		g.drawOval(300,300,250,150);
	}
}