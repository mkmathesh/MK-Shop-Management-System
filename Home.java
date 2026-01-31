import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class Home implements MouseListener{
    Sider sider=new Sider();
    HomePage homepage=new HomePage();
    AddPage addpage=new AddPage();
    JPanel homepanel;
    JPanel cardpanel;
    CardLayout cardLayout;
    JPanel displaypanel;
    Home() {
        homepanel=new JPanel();
        homepanel.setBackground(new Color(85, 87, 87, 190));
        homepanel.setLayout(null);
        homepanel.add(sider.sidepanel);

        cardpanel=new JPanel();
        cardpanel.setBackground(new Color(255, 255, 255, 255));
        cardpanel.setBounds(255,50,1300,828);
        cardLayout = new CardLayout();
        cardpanel.setLayout(cardLayout);
        homepanel.add(cardpanel);

        sider.homelabel.setForeground(new Color(0, 127, 255, 255));

        cardpanel.add(homepage.homepagepanel,"homepage");
        cardpanel.add(addpage.addpagepanel,"addpage");

        sider.homebutton.addMouseListener(this);
        sider.addbutton.addMouseListener(this);
        sider.updatebutton.addMouseListener(this);
        sider.deletebutton.addMouseListener(this);
        sider.searchbutton.addMouseListener(this);
        sider.displaybutton.addMouseListener(this);
        sider.billbutton.addMouseListener(this);
        sider.billhistorybutton.addMouseListener(this);
        sider.billsearchhistorylabel.addMouseListener(this);

    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if(e.getSource()==sider.homebutton){
            cardLayout.show(cardpanel,"homepage");
                System.out.println("homepage");
        }
        if(e.getSource()==sider.addbutton){
            cardLayout.show(cardpanel,"addpage");
            System.out.println("addpage");
        }

    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}
