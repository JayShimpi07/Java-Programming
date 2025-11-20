import java.applet.Applet;
import java.awt.Graphics;
public class DrawRoundRectangle extends Applet
{
	public void paint(Graphics g)
	{
		g.drawRoundRect(50,50,250,150,80,80);

	}
}