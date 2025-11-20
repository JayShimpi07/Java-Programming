import java.applet.*;
import java.awt.*;
public class FontApplet extends Applet
{
	public void paint (Graphics g)
	{
		 g.setColor(new Color(255,0,0));

		 g.setFont(new Font ("Arial",Font.PLAIN,30));
		 g.drawString("Font Demonstration ",50,50);

		 g.setFont(new Font ("Arial",Font.BOLD,30));
		 g.drawString("Font Demonstration ",50,100);

		 g.setFont(new Font ("Arial",Font.ITALIC,30));
		 g.drawString("Font Demonstration ",50,150);

		 g.setFont(new Font ("Arial",Font.BOLD+Font.ITALIC,30));
		 g.drawString("Font Demonstration ",50,200);

	}
}