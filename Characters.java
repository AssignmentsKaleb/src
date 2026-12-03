import javax.swing.ImageIcon;
import java.awt.Graphics;
public class Characters {
    

public  int mana, health, speed, damage, dx, x, y, width, height;
public ImageIcon pic;


    public Characters(ImageIcon pic, int range, int attack, int health, int mana, int height){
      x = 650;
      y = 350;
      pic = new ImageIcon("Beast.png");
      pic = new ImageIcon("Swordsman.png");
      pic = new ImageIcon("Longsword.png");
      width = 100;
      height = 100;
      dx = 0;
      
    }


    public Characters(int x2, int y2, ImageIcon imageIcon, int range, int attack, int health2, int mana2) {
        //TODO Auto-generated constructor stub
    }


    public int getMana() {
        return mana;
    }


    public void setMana(int mana) {
        this.mana = mana;
    }


    public int getHealth() {
        return health;
    }


    public void setHealth(int health) {
        this.health = health;
    }


    public int getSpeed() {
        return speed;
    }


    public void setSpeed(int speed) {
        this.speed = speed;
    }


    public int getDamage() {
        return damage;
    }


    public void setDamage(int damage) {
        this.damage = damage;
    }


    public int getDx() {
        return dx;
    }


    public void setDx(int dx) {
        this.dx = dx;
    }


    public int getX() {
        return x;
    }


    public void setX(int x) {
        this.x = x;
    }


    public int getY() {
        return y;
    }


    public void setY(int y) {
        this.y = y;
    }


    public int getWidth() {
        return width;
    }


    public void setWidth(int width) {
        this.width = width;
    }


    public int getHeight() {
        return height;
    }


    public void setHeight(int height) {
        this.height = height;
    }


    public ImageIcon getPic() {
        return pic;
    }


    public void setPic(ImageIcon pic) {
        this.pic = pic;
    }


}