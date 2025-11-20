import java.applet.Applet;
import java.awt.Graphics;
public class FillArc extends Applet
{
	public void paint(Graphics g)
	{
		g.fillArc(50,50,150,150,90,90);
		g.fillArc(150,150,250,250,180,180);
		g.fillArc(500,250,350,350,90,360);
	}
}