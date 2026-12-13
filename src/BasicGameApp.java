//Basic Game Application
//Version 2
// Basic Object, Image, Movement
// Astronaut moves to the right.
// Threaded

//K. Chun 8/2018

//*******************************************************************************
//Import Section
//Add Java libraries needed for the game
//import java.awt.Canvas;

//Graphics Libraries
import java.awt.Graphics2D;
import java.awt.image.BufferStrategy;
import java.awt.*;
import javax.swing.*;


//*******************************************************************************
// Class Definition Section

public class BasicGameApp implements Runnable {

   //Variable Definition Section
   //Declare the variables used in the program 
   //You can set their initial values too
   
   //Sets the width and height of the program window
   int WIDTH = 1000;
	final int HEIGHT = 700;

	//Declare the variables needed for the graphics
	public JFrame frame;
	public Canvas canvas;
   	public JPanel panel;




	public BufferStrategy bufferStrategy;
	public Image purplepic;
	public Image pinkpic;
	public Image orangepic;
	public Image swordpic;
	public Image BackgroundPic;

   //Declare the objects used in the program
   //These are things that are made up of more than one variable type
   	private Purplemonster purple;
	private Pinkmonster pink;
	private Orangemonster orange;
	private Sword sword;

	private int purplehits= 0;
	private int pinkhits= 0;
	private int orangehits= 0;

	private boolean purplePinkCrashing = false;
	private boolean purpleOrangeCrashing = false;
	private boolean pinkOrangeCrashing = false;

	private boolean swordPurpleCrashing = false;
	private boolean swordPinkCrashing = false;
	private boolean swordOrangeCrashing = false;

   // Main method definition
   // This is the code that runs first and automatically
	public static void main(String[] args) {
		BasicGameApp ex = new BasicGameApp();   //creates a new instance of the game
		new Thread(ex).start();                 //creates a threads & starts up the code in the run( ) method  
	}


   // Constructor Method
   // This has the same name as the class
   // This section is the setup portion of the program
   // Initialize your variables and construct your program objects here.
	public BasicGameApp() {
      
      setUpGraphics();
	  //backgroundpic
		BackgroundPic = Toolkit.getDefaultToolkit().getImage("Backgroundpic.png");
       
      //variable and objects
      //create (construct) the objects needed for the game and load up
		purplepic = Toolkit.getDefaultToolkit().getImage("Purplemonster.png"); //load the picture
		purple = new Purplemonster((int)(Math.random()*(WIDTH-100)),(int)(Math.random()*(HEIGHT-100)));

		pinkpic = Toolkit.getDefaultToolkit().getImage("Pinkmonster.png");
		pink =new Pinkmonster((int)(Math.random()*(WIDTH-100)),(int)(Math.random()*(HEIGHT-100)));

		orangepic = Toolkit.getDefaultToolkit().getImage("Orangemonster.png");
		orange =new Orangemonster((int)(Math.random()*(WIDTH-100)),(int)(Math.random()*(HEIGHT-100)));

		swordpic = Toolkit.getDefaultToolkit().getImage("sword.png");
		sword = new Sword(0,0);


		//make position random
		purple.dy= (int)(Math.random()*10)+1;
		pink.dx = (int)(Math.random()*10)+1;
		orange.dy = (int)(Math.random()*10)+1;


	}// BasicGameApp()

   
//*******************************************************************************
//User Method Section
//
// put your code to do things here.

   // main thread
   // this is the code that plays the game after you set things up
	public void run() {

      //for the moment we will loop things forever.
		while (true) {

         moveThings();  //move all the game objects
         render();  // paint the graphics
         pause(20); // sleep for 10 ms
		}
	}


	public void moveThings()
	{
      //calls the move( ) code in the objects
		sword.move();
		if(purple.isAlive==true) {
			purple.move();
		}

		if(pink.isAlive==true) {
			pink.move();
		}

		if(orange.isAlive==true) {
			orange.move();
		}

		crashing();
		swordhit();
		pinkOrangeSpeedUp();

	}

	public void crashing(){

		//purple and pink
		if (purple.hitBox.intersects(pink.hitBox) && purple.isCrashing==false && pink.isAlive==true&& purple.isAlive) { //when they are intersecting
			if (!purplePinkCrashing) {
				purple.dx = -purple.dx;
				purple.dy = -purple.dy;
				pink.dx = -pink.dx;
				pink.dy = -pink.dy;

				pinkhits++;
				purplehits++;

				if (purplehits >= 3) {
					purple.isAlive = false;
				}

				if (pinkhits >= 3) {
					pink.isAlive = false;
				}
				purplePinkCrashing = true;
			}
		}else {
			purplePinkCrashing = false;
		}

		//purple and orange
		if (purple.hitBox.intersects(orange.hitBox) && purple.isCrashing==false && orange.isAlive==true && purple.isAlive) {
		if (!purpleOrangeCrashing){
			purple.dx = -purple.dx;
			purple.dy = -purple.dy;
			orange.dx = -orange.dx;
			orange.dy = -orange.dy;

			purplehits++;
			orangehits++;

			if (purplehits >= 3) {
				purple.isAlive = false;
			}

			if (orangehits >= 3) {
				orange.isAlive = false;
			}
			purpleOrangeCrashing = true;
		}
		}else {
			purpleOrangeCrashing = false;
		}
	}

