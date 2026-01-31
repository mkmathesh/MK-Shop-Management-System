import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class AddPage {
    JPanel addpagepanel;
    JPanel addpanel;
    JPanel displaypanel;
    JLabel itemnamelabel;
    JLabel itemquantitylabel;
    JLabel itempricelabel;
    JTextField itemname;
    JTextField itemquantity;
    JTextField itemprice;
    JButton addbutton;

    Border border;
    AddPage() {
        border = BorderFactory.createLineBorder(Color.black,2);

        addpagepanel = new JPanel();
        addpagepanel.setBackground(new Color(115, 194, 251, 255));
        addpagepanel.setLayout(null);

        addpanel = new JPanel();
        addpanel.setBounds(20,150,500,500);
        addpanel.setBackground(new Color(145, 244, 112, 236));
        addpanel.setLayout(null);
        addpanel.setBorder(border);
        addpagepanel.add(addpanel);


        displaypanel = new JPanel();
        displaypanel.setBounds(550,50,700,700);
        displaypanel.setBackground(new Color(255, 255, 255, 255));
        displaypanel.setLayout(null);
        displaypanel.setBorder(border);
        addpagepanel.add(displaypanel);


    }
}
