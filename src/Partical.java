import java.awt.*;

public class Partical  {
    private int x ;
    private int y;
    private int width;
    private int height;
    private Color color;

    public Partical(Color color, int height, int width, int y, int x) {
        this.color = color;
        this.height = height;
        this.width = width;
        this.y = y;
        this.x = x;
    }

    public void drawPartical(Graphics2D g2d){
        g2d.setColor(color);
        g2d.fillRect(x,y,width,height);
    }

    public static int calcXPos(int h, int r, double thetaRad) {
        return h + (int)(r * Math.cos(thetaRad));
    }

    public static int calcYPos(int k, int r, double thetaRad) {
        return k + (int)(r * Math.sin(thetaRad));
    }


}