	public void swordhit(){
		//sword and purple
		if (purple.hitBox.intersects(sword.hitBox) && purple.isCrashing==false && sword.isAlive==true && purple.isAlive==true) { //when they are intersecting
			if (!swordPurpleCrashing) {
				purple.xpos = (int)(Math.random()*(WIDTH - purple.width));
				purple.ypos = (int)(Math.random()*(HEIGHT - purple.height));

				swordPurpleCrashing = true;
			}
		}else {
			swordPurpleCrashing = false;
		}

		//sword and pink
		if (pink.hitBox.intersects(sword.hitBox) && pink.isCrashing==false && sword.isAlive==true && pink.isAlive==true) { //when they are intersecting
			if (!swordPinkCrashing) {
				pink.xpos = (int)(Math.random()*(WIDTH - pink.width));
				pink.ypos = (int)(Math.random()*(HEIGHT - pink.height));

				swordPinkCrashing = true;
			}
		}else {
			swordPinkCrashing = false;
		}

		//sword and orange
		if (orange.hitBox.intersects(sword.hitBox) && orange.isCrashing==false && sword.isAlive==true && orange.isAlive==true) { //when they are intersecting
			if (!swordOrangeCrashing) {
				orange.xpos = (int)(Math.random()*(WIDTH - orange.width));
				orange.ypos = (int)(Math.random()*(HEIGHT - orange.height));

				swordOrangeCrashing = true;
			}
		}else {
			swordOrangeCrashing = false;
		}


	}

	public void pinkOrangeSpeedUp(){
		if (pink.hitBox.intersects(orange.hitBox) && pink.isCrashing==false && orange.isAlive==true && pink.isAlive) {
			if (!pinkOrangeCrashing){
				pink.dx = -pink.dx*2;
				pink.dy = -pink.dy*2;
				orange.dx = -orange.dx*2;
				orange.dy = -orange.dy*2;

				pinkhits++;
				orangehits++;


				//cap it at 20
				if(pink.dx>20) pink.dx=20;
				if(pink.dx<-20) pink.dx=-20;
				if(pink.dy>20) pink.dy=20;
				if(pink.dy<-20) pink.dy=-20;

				if(orange.dx>20) orange.dx=20;
				if(orange.dx<-20) orange.dx=-20;
				if(orange.dy>20) orange.dy=20;
				if(orange.dy<-20) orange.dy=-20;

				if (orangehits >= 3) {
					orange.isAlive = false;
				}

				if (pinkhits >= 3) {
					pink.isAlive = false;
				}

				pinkOrangeCrashing = true;
			}
		}else {
			pinkOrangeCrashing = false;
		}
	}

   //Pauses or sleeps the computer for the amount specified in milliseconds
   public void pause(int time ){
   		//sleep
			try {
				Thread.sleep(time);
			} catch (InterruptedException e) {

			}
   }

   //Graphics setup method
   private void setUpGraphics() {
      frame = new JFrame("Application Template");   //Create the program window or frame.  Names it.
   
      panel = (JPanel) frame.getContentPane();  //sets up a JPanel which is what goes in the frame
      panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));  //sizes the JPanel
      panel.setLayout(null);   //set the layout

	   // creates a canvas which is a blank rectangular area of the screen onto which the application can draw
      // and trap input events (Mouse and Keyboard events)
      canvas = new Canvas();  
      canvas.setBounds(0, 0, WIDTH, HEIGHT);
      canvas.setIgnoreRepaint(true);
   
      panel.add(canvas);  // adds the canvas to the panel.
   
      // frame operations
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //makes the frame close and exit nicely
      frame.pack();  //adjusts the frame and its contents so the sizes are at their default or larger
      frame.setResizable(false);   //makes it so the frame cannot be resized
      frame.setVisible(true);      //IMPORTANT!!!  if the frame is not set to visible it will not appear on the screen!
      
      // sets up things so the screen displays images nicely.
      canvas.createBufferStrategy(2);
      bufferStrategy = canvas.getBufferStrategy();
      canvas.requestFocus();
      System.out.println("DONE graphic setup");
   
   }


	//paints things on the screen using bufferStrategy
	private void render() {
		Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();
		g.clearRect(0, 0, WIDTH, HEIGHT);

		//image of background
		g.drawImage(BackgroundPic, 0, 0, WIDTH, HEIGHT, null);
		g.drawImage(swordpic, sword.xpos, sword.ypos, sword.width, sword.height, null);

      //draw the image of the astronaut
		if(purple.isAlive) {
			g.drawImage(purplepic, purple.xpos, purple.ypos, purple.width, purple.height, null);
		}

		if(pink.isAlive) {
			g.drawImage(pinkpic, pink.xpos, pink.ypos, pink.width, pink.height, null);
		}

		if(orange.isAlive){
		g.drawImage(orangepic, orange.xpos, orange.ypos, orange.width, orange.height, null);
		}

		g.dispose();

		bufferStrategy.show();
	}
}