import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage; 
import java.awt.event.*;
import java.util.ArrayList;
 

public class Game extends JPanel  implements Runnable, KeyListener, MouseListener, MouseMotionListener{
	
	
	private BufferedImage back;
	private int key,timer, counter, score, lives;
	private char screen;
	private ArrayList<Characters> displayChars;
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

		
			
				//if (timer% 10 == 0){ if timer>=2000) g2d.drawString("Fantasy Time", 400, 150);
				//timer++;
				//if(timer% 10 == 0)
				//if(timer>=3000)
				//g2d.drawstring("Enter",400,200);

			
				
				case 'S':
					g2d.drawImage(BackgroundH.getImage(), 0, 0, getWidth(), getHeight(), this);
					g2d.setFont(new Font("Arial", Font.BOLD, 30));
					g2d.setColor(Color.RED);
					g2d.drawString("Once Upon Fantasy ", getWidth()/2-150, getHeight() / 2 - 100);
					g2d.drawString("Click to select Hero", getWidth()/2-100, getHeight() / 2);
					break;


					case 'G':
						g2d.drawImage(BackgroundH.getImage(), 0,0, getWidth(), getHeight(), this);
                        counter++;
						getHealingPositions(g2d);
						getMagicPositions(g2d);
						getKnifePositions(g2d);

			            drawCharacters(g2d);
						charactersMove();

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

						case 'L':	
	
							g2d.setFont(new Font("Arial", Font.BOLD, 30));
							g2d.setColor(Color.RED);
							g2d.drawString("I've Been Defeated! Click to Continue", getWidth()/2-100, getHeight() / 2 - 100);
							g2d.drawString("Score: " + score, getWidth()/2-100, getHeight() / 2);
							break;

			}

		}
	
	private void getMagicPositions(Graphics g2d) {
			// TODO Auto-generated method stub
			throw new UnsupportedOperationException("Unimplemented method 'getMagicPositions'");
		}

	private void getKnifePositions(Graphics g2d) {
			// TODO Auto-generated method stub
			throw new UnsupportedOperationException("Unimplemented method 'getKnifePositions'");
		}

	private void checkCollisions() {
			Rectangle CharacterRect = new Rectangle();

			for (int i = 0; i < HealingPositions.size(); i++) {
				Healing h = HealingPositions.get(i);
				Rectangle HealingRect = new Rectangle(h.getX(), h.getY(), h.getWidth(), h.getHeight());

				if (CharacterRect.intersects(HealingRect)) {
					HealingPositions.remove(i);
					i--;
					score += 10;
				}
			}
		}

	private void charactersMove() {
			// TODO Auto-generated method stub
			throw new UnsupportedOperationException("Unimplemented method 'charactersMove'");
		}

	public void drawCharacters(Graphics g2d) {
		for (Characters c : displayChars) {
			g2d.drawImage(c.getPic().getImage(), c.getX(), c.getY(), c.getWidth(), c.getHeight(), this);
		}
	}

	private void getHealingPositions(Graphics g2d) {
			// TODO Auto-generated method stub
			throw new UnsupportedOperationException("Unimplemented method 'getHealingPositions'");
		}

	@Override
	public void keyPressed(KeyEvent e) {
		if (key == 13){
			screen = 'G';
		}
		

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
		Character character = new Character("Swordsman.png", 0, 0, 0, 0, 0);
		character.setX(e.getX());

		//mainChar.setX(e.getX());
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
		if (HealingPositions == null) {
			return;
		}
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
}
			
	

	