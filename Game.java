import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage; 
import java.awt.event.*;
import java.util.ArrayList;
 

public class Game extends JPanel  implements Runnable, KeyListener, MouseListener, MouseMotionListener{
	
	
	private BufferedImage back;
	private int timer, counter, score, lives;
	private char screen;
	
    private Pictures Goblin;
	private Pictures Gremlin;
	private Pictures Boss;
	private ArrayList<Character> displayChars;
	private ArrayList <Knife> KnivesPositions;
	private ArrayList <Magic> MagicPositions;
	private ArrayList <Healing> HealingPositions;
	private ImageIcon BackgroundH;
	private final ImageIcon[] characterOptionImages = { // I ALLOWED AI TO CREATE CHARACTER SELECT SCREEN
		new ImageIcon("Longsword.png"),
		new ImageIcon("Beast.png"),
		new ImageIcon("Swordsman.png")
	};
	private final ImageIcon[] characterAbilityImages = { // I ALLOWEDAI TO CREATE CHARACTER ABILITY'S WITHIN THE GAME
		new ImageIcon("Longsword Strike.png"),
		new ImageIcon("SavageRoar.png"),
		new ImageIcon("Unyielding Charge.png")
	};
	private final String[] characterOptionNames = {"Longsword", "Beast", "Swordsman"};// I ALLOWED AI TO CREATE CHARACTER SELECT SCREEN
	private ImageIcon selectedAbilityImage;
	private int abilityX, abilityY;
	private boolean abilityTriggered, abilityActive;

	private static final int CHARACTER_CARD_WIDTH = 340;
	private static final int CHARACTER_CARD_HEIGHT = 400;
	private static final int CHARACTER_CARD_GAP = 40;
	private static final int ABILITY_SIZE = 150;
	private static final int ABILITY_SPEED = 6;
	private static final int MAX_LIVES = 7;
	// AI Character Select Screen Ends Here
	


