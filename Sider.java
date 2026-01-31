import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class Sider implements MouseListener {
    JPanel sidepanel;
    JPanel sidebutton;
    JPanel homebutton;
    JPanel addbutton;
    JPanel updatebutton;
    JPanel deletebutton;
    JPanel searchbutton;
    JPanel displaybutton;
    JPanel billbutton;
    JPanel billhistorybutton;
    JPanel billsearchhistorybutton;
    JPanel exitbutton;

    JLabel homelabel;
    JLabel addlabel;
    JLabel updatelabel;
    JLabel deletelabel;
    JLabel searchlabel;
    JLabel displaylabel;
    JLabel billlabel;
    JLabel billhistorylabel;
    JLabel billsearchhistorylabel;
    JLabel exitlabel;
    Border border;
    Sider()
    {
         border = BorderFactory.createLineBorder(Color.black,2);
        sidepanel=new JPanel();
        sidepanel.setBounds(0,0,255,878);
        sidepanel.setBackground(new Color(42, 156, 239, 255));
        sidepanel.setLayout(null);
        sidebutton=new JPanel();
        sidebutton.setBounds(245,480,10,100);
        sidebutton.setBackground(new Color(0, 0, 0, 190));
        sidebutton.setLayout(null);
        sidepanel.add(sidebutton);

        homebutton=new JPanel();
        homebutton.setBounds(4,4,240,50);
        homebutton.setBackground(new Color(229, 255, 252, 255));
        homebutton.setBorder(border);
        sidepanel.add(homebutton);
        homelabel=new JLabel("Home");
        homelabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        homelabel.setHorizontalAlignment(JLabel.CENTER);
        homebutton.add(homelabel);

        addbutton=new JPanel();
        addbutton.setBounds(4,58,240,50);
        addbutton.setBackground(new Color(229, 255, 252, 255));
        addbutton.setBorder(border);
        sidepanel.add(addbutton);
        addlabel=new JLabel("Add");
        addlabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        addlabel.setHorizontalAlignment(JLabel.CENTER);
        addbutton.add(addlabel);

        updatebutton=new JPanel();
        updatebutton.setBounds(4,112,240,50);
        updatebutton.setBackground(new Color(229, 255, 252, 255));
        updatebutton.setBorder(border);
        sidepanel.add(updatebutton);
        updatelabel=new JLabel("Update");
        updatelabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        updatelabel.setHorizontalAlignment(JLabel.CENTER);
        updatebutton.add(updatelabel);

        deletebutton=new JPanel();
        deletebutton.setBounds(4,166,240,50);
        deletebutton.setBackground(new Color(229, 255, 252, 255));
        deletebutton.setBorder(border);
        sidepanel.add(deletebutton);
        deletelabel=new JLabel("Delete");
        deletelabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        deletelabel.setHorizontalAlignment(JLabel.CENTER);
        deletebutton.add(deletelabel);

        searchbutton=new JPanel();
        searchbutton.setBounds(4,220,240,50);
        searchbutton.setBackground(new Color(229, 255, 252, 255));
        searchbutton.setBorder(border);
        sidepanel.add(searchbutton);
        searchlabel=new JLabel("Search");
        searchlabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        searchlabel.setHorizontalAlignment(JLabel.CENTER);
        searchbutton.add(searchlabel);

        displaybutton=new JPanel();
        displaybutton.setBounds(4,274,240,50);
        displaybutton.setBackground(new Color(229, 255, 252, 255));
        displaybutton.setBorder(border);
        sidepanel.add(displaybutton);
        displaylabel=new JLabel("Display");
        displaylabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        displaylabel.setHorizontalAlignment(JLabel.CENTER);
        displaybutton.add(displaylabel);

        billbutton=new JPanel();
        billbutton.setBounds(4,328,240,50);
        billbutton.setBackground(new Color(229, 255, 252, 255));
        billbutton.setBorder(border);
        sidepanel.add(billbutton);
        billlabel=new JLabel("Bill");
        billlabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        billlabel.setHorizontalAlignment(JLabel.CENTER);
        billbutton.add(billlabel);
        
        billhistorybutton=new JPanel();
        billhistorybutton.setBounds(4,382,240,50);
        billhistorybutton.setBackground(new Color(229, 255, 252, 255));
        billhistorybutton.setBorder(border);
        sidepanel.add(billhistorybutton);
        billhistorylabel=new JLabel("Bill History");
        billhistorylabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        billhistorylabel.setHorizontalAlignment(JLabel.CENTER);
        billhistorybutton.add(billhistorylabel);

        billsearchhistorybutton=new JPanel();
        billsearchhistorybutton.setBounds(4,436,240,50);
        billsearchhistorybutton.setBackground(new Color(229, 255, 252, 255));
        billsearchhistorybutton.setBorder(border);
        sidepanel.add(billsearchhistorybutton);
        billsearchhistorylabel=new JLabel("Bill Search");
        billsearchhistorylabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        billsearchhistorylabel.setHorizontalAlignment(JLabel.CENTER);
        billsearchhistorybutton.add(billsearchhistorylabel);

        homebutton.addMouseListener(this);
        addbutton.addMouseListener(this);
        updatebutton.addMouseListener(this);
        deletebutton.addMouseListener(this);
        searchbutton.addMouseListener(this);
        displaybutton.addMouseListener(this);
        billbutton.addMouseListener(this);
        billhistorybutton.addMouseListener(this);
        billsearchhistorybutton.addMouseListener(this);

    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if(e.getSource()==homebutton){
            homebutton.setBounds(3,3,241,51);
            homelabel.setForeground(new Color(0, 127, 255, 255));
            addlabel.setForeground(new Color(0, 0, 0, 190));
            updatelabel.setForeground(new Color(0, 0, 0, 190));
            deletelabel.setForeground(new Color(0, 0, 0, 190));
            displaylabel.setForeground(new Color(0, 0, 0, 190));
            searchlabel.setForeground(new Color(0, 0, 0, 190));
            billlabel.setForeground(new Color(0, 0, 0, 190));
            billhistorylabel.setForeground(new Color(0, 0, 0, 190));
            billsearchhistorylabel.setForeground(new Color(0, 0, 0, 190));
        }
        if(e.getSource()==addbutton){
            addbutton.setBounds(3,57,241,51);
            homelabel.setForeground(new Color(0, 0, 0, 190));
            addlabel.setForeground(new Color(0, 127, 255, 255));
            updatelabel.setForeground(new Color(0, 0, 0, 190));
            deletelabel.setForeground(new Color(0, 0, 0, 190));
            displaylabel.setForeground(new Color(0, 0, 0, 190));
            searchlabel.setForeground(new Color(0, 0, 0, 190));
            billlabel.setForeground(new Color(0, 0, 0, 190));
            billhistorylabel.setForeground(new Color(0, 0, 0, 190));
            billsearchhistorylabel.setForeground(new Color(0, 0, 0, 190));
        }
        if(e.getSource()==updatebutton){
            updatebutton.setBounds(3,111,241,51);
            homelabel.setForeground(new Color(0, 0, 0, 190));
            addlabel.setForeground(new Color(0, 0, 0, 190));
            updatelabel.setForeground(new Color(0, 127, 255, 255));
            deletelabel.setForeground(new Color(0, 0, 0, 190));
            displaylabel.setForeground(new Color(0, 0, 0, 190));
            searchlabel.setForeground(new Color(0, 0, 0, 190));
            billlabel.setForeground(new Color(0, 0, 0, 190));
            billhistorylabel.setForeground(new Color(0, 0, 0, 190));
            billsearchhistorylabel.setForeground(new Color(0, 0, 0, 190));
        }
        if(e.getSource()==deletebutton){
            deletebutton.setBounds(3,165,241,51);
            homelabel.setForeground(new Color(0, 0, 0, 190));
            addlabel.setForeground(new Color(0, 0, 0, 190));
            updatelabel.setForeground(new Color(0, 0, 0, 190));
            deletelabel.setForeground(new Color(0, 127, 255, 255));
            displaylabel.setForeground(new Color(0, 0, 0, 190));
            searchlabel.setForeground(new Color(0, 0, 0, 190));
            billlabel.setForeground(new Color(0, 0, 0, 190));
            billhistorylabel.setForeground(new Color(0, 0, 0, 190));
            billsearchhistorylabel.setForeground(new Color(0, 0, 0, 190));
        }
        if(e.getSource()==displaybutton){
            displaybutton.setBounds(3,273,241,51);
            homelabel.setForeground(new Color(0, 0, 0, 190));
            addlabel.setForeground(new Color(0, 0, 0, 190));
            updatelabel.setForeground(new Color(0, 0, 0, 190));
            deletelabel.setForeground(new Color(0, 0, 0, 190));
            displaylabel.setForeground(new Color(0, 127, 255, 255));
            searchlabel.setForeground(new Color(0, 0, 0, 190));
            billlabel.setForeground(new Color(0, 0, 0, 190));
            billhistorylabel.setForeground(new Color(0, 0, 0, 190));
            billsearchhistorylabel.setForeground(new Color(0, 0, 0, 190));
        }
        if(e.getSource()==searchbutton){
            searchbutton.setBounds(3,219,241,51);
            homelabel.setForeground(new Color(0, 0, 0, 190));
            addlabel.setForeground(new Color(0, 0, 0, 190));
            updatelabel.setForeground(new Color(0, 0, 0, 190));
            deletelabel.setForeground(new Color(0, 0, 0, 190));
            displaylabel.setForeground(new Color(0, 0, 0, 190));
            searchlabel.setForeground(new Color(0, 127, 255, 255));
            billlabel.setForeground(new Color(0, 0, 0, 190));
            billhistorylabel.setForeground(new Color(0, 0, 0, 190));
            billsearchhistorylabel.setForeground(new Color(0, 0, 0, 190));
        }
        if (e.getSource()==billbutton){
            billbutton.setBounds(3,327,241,51);
            homelabel.setForeground(new Color(0, 0, 0, 190));
            addlabel.setForeground(new Color(0, 0, 0, 190));
            updatelabel.setForeground(new Color(0, 0, 0, 190));
            deletelabel.setForeground(new Color(0, 0, 0, 190));
            displaylabel.setForeground(new Color(0, 0, 0, 190));
            searchlabel.setForeground(new Color(0, 0, 0, 190));
            billlabel.setForeground(new Color(0, 127, 255, 255));
            billhistorylabel.setForeground(new Color(0, 0, 0, 190));
            billsearchhistorylabel.setForeground(new Color(0, 0, 0, 190));
        }
        if(e.getSource()==billhistorybutton){
            billhistorybutton.setBounds(3,381,241,51);
            homelabel.setForeground(new Color(0, 0, 0, 190));
            addlabel.setForeground(new Color(0, 0, 0, 190));
            updatelabel.setForeground(new Color(0, 0, 0, 190));
            deletelabel.setForeground(new Color(0, 0, 0, 190));
            displaylabel.setForeground(new Color(0, 0, 0, 190));
            searchlabel.setForeground(new Color(0, 0, 0, 190));
            billlabel.setForeground(new Color(0, 0, 0, 190));
            billhistorylabel.setForeground(new Color(0, 127, 255, 255));
            billsearchhistorylabel.setForeground(new Color(0, 0, 0, 190));
        }
        if(e.getSource()==billsearchhistorybutton){
            billsearchhistorybutton.setBounds(3,435,241,51);
            homelabel.setForeground(new Color(0, 0, 0, 190));
            addlabel.setForeground(new Color(0, 0, 0, 190));
            updatelabel.setForeground(new Color(0, 0, 0, 190));
            deletelabel.setForeground(new Color(0, 0, 0, 190));
            displaylabel.setForeground(new Color(0, 0, 0, 190));
            searchlabel.setForeground(new Color(0, 0, 0, 190));
            billlabel.setForeground(new Color(0, 0, 0, 190));
            billhistorylabel.setForeground(new Color(0, 0, 0, 190));
            billsearchhistorylabel.setForeground(new Color(0, 127, 255, 255));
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
        if(e.getSource()==homebutton){
            homebutton.setBounds(3,3,241,51);
        }
        if(e.getSource()==addbutton){
            addbutton.setBounds(3,57,241,51);
        }
        if(e.getSource()==updatebutton){
            updatebutton.setBounds(3,111,241,51);
        }
        if(e.getSource()==deletebutton){
            deletebutton.setBounds(3,165,241,51);
        }
        if(e.getSource()==searchbutton){
            searchbutton.setBounds(3,219,241,51);
        }
        if(e.getSource()==displaybutton){
            displaybutton.setBounds(3,273,241,51);
        }
        if (e.getSource()==billbutton){
            billbutton.setBounds(3,327,241,51);
        }
        if(e.getSource()==billhistorybutton){
            billhistorybutton.setBounds(3,381,241,51);
        }
        if(e.getSource()==billsearchhistorybutton){
            billsearchhistorybutton.setBounds(3,435,241,51);
        }
    }

    @Override
    public void mouseExited(MouseEvent e) {
        if(e.getSource()==homebutton){
            homebutton.setBounds(4,4,240,50);
        }
        if(e.getSource()==addbutton){
            addbutton.setBounds(4,58,240,50);
        }
        if(e.getSource()==updatebutton){
            updatebutton.setBounds(4,112,240,50);
        }
        if(e.getSource()==deletebutton){
            deletebutton.setBounds(4,166,240,50);
        }
        if(e.getSource()==searchbutton){
            searchbutton.setBounds(4,220,240,50);
        }
        if(e.getSource()==displaybutton){
            displaybutton.setBounds(4,274,240,50);
        }
        if (e.getSource()==billbutton){
            billbutton.setBounds(4,328,240,50);
        }
        if(e.getSource()==billhistorybutton){
            billhistorybutton.setBounds(4,382,240,50);
        }
        if(e.getSource()==billsearchhistorybutton){
            billsearchhistorybutton.setBounds(4,436,240,50);
        }

    }
}
