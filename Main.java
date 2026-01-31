import java.awt.event.*;

public class Main implements ComponentListener, MouseListener,ActionListener {
    MyFrame newframe=new MyFrame();
    Login login=new Login();
    Home home=new Home();
    Register register=new Register();
    Main()
    {
        newframe.frame.addComponentListener(this);
        login.registerbutton.addMouseListener(this);
        register.loginbutton.addMouseListener(this);
        login.loginbutton.addActionListener(this);
        register.registerbutton.addActionListener(this);


        newframe.cardpanel.add(home.homepanel,"Home");
        newframe.cardpanel.add(login.loginpanel,"Login");
        newframe.cardpanel.add(register.registerpanel,"Register");




    }
    public static void main(String[] args)throws Exception {
        Main obj = new Main();
    }

    @Override
    public void componentResized(ComponentEvent e) {
        System.out.println(newframe.frame.getHeight());
        System.out.println(newframe.frame.getWidth());

    }

    @Override
    public void componentMoved(ComponentEvent e) {

    }

    @Override
    public void componentShown(ComponentEvent e) {

    }

    @Override
    public void componentHidden(ComponentEvent e) {

    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if(e.getSource()==login.registerbutton)
        {

            newframe.cardLayout.show(newframe.cardpanel,"Register");

        }
        else if(e.getSource()==register.loginbutton)
        {
            newframe.cardLayout.show(newframe.cardpanel,"Login");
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

    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==login.loginbutton)
        {
            try {
                JDBC jdbc=new JDBC();
                jdbc.rs=jdbc.st.executeQuery(jdbc.selectregister);
                while (jdbc.rs.next())
                {
                    if(jdbc.rs.getString(2).equals(login.username.getText()) && jdbc.rs.getString(6).equals(login.password.getText()))
                    {
                        System.out.println("successfully login");
                        newframe.cardLayout.show(newframe.cardpanel,"Home");
                        break;
                    }
                    else {
                        System.out.println("Wrong Username or Password");
                    }
                }
            }
            catch(Exception e1)
            {
                System.out.println(e1.getMessage());
            }

        }
        if(e.getSource()==register.registerbutton)
        {
            newframe.cardLayout.show(newframe.cardpanel,"Login");
        }

    }
}