	public Game() {
		
		//This is the music
		Player p = new Player();
		p.playmusic("Super Mario.wav"); 
		
		this.addMouseListener(this);
		this.addMouseMotionListener(this);
		
		 BackgroundH = new ImageIcon("BackgroundH.png");
		
		screen = 'S';
		Boss = new Pictures("Boss.png",500,200,3,3,100,100);
		Gremlin = new Pictures("Gremlin.png", 500,200,2,3,100,100);
		Goblin = new Pictures("Goblin.png", 500,200,1,3,100,100);

		timer = 0;
	
		
		counter = 0;
		score = 0;
		lives = 3;
		displayChars = new ArrayList<Character>();
		displayChars.add(new Character());
		KnivesPositions = new ArrayList<Knife>();

		new Thread(this).start();
		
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
					break;

				case 'C':
					drawCharacterSelect(g2d);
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
						drawUltimateAttack(g2d);

						g2d.setColor(Color.RED);
						g2d.setFont(new Font("Arial", Font.BOLD, 24));
						g2d.drawString("Magic: " + score, 10, 30);
						g2d.drawString("Lives: " + lives, 10, 60);
						break;

						case 'L':
							g2d.drawImage(BackgroundH.getImage(), 0, 0, getWidth(), getHeight(), this);
							g2d.setFont(new Font("Arial", Font.BOLD, 30));
							g2d.setColor(Color.RED);
							g2d.drawString("Game Over", getWidth() / 2 - 100, getHeight() / 2 - 50);
							g2d.drawString("Score: " + score, getWidth() / 2 - 100, getHeight() / 2);
							break;

						case 'W':
							g2d.drawImage(BackgroundH.getImage(), 0,0, getWidth(), getHeight(), this);
							g2d.setFont(new Font("Arial", Font.BOLD, 30));
							g2d.setColor(Color.RED);
							g2d.drawString("You Win(1/4 Increasing Difficulty)", getWidth()/2-100, getHeight() / 2 - 100);
							g2d.drawString("Score: " + score, getWidth()/2-100, getHeight() / 2);
							break;

							case 'I':


							case '2':
								g2d.drawImage(BackgroundH.getImage(), 0,0, getWidth(), getHeight(), this);
								g2d.setFont(new Font("Arial", Font.BOLD, 30));
								g2d.setColor(Color.RED);
								g2d.drawString("You Win(2/4 Increasing Difficulty)", getWidth()/2-100, getHeight() / 2 - 100);
								g2d.drawString("Score: " + score, getWidth()/2-100, getHeight() / 2);
								break;

								case '3':
									g2d.drawImage(BackgroundH.getImage(), 0,0, getWidth(), getHeight(), this);
									g2d.setFont(new Font("Arial", Font.BOLD, 30));
									g2d.setColor(Color.RED);
									g2d.drawString("You Win(3/4 Increasing Difficulty)", getWidth()/2-100, getHeight() / 2 - 100);
									g2d.drawString("Score: " + score, getWidth()/2-100, getHeight() / 2);
									break;

									case '4':
										g2d.drawImage(BackgroundH.getImage(), 0,0, getWidth(), getHeight(), this);
										g2d.setFont(new Font("Arial", Font.BOLD, 30));
										g2d.setColor(Color.RED);
										g2d.drawString("You Win(4/4 Maximum Difficulty)", getWidth()/2-100, getHeight() / 2 - 100);
										g2d.drawString("Score: " + score, getWidth()/2-100, getHeight() / 2);
										break;

						
			}

			}
               //AI Generated Character Select Screen Code
			private void drawCharacterSelect(Graphics g2d) {
				g2d.drawImage(BackgroundH.getImage(), 0, 0, getWidth(), getHeight(), this);

				int totalWidth = characterOptionImages.length * CHARACTER_CARD_WIDTH
						+ (characterOptionImages.length - 1) * CHARACTER_CARD_GAP;
				int firstCardX = (getWidth() - totalWidth) / 2;
				int cardY = (getHeight() - CHARACTER_CARD_HEIGHT) / 2;
				//AI GENERATED CHARACTER SELECT SCREEN CODE

				g2d.setColor(Color.WHITE);
				g2d.setFont(new Font("Arial", Font.BOLD, 48));
				String title = "Choose Your Character";
				FontMetrics titleMetrics = g2d.getFontMetrics();
				g2d.drawString(title, (getWidth() - titleMetrics.stringWidth(title)) / 2, cardY - 100);

				g2d.setFont(new Font("Arial", Font.PLAIN, 28));
				String prompt = "Click a character to begin";
				FontMetrics promptMetrics = g2d.getFontMetrics();
				g2d.drawString(prompt, (getWidth() - promptMetrics.stringWidth(prompt)) / 2, cardY - 45);
				//AI GENERATED CHARACTER SELECT SCREEN CODE 

				for (int i = 0; i < characterOptionImages.length; i++) {
					int cardX = firstCardX + i * (CHARACTER_CARD_WIDTH + CHARACTER_CARD_GAP);
					g2d.setColor(new Color(25, 30, 45));
					g2d.fillRoundRect(cardX, cardY, CHARACTER_CARD_WIDTH, CHARACTER_CARD_HEIGHT, 24, 24);
					g2d.setColor(Color.WHITE);
					g2d.drawRoundRect(cardX, cardY, CHARACTER_CARD_WIDTH, CHARACTER_CARD_HEIGHT, 24, 24);
					//AI GENERATED CHARACTER SELECT SCREEN CODE

					drawCenteredImage(g2d, characterOptionImages[i],
							cardX + 20, cardY + 20, CHARACTER_CARD_WIDTH - 40, 300);

					g2d.setFont(new Font("Arial", Font.BOLD, 28));
					FontMetrics nameMetrics = g2d.getFontMetrics();
					String name = characterOptionNames[i];
					g2d.drawString(name, cardX + (CHARACTER_CARD_WIDTH - nameMetrics.stringWidth(name)) / 2,
							cardY + 365);
				} //AI GENERATED CHARACTER SELECT SCREEN CODE
			}

			private void drawCenteredImage(Graphics g2d, ImageIcon icon, int x, int y, int width, int height) {
				int imageWidth = icon.getIconWidth();
				int imageHeight = icon.getIconHeight();
				if (imageWidth <= 0 || imageHeight <= 0) {
					return;
				}

				double scale = Math.min((double) width / imageWidth, (double) height / imageHeight);
				int drawWidth = (int) (imageWidth * scale);
				int drawHeight = (int) (imageHeight * scale);
				g2d.drawImage(icon.getImage(), x + (width - drawWidth) / 2,
						y + (height - drawHeight) / 2, drawWidth, drawHeight, this);
			}  //AI CHARACTER SELECT SCREEN CODE 

			private int getCharacterOptionAt(int x, int y) {
				int totalWidth = characterOptionImages.length * CHARACTER_CARD_WIDTH
						+ (characterOptionImages.length - 1) * CHARACTER_CARD_GAP;
				int firstCardX = (getWidth() - totalWidth) / 2;
				int cardY = (getHeight() - CHARACTER_CARD_HEIGHT) / 2;
                   //AI GENERATED CHARACTER SELECT SCREEN CODE
				for (int i = 0; i < characterOptionImages.length; i++) {
					int cardX = firstCardX + i * (CHARACTER_CARD_WIDTH + CHARACTER_CARD_GAP);
					if (new Rectangle(cardX, cardY, CHARACTER_CARD_WIDTH, CHARACTER_CARD_HEIGHT).contains(x, y)) {
						return i;
					}
				}
				return -1;
				//AI GENERATED CHARACTER SELECT SCREEN CODE ENDS HERE
			}

			private void drawCharacter(Graphics g2d) {
			  
				for (Character c : displayChars) {
					c.setY(Math.max(0, getHeight() - c.getHeight() - 20));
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

if (screen == 'S'){
	if(timer % 10 == 0){
		
	}
	if (timer>=800)
		g2d.drawString("Some Fantasy", 800, 500);
	timer++;
	if (timer>=1200)
		g2d.drawString("Press to Begin", 1000, 550);
	

}
		if (screen == 'G') {


			for (int i = 0; i < HealingPositions.size(); i++) {
				Healing h = HealingPositions.get(i);
				g2d.drawImage(h.getPic().getImage(), h.getX(), h.getY(), h.getWidth(), h.getHeight(), null);

				if (h.getY() > getHeight()) {
					HealingPositions.remove(i);
					i--;
				}
			}
		}
		if (screen == 'G') {
			if (Goblin.isActive()) {
				g2d.drawImage(Goblin.image, Goblin.x, Goblin.y, Goblin.width, Goblin.height, null);
				Goblin.move();
			}
			if (Boss.isActive()) {
				g2d.drawImage(Boss.image, Boss.x, Boss.y, Boss.width, Boss.height, null);
				Boss.move();
			}
			if (Gremlin.isActive()) {
				g2d.drawImage(Gremlin.image, Gremlin.x, Gremlin.y, Gremlin.width, Gremlin.height, null);
				Gremlin.move();
			}
		}
		

		twoDgraph.drawImage(back, null, 0, 0);
	}

	public void drawHealing(Graphics g2d) {

		
		for (Healing h : HealingPositions) {
			g2d.drawImage(h.getPic().getImage(), h.getX(), h.getY(), h.getWidth(), h.getHeight(), null);
			h.setDy(2);
			h.move();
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
			m.move();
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
			k.setDy(8);
			k.move();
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
			if(counter % 100 == 0){
				int screenWidth = Toolkit.getDefaultToolkit().getScreenSize().width;
				int padding = 10;
				int randX = padding + (int)(Math.random() * (screenWidth - 40 - 2 * padding));
				KnivesPositions.add(new Knife(randX));
			}
		}

	private void checkCollisions() {
		Character player = displayChars.get(0);
		Rectangle characterRect = new Rectangle(
				player.getX(), player.getY(), player.getWidth(), player.getHeight());

		checkUltimateAttackCollisions();

		for (int i = 0; i < HealingPositions.size(); i++) {
			Healing h = HealingPositions.get(i);
			Rectangle healingRect = new Rectangle(h.getX(), h.getY(), h.getWidth(), h.getHeight());

			if (characterRect.intersects(healingRect)) {
				HealingPositions.remove(i);
				i--;
				if (lives < MAX_LIVES) {
					lives++;
				}
			}
		}

		for (int i = 0; i < MagicPositions.size(); i++) {
			Magic m = MagicPositions.get(i);
			Rectangle magicRect = new Rectangle(m.getX(), m.getY(), m.getWidth(), m.getHeight());

			if (characterRect.intersects(magicRect)) {
				MagicPositions.remove(i);
				i--;
				score++;
				if (score >= 10) {
					score = 0;
					startUltimateAttack();
				}
			}
		}

		for (int i = 0; i < KnivesPositions.size(); i++) {
			Knife k = KnivesPositions.get(i);
			Rectangle knifeRect = new Rectangle(k.getX(), k.getY(), k.getWidth(), k.getHeight());

			if (characterRect.intersects(knifeRect)) {
				KnivesPositions.remove(i);
				i--;
				lives--;
			}
		}

		if (lives <= 0) {
			lives = 0;
			screen = 'L';
		}
	}
	private void checkUltimateAttackCollisions() {
		if (!abilityActive) {
			return;
		}

		Rectangle attackRect = new Rectangle(
				abilityX, abilityY, ABILITY_SIZE, ABILITY_SIZE);

		Pictures[] enemies = {Boss, Gremlin, Goblin};
		for (Pictures enemy : enemies) {
			if (!enemy.isActive()) {
				continue;
			}
			Rectangle enemyRect = new Rectangle(
					enemy.x, enemy.y, enemy.width, enemy.height);

			if (attackRect.intersects(enemyRect)) {
				enemy.setActive(false);
				abilityActive = false;
				abilityTriggered = false;
				break;
			}
		}

		if (!Boss.isActive() && !Gremlin.isActive() && !Goblin.isActive()) {
			screen = 'W';
		}
	}
	private void startUltimateAttack() { //USED AI FOR CHARACTER ABILITY'S WITHIN THE GAME
		if (!abilityTriggered && selectedAbilityImage != null) {
			Character player = displayChars.get(0);
			abilityX = player.getX() + (player.getWidth() - ABILITY_SIZE) / 2;
			abilityY = player.getY() - ABILITY_SIZE;
			abilityTriggered = true;
			abilityActive = true;
			score = 0;
		}
	}

	private void drawUltimateAttack(Graphics g2d) {
		if (abilityActive) {
			g2d.drawImage(selectedAbilityImage.getImage(), abilityX, abilityY,
					ABILITY_SIZE, ABILITY_SIZE, this);
			abilityY -= ABILITY_SPEED;
			if (abilityY + ABILITY_SIZE < 0) {
				abilityActive = false;
				abilityTriggered = false;
			} // AI CODE ENDS HERE FOR CHARACTER ABILITY'S WITHIN THE GAME
		}
	}


	{}
	
	
		
			

	private void getHealingPositions(Graphics g2d) {
			if(counter % 300 == 0){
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
		if(screen == 'S'){
			screen = 'C';
		} else if (screen == 'C') {
			int selectedOption = getCharacterOptionAt(e.getX(), e.getY());
			if (selectedOption >= 0) {
				Character character = displayChars.get(0);
				character.setPic(characterOptionImages[selectedOption]);
				character.setX((getWidth() - character.getWidth()) / 2);
				selectedAbilityImage = characterAbilityImages[selectedOption];
				abilityTriggered = false;
				abilityActive = false;
				Boss.setActive(true);
				Gremlin.setActive(true);
				Goblin.setActive(true);
				screen = 'G';
				lives = 5;
				score = 0;
			}
			if(screen == 'L'){
				screen = 'S';
			}
		}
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
		if (screen == 'G') {
			Character character = displayChars.get(0);
			character.setX(e.getX());
		}
	}
}
	  
	