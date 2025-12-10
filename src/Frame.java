import javax.swing.*;
import java.awt.*;

public class Frame extends JFrame {
    private final int  Frame_Height=800;
    private final int  Frame_Width=800;

    public Frame(){
        this.setSize(new Dimension(Frame_Width,Frame_Height));
        this.setResizable(false);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLayout(new CardLayout());

        addFrame();

        this .setVisible(true);


    }

    public void addFrame(){
        SpeechPanel sp= new SpeechPanel(Frame_Width,Frame_Height);
        this.add(sp);
        sp.setVisible(true);
    }

}
