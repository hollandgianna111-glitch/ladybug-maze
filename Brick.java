import java.awt.*;
import java.util.*;
import java.awt.event.*;
import javax.swing.*;

/*
 *	Complete the Brick class.
 */

public class Brick extends Canvas
{
	//these are instance variables
	private int x, y, w, h;

	public Brick()
	{
		x=200;
		y=200;
		w=100;
		h=100;
	}
	
	public Brick( int ex, int wy, int wd, int ht)
	{
		x=ex;
		y=wy;
		w=wd;
		h=ht;
	}
	
	//Brick and any class extending Brick 
	//will inherit these complete methods
	public int getX( ){ return x; }
	public void setX( int ex ){ x = ex; }
	public int getY( ){ return y; }
	public void setY( int wy ){ y = wy; }
	public int getW(){ return w; }
	public int getH(){ return h; }
	
	//write the code to see if this Brick 
	//intersects with the other Brick
	public boolean intersects( Brick other )
	{
		return new Rectangle(x, y, w, h).intersects(new Rectangle(other.getX(), other.getY(), other.getW(),  other.getH()));
	}

	//code to draw the Brick will go here
	public void paint( Graphics window )
	{
		window.drawString("Brick Class ", 50, 150 );

		//Draw the Brick with graphics methods
		//or use an Image
		window.setColor(new Color(230, 170, 230));
		window.fillRect( getX(), getY(), getW(), getH());
		
		//PICK ONE -  YOU CANNOT DO BOTH!!!!
		

		window.setColor(Color.BLACK);
		window.drawRect(getX(), getY(), getW(), getH());

		//Find an Image for the Brick.
		/*
		Graphics2D g2 = (Graphics2D) window;
		Image img1 = Toolkit.getDefaultToolkit().getImage("brick.png"); //use .gif or .png, you can choose the image
		g2.drawImage(img1, getX(), getY(), getW(), getH(), this);
		*/
	}
}