import java.applet.Applet;
import java.awt.Graphics;
public class MyApplet1 extends Applet
{
	public void paint (Graphics g)
	{
		int y=50;
		for(int i=1;i<=10;i++)
		{
			g.drawString("Hello World",150,y);
			y=y+20;
		}
	}
}

