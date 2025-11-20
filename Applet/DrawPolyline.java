import java.applet.Applet;
import java.awt.Graphics;
public class DrawPolyline extends Applet
{
	public void paint (Graphics g)
	{
		int x [] = {100,200,250,200,100,50};
		int y [] = {50,50,150,250,250,150};
		g.drawPolyline(x,y,6);
	}
}