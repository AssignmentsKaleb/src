import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage; 
import java.awt.event.*;
import java.util.ArrayList;
 

public class Game extends JPanel  implements Runnable, KeyListener, MouseListener, MouseMotionListener{
	
	
	private BufferedImage back;
	private int key,timer, counter, score, lives;
	private char screen;

	private ArrayList<Character> displayChars;
	private ArrayList <Knife> KnivesPositions;
	private ArrayList <Magic> MagicPositions;
	private ArrayList <Healing> HealingPositions;
	private ImageIcon BackgroundH;
	


	public Game() {
		
		//This is the music
		Player p = new Player();
		p.playmusic("track02.wav"); 
		
		this.addMouseListener(this);
		this.addMouseMotionListener(this);
		new Thread(this).start();
		
		 BackgroundH = new ImageIcon("BackgroundH.png");
		
		screen = 'S';
		screen = 'G';
		screen = 'W';
		screen = '2';
		screen = '3';
		screen = '4';
	
		
		counter = 0;
		score = 0;
		lives = 3;
		displayChars = new ArrayList<Character>();



		
		
	}
	
	  public void run()
	   {
	   	try
	   	{
	   		while(true)
	   		{
	   		   Thread.currentThread().sleep(5);
	            repaint();
	         }
	      }catch(Exception e)
	      {
	      }
	  	}

		public void screen(Graphics g2d){
			
			switch(screen){

			
				
				case 'S':
					g2d.drawImage(BackgroundH.getImage(), 0, 0, getWidth(), getHeight(), this);
					g2d.setFont(new Font("Arial", Font.BOLD, 30));
					g2d.setColor(Color.RED);
					g2d.drawString("Once Upon Fantasy ", getWidth()/2-150, getHeight() / 2 - 50);
					g2d.drawString("Enter To Begin", getWidth()/2-100, getHeight() / 2);
					break;

					


					case 'G':
						g2d.drawImage(BackgroundH.getImage(), 0,0, getWidth(), getHeight(), this);
                        counter++;
						getHealingPositions(g2d);
						getMagicPositions(g2d);
						getKnifePositions(g2d);

			            drawCharacter(g2d);
						drawMagic(g2d);
						drawKnife(g2d);
						drawHealing(g2d);

						checkCollisions();

						g2d.setColor(Color.RED);
						g2d.setFont(new Font("Arial", Font.BOLD, 24));
						g2d.drawString("Score: " + score, 10, 30);
						g2d.drawString("Lives: " + lives, 10, 60);
						break;

						case 'W':
							g2d.drawImage(BackgroundH.getImage(), 0,0, getWidth(), getHeight(), this);
							g2d.setFont(new Font("Arial", Font.BOLD, 30));
							g2d.setColor(Color.RED);
							g2d.drawString("You Win(1/4)", getWidth()/2-100, getHeight() / 2 - 100);
							g2d.drawString("Score: " + score, getWidth()/2-100, getHeight() / 2);
							break;

							case '2':
								g2d.drawImage(BackgroundH.getImage(), 0,0, getWidth(), getHeight(), this);
								g2d.setFont(new Font("Arial", Font.BOLD, 30));
								g2d.setColor(Color.RED);
								g2d.drawString("You Win(2/4)", getWidth()/2-100, getHeight() / 2 - 100);
								g2d.drawString("Score: " + score, getWidth()/2-100, getHeight() / 2);
								break;

								case '3':
									g2d.drawImage(BackgroundH.getImage(), 0,0, getWidth(), getHeight(), this);
									g2d.setFont(new Font("Arial", Font.BOLD, 30));
									g2d.setColor(Color.RED);
									g2d.drawString("You Win(3/4)", getWidth()/2-100, getHeight() / 2 - 100);
									g2d.drawString("Score: " + score, getWidth()/2-100, getHeight() / 2);
									break;

									case '4':
										g2d.drawImage(BackgroundH.getImage(), 0,0, getWidth(), getHeight(), this);
										g2d.setFont(new Font("Arial", Font.BOLD, 30));
										g2d.setColor(Color.RED);
										g2d.drawString("You Win(4/4)", getWidth()/2-100, getHeight() / 2 - 100);
										g2d.drawString("Score: " + score, getWidth()/2-100, getHeight() / 2);
										break;

						
			}

			}
			private void drawCharacter(Graphics g2d) {
			  
				for (Character c : displayChars) {
					g2d.drawImage(c.getPic().getImage(), c.getX(), c.getY(), c.getWidth(), c.getHeight(), null);
				}
			}

		

