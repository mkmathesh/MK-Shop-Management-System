import javax.swing.*;
import java.awt.*;

public class MyFrame {
    JFrame frame;
    JPanel panel;
    int Max_Width=1550;
    int Max_Height=878;
    int Min_Width=1500;
    int Min_Height=800;
    CardLayout cardLayout;
    JPanel cardpanel;
    MyFrame()
    {
        frame = new JFrame();
        panel = new JPanel();
        frame.setSize(Min_Width,Min_Height);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(new Color(0,0,0));
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setMinimumSize(new Dimension(Min_Width+300,Min_Height+160));
        frame.setMaximumSize(new Dimension(Max_Width,Max_Height));
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        panel.setBackground(new Color(255, 255, 255));
        panel.setBounds(0,0,Max_Width,Max_Height);
        panel.setLayout(null);
        frame.add(panel);

        cardpanel = new JPanel();
        cardpanel.setBackground(new Color(115, 194, 251));
        cardpanel.setBounds(0,0,Max_Width,Max_Height);
        panel.add(cardpanel);
        cardLayout = new CardLayout();
        cardpanel.setLayout(cardLayout);



    }
}
