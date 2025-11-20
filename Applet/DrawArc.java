import java.applet.Applet;
import java.awt.Graphics;
public class DrawArc extends Applet
{
	public void paint(Graphics g)
	{
		g.drawArc(50,50,150,150,90,90);
		g.drawArc(150,150,250,250,180,180);
		g.drawArc(500,250,350,350,90,360);
	}
}