			public void paint(Graphics g) {
		Graphics2D twoDgraph = (Graphics2D) g;

		if (back == null) {
			back = (BufferedImage) createImage(getWidth(), getHeight());
		}

		if (HealingPositions == null) {
			HealingPositions = new ArrayList<Healing>();
		}
		if (MagicPositions == null) {
			MagicPositions = new ArrayList<Magic>();
		}

		Graphics g2d = back.createGraphics();
		g2d.clearRect(0, 0, getSize().width, getSize().height);
		screen(g2d);

		if (screen == 'G') {
			if (counter % 300 == 0) {
				int randX = 10 + (int) (Math.random() * (getWidth() - 40));
				HealingPositions.add(new Healing(randX));
			}

			for (int i = 0; i < HealingPositions.size(); i++) {
				Healing h = HealingPositions.get(i);
				g2d.drawImage(h.getPic().getImage(), h.getX(), h.getY(), h.getWidth(), h.getHeight(), null);

				if (h.getY() > getHeight()) {
					HealingPositions.remove(i);
					i--;
				}
			}

			if (counter % 190 == 0) {
				int randX = 10 + (int) (Math.random() * (getWidth() - 40));
				MagicPositions.add(new Magic(randX));
			}
		}

		twoDgraph.drawImage(back, null, 0, 0);
	}

	public void drawHealing(Graphics g2d) {

		
		for (Healing h : HealingPositions) {
			g2d.drawImage(h.getPic().getImage(), h.getX(), h.getY(), h.getWidth(), h.getHeight(), null);
			h.setDy(2);
		}
	}

	public void removeHealing(ArrayList<Healing> healingPositions, int index) {
		if (index >= 0 && index < healingPositions.size()) {
			healingPositions.remove(index);
		}

		
	}

	public void drawMagic(Graphics g2d) {
		for (Magic m : MagicPositions) {
			g2d.drawImage(m.getPic().getImage(), m.getX(), m.getY(), m.getWidth(), m.getHeight(), null);
			m.setDy(2);
		}
	}
	  
	public void removeMagic(ArrayList<Magic> magicPositions, int index) {
		if (index >= 0 && index < magicPositions.size()) {
			magicPositions.remove(index);
		}
	}

	public void drawKnife(Graphics g2d) {
		for (Knife k : KnivesPositions) {
			g2d.drawImage(k.getPic().getImage(), k.getX(), k.getY(), k.getWidth(), k.getHeight(), null);
			k.setDy(2);
		}
	}
	public void removeKnife(ArrayList<Knife> knifePositions, int index) {
		if (index >= 0 && index < knifePositions.size()) {
			knifePositions.remove(index);
		}
	}

	
	
	

	
	
	private void getMagicPositions(Graphics g2d) {
			if(counter % 200 == 0){
				int screenWidth = Toolkit.getDefaultToolkit().getScreenSize().width;
				int padding = 10;
				int randX = padding + (int)(Math.random() * (screenWidth - 40 - 2 * padding));
				MagicPositions.add(new Magic(randX));
			}
		}

	private void getKnifePositions(Graphics g2d) {
			if(counter % 350 == 0){
				int screenWidth = Toolkit.getDefaultToolkit().getScreenSize().width;
				int padding = 10;
				int randX = padding + (int)(Math.random() * (screenWidth - 40 - 2 * padding));
				KnivesPositions.add(new Knife(randX));
			}
		}

	private void checkCollisions() {
			Rectangle CharacterRect = new Rectangle();

			for (int i = 0; i < HealingPositions.size(); i++) {
				Healing h = HealingPositions.get(i);
				Rectangle HealingRect = new Rectangle(h.getX(), h.getY(), h.getWidth(), h.getHeight());

				if (CharacterRect.intersects(HealingRect)) {
					HealingPositions.remove(i);
					i--;
					lives +=1;
				}
			}

		
			}
public void drawUltimateAttack(Graphics g2d) {
			if (score >= 10) {
				g2d.drawString("PRESS U FOR ULTIMATE ATTACK", getWidth()/2-100, getHeight() / 2);
			}
		}


	{}
	
	
		
			

	private void getHealingPositions(Graphics g2d) {
			if(counter % 150 == 0){
				int screenWidth = Toolkit.getDefaultToolkit().getScreenSize().width;
				int padding = 10;
				int randX = padding + (int)(Math.random() * (screenWidth - 40 - 2 * padding));
				HealingPositions.add(new Healing(randX));
			}
		}

	@Override
	public void keyPressed(KeyEvent e) {
	}
		
		

	

	@Override
	public void keyReleased(KeyEvent e) {
	}

	@Override
	public void keyTyped(KeyEvent e) {
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      

	}

	@Override
	public void mouseEntered(MouseEvent e) {
	}

	@Override
	public void mouseExited(MouseEvent e) {
	}

	@Override
	public void mousePressed(MouseEvent e) {
	}

	@Override
	public void mouseReleased(MouseEvent e) {
	}

	@Override
	public void mouseDragged(MouseEvent e) {
	}

	@Override
	public void mouseMoved(MouseEvent e) {
		Character character = new Character();
		character.setX(e.getX());

		
	}
}
	  
	