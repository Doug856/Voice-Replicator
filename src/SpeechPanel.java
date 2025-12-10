import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class SpeechPanel extends JPanel {

    private int window_width;
    private int window_height;
    private Partical[] particals= new Partical[200];
    private Random r= new Random();

    public SpeechPanel(int w, int h){
        window_width=w;
        window_height=h;
        this.setBackground(Color.black);
    }

    @Override
    protected void paintComponent(Graphics g) {
        int circle_size=400;
        int circleCentre=window_width/2;
        int offset=10;


        Graphics2D g2d= (Graphics2D) g;
        super.paintComponent(g2d);


//        //Start Testing

        g2d.setColor(Color.white);
        g2d.drawLine(0,0,window_width,window_height);
        g2d.drawLine(0,window_height,window_width,0);
//        //end Testing



        for (int i = 0; i < 360; i++) {

            int rad=r.nextInt(((circle_size/2+offset)-(circle_size/2-offset)))+(circle_size/2-offset);
            Partical p= new Partical(Color.cyan,5,5,Partical.calcYPos(circleCentre,rad,i),Partical.calcXPos(circleCentre,rad,i));
            p.drawPartical(g2d);

        }




    }
}
