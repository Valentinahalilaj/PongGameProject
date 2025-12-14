import java.awt.*;
import java.util.Random;

public class Ball extends Rectangle {
    int xVelocity;
    int yVelocity;
    int initialSpeed = 5;
    Random random;
    Ball(int x, int y, int width, int height) {
        super(x, y, width, height);
        Random random = new Random();

        // Vendos shpejtësinë fillestare pak më të madhe
        int initialSpeed = 4; // mund ta rrisësh në 7 ose 8 për më shpejt

        // X direction
        int RandomXDirection = random.nextBoolean() ? initialSpeed : -initialSpeed;
        setxDirection(RandomXDirection);

        // Y direction
        int RandomYDirection = random.nextBoolean() ? initialSpeed : -initialSpeed;
        setYDirection(RandomYDirection);
    }


    public void setxDirection(int randomxDirection)
    {
        xVelocity = randomxDirection;
    }
    public void setYDirection(int randomYDirection)
    {
        yVelocity = randomYDirection;
    }
    public void move()
    {
        x+=xVelocity;
        y+=yVelocity;
    }
    public void draw(Graphics g)
    {
        g.setColor(Color.white);
        g.fillOval(x,y,width,height);
        g.drawLine(1000/2 , 0,1000/2 , 555);
    }
}
