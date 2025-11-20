/* <APPLET CODE="MyApplet.class" WIDTH=400 HEIGHT=400>
	</APPLET>
*/

import java.applet.Applet;
import java.awt.Graphics;

public class MyApplet extends Applet
{
	public void paint (Graphics g)
	{
		g.drawString("Welcome to the World of Applet",50,100);

	}
}