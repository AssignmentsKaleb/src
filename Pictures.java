import java.awt.*;
import javax.swing.*;

public class Pictures{
        public int x,y,dx,dy,width,height;
    public Image image;
    public boolean moveup, moveright;
            private boolean active = true;



public Pictures ( String imagePath, int x, int y, int dx, int dy, int height, int width){

 this.x=x;
    this.y=y;
    this.dx=dx;
    this.dy=dy;
    this.width=width;
    this.height=height;
    this.image = new ImageIcon(imagePath).getImage();
    moveup = true;
    moveright = true;

    
}

public void move(){
    if(moveright){
        x+=dx;
    }
    else{
        x-=dx;
    }
    if(x<0){
        x=0;
        moveright=true;
    }else if(x>2000-width){
        x = 1950 - width;
        moveright = false;
    }
    if(y<0){
        y = 0;
    }else if(y>350-height){
    y =  - height;
    }
}

public boolean isActive(){
    return active;
}

public void setActive(boolean active){
    this.active = active;
}

}

    

    


