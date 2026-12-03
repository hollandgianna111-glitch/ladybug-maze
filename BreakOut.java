import java.awt.*;
import java.util.*;
import java.util.ArrayList;
import java.awt.event.*;
import javax.swing.*;

class BreakOut extends JPanel implements Runnable, KeyListener
{
	private boolean[] keys; // this stores booleans for when a key is pressed or not.

	//NOTE - DO ALL of STEP 1 FIRST!
	//PADDLE MUST WORK COMPLETELY
	//step 1
	// define a Paddle
	private Paddle ladybug;
	
	
	//NOTE : CCOMPLETE ALL of STEP 2 AFTER the PADDLE works
	//step 2
	// define a Ball



	//NOTE : CCOMPLETE ALL of STEP 3 AFTER the PADDLE and BALL BOTH WORK
	//step 3
	// define an ArrayList of Brick
	private ArrayList<Enemy> enemies;
	private int frameCount=0;
	private int nextRelease=0;
	private boolean gameOver=false;

	public BreakOut() // create all instance in here
	{

		keys=new boolean[5];
		//Step 1
		//initialize the Paddle
		//put the paddle close to the bottom of the screen.
		ladybug=new Paddle(410, 320, 30, 30, 10);

		//Step 2
		//initialize the Ball
		//start the bal in the middle of the screen

		//Step 3
		//make an ArrayList of Bricks

		//Step 3
		//use loops to add Bricks to your ArrayList< Brick >
		// 	each brick will need to have different x & y coordinates, but same width and height
		// 	the x & y coordinates should be based on the width and height you choose
		resetGame();

		//DO NOT TOUCH these 3 lines
		addKeyListener( this );   	
		setFocusable( true );		
		new Thread(this).start();	
	}

	public void resetGame(){
		ladybug=new Paddle(380, 520, 40, 40, 10);
		enemies=new ArrayList<Enemy>();
		Color[] colors={Color.RED, Color.GREEN, Color.CYAN, Color.ORANGE};
		for(int i=0; i<4; i++){
			int x=362+(i%2)*40;
			int y=262+(i/2)*40;
			enemies.add(new Enemy(x, y, 36, 36, 2, colors[i]));
		}
		frameCount=0;
		nextRelease=0;
		gameOver=false;
	}

	// all drawing and game logic goes here
	public void paint( Graphics window )
	{
		// makes the background white
		window.setColor(Color.BLACK);
		window.fillRect(0, 0, 800, 600);

			
		// draws a black box around the outside
		window.setColor(Color.BLACK); 
		window.drawRect( 0,0, 800, 600); 

		window.setColor(Color.BLUE); 

		// space is pressed
		if(keys[0]) 
		{
			//what do you do here?
			if(gameOver) resetGame();
			keys[0]=false;
		}
		//step 1 - draw a Paddle

		//step 2 - draw a Ball
		

		//step 3 -draw the bricks
		window.setColor(Color.WHITE);
		window.drawRect(360, 260, 80, 80);
		frameCount++;
		if(frameCount%500==0 && nextRelease<enemies.size()){
			enemies.get(nextRelease).release();
			nextRelease++;
		}
		for(Enemy insect:enemies){
			if(!gameOver) insect.move(ladybug);
			insect.paint(window);
			if(insect.isReleased()&&insect.intersects(ladybug)) gameOver=true;
		}
		if(gameOver){
			window.setColor(Color.WHITE);
			window.drawString("game over - press space", 370, 300);
		}

		if(keys[1]){
			ladybug.moveLeft();
			keys[1]=false;
		}

		if(keys[2]){
			ladybug.moveRight();
			keys[2]=false;
		}

		if(keys[3]){
			ladybug.moveUp();
			keys[3]=false;
		}

		if(keys[4]){
			ladybug.moveDown();
			keys[4]=false;
		}
		ladybug.paint(window);

		//step 4 - GAME LOGIC
		//add logic to see if the ball hits the paddle
		//add logic to see if the ball hits the bricks
	}	

	// only edit if you would like to add more key functions
	public void keyPressed(KeyEvent e)
	{
		if( e.getKeyCode()  == KeyEvent.VK_SPACE )
		{
			keys[0]=true;
		}
		
		if( e.getKeyCode()  == KeyEvent.VK_LEFT )
		{
			keys[1]=true;
		}
		
		if( e.getKeyCode()  == KeyEvent.VK_RIGHT )
		{
			keys[2]=true;
		}

		if(e.getKeyCode()==KeyEvent.VK_UP) keys[3]=true;

		if(e.getKeyCode()==KeyEvent.VK_DOWN) keys[4]=true;
	}

	// do not edit anything from this point on!!!
	public void keyTyped(KeyEvent e)
	{
		keyPressed( e );			
	}	
			
	public void keyReleased(KeyEvent e)	{ 	}
	
	public void run()
	{
		try
		{
			while( true )
			{	
			   Thread.sleep( 10 );
			   repaint();
			}
		}
		catch( Exception e )
		{			
		}
	}
}