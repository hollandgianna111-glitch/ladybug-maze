import java.awt.*;
public class Enemy extends Brick{
    private int speed;
    private int directionX;
    private int directionY;
    private boolean released;
    private int timeUntilRelease;
    private Color color;

    public Enemy(int ex, int wy, int wd, int ht, int sp, Color c){
        super(ex, wy, wd, ht);
        speed=sp;
        color=c;
        released=false;
        directionX=0;
        directionY=0;
    }

    public boolean isReleased(){ return released; }

    public void release(){
        released = true;
        directionX=0;
        directionY=-speed;
    }

    public void move(Brick target){
        if(!released) return;
        setX(getX()+directionX);
        setY(getY()+directionY);
        if(getX()<0){
            setX(0);
            pickDirection(target);
        }
        if(getX()+getW()>820){
            setX(820-getW());
            pickDirection(target);
        }
        if(getY()<0){
            setY(0);
            pickDirection(target);
        }
        if(getY()+getH()>640){
            setY(640-getH());
            pickDirection(target);
        }
        timeUntilRelease++;
        if(timeUntilRelease>=60){
            timeUntilRelease=0;
            pickDirection(target);
        }
    }

    public void pickDirection(Brick target){
        if(Math.random()<0.5){
            int xDistance=target.getX()-getX();
            int yDistance=target.getY()-getY();
            if(Math.abs(xDistance)>Math.abs(yDistance)){
                directionY=0;
                if(xDistance>0) directionX=speed;
                else directionX=-speed;
            }
            else{
                directionX=0;
                if(yDistance>0) directionY=speed;
                else directionY=-speed;
            }
        }
        else {
            int randomDirection=(int)(Math.random()*4);
            directionX=0;
            directionY=0;
            if(randomDirection==0) directionX=speed;
            if(randomDirection==1) directionX=-speed;
            if(randomDirection==2) directionY=speed;
            if(randomDirection==3) directionY=-speed;
        }
    }

    public void paint(Graphics window){
        window.setColor(color);
        window.fillOval(getX(), getY(), getW(), getH());
        window.fillOval(getX()+getW()/4, getY()+getH()/4, 6, 6);
        window.fillOval(getX()+getW()/2*2, getY()+getH()/4, 6, 6);
    }
}
