import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class Register {
    JPanel registerpanel;
    JPanel registerbox;
    JLabel registertitle;
    JLabel usernamelabel;
    JLabel doblabel;
    JLabel genderlabel;
    JLabel gmaillabel;
    JLabel passwordlabel;

    JTextField username;
    JTextField dob;
    JRadioButton male;
    JRadioButton female;
    ButtonGroup gendergroup;
    JTextField gmail;
    JTextField password;

    JButton registerbutton;
    JLabel loginbutton;
    
    Border border;
    Register()
    {
        registerpanel=new JPanel();
        registerpanel.setBackground(new Color(179, 241, 231, 255));
        registerpanel.setLayout(null);

        registerbox=new JPanel();
        registerbox.setBackground(new Color(5, 112, 96, 255));
        registerbox.setLayout(null);
        registerbox.setBounds(500,100,500,600);
        border=BorderFactory.createLineBorder(new Color(0, 0, 0), 3);
        registerbox.setBorder(border);
        registerpanel.add(registerbox);

        registertitle=new JLabel("REGISTER");
        registertitle.setFont(new Font("Segoe UI", Font.BOLD, 30));
        registertitle.setForeground(new Color(0, 0, 0));
        registertitle.setBounds(190,15,150,50);
        registerbox.add(registertitle);

        usernamelabel=new JLabel("Username  :");
        usernamelabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        usernamelabel.setForeground(new Color(0, 0, 0));
        usernamelabel.setBounds(60,140,150,30);
        registerbox.add(usernamelabel);
        username=new JTextField();
        username.setFont(new Font("Segoe UI", Font.BOLD, 15));
        username.setForeground(new Color(0, 0, 0));
        username.setBounds(200,142,200,30);
        registerbox.add(username);


        doblabel=new JLabel("DOF            :");
        doblabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        doblabel.setForeground(new Color(0, 0, 0));
        doblabel.setBounds(60,210,150,30);
        registerbox.add(doblabel);
        dob=new JTextField();
        dob.setFont(new Font("Segoe UI", Font.BOLD, 15));
        dob.setForeground(new Color(0, 0, 0));
        dob.setBounds(200,212,200,30);
        registerbox.add(dob);

        genderlabel=new JLabel("Gender       :");
        genderlabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        genderlabel.setForeground(new Color(0, 0, 0));
        genderlabel.setBounds(60,280,150,30);
        registerbox.add(genderlabel);
        male=new JRadioButton("Male");
        male.setFont(new Font("Segoe UI", Font.BOLD, 20));
        male.setForeground(new Color(0, 0, 0));
        male.setBounds(200,282,100,30);
        male.setOpaque(false);
        male.setFocusable(false);
        registerbox.add(male);
        female=new JRadioButton("Female");
        female.setFont(new Font("Segoe UI", Font.BOLD, 20));
        female.setForeground(new Color(0, 0, 0));
        female.setBounds(300,282,100,30);
        female.setOpaque(false);
        female.setFocusable(false);
        registerbox.add(female);

        gmaillabel=new JLabel("Gmail          :");
        gmaillabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        gmaillabel.setForeground(new Color(0, 0, 0));
        gmaillabel.setBounds(60,350,150,30);
        registerbox.add(gmaillabel);
        gmail=new JTextField();
        gmail.setFont(new Font("Segoe UI", Font.BOLD, 15));
        gmail.setForeground(new Color(0, 0, 0));
        gmail.setBounds(200,352,200,30);
        registerbox.add(gmail);

        passwordlabel=new JLabel("Password    :");
        passwordlabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        passwordlabel.setForeground(new Color(0, 0, 0));
        passwordlabel.setBounds(60,420,150,30);
        registerbox.add(passwordlabel);
        password=new JTextField();
        password.setFont(new Font("Segoe UI", Font.BOLD, 15));
        password.setForeground(new Color(0, 0, 0));
        password.setBounds(200,422,200,30);
        registerbox.add(password);

        gendergroup=new ButtonGroup();
        gendergroup.add(male);
        gendergroup.add(female);

        registerbutton=new JButton("REGISTER");
        registerbutton.setFont(new Font("Segoe UI", Font.BOLD, 20));
        registerbutton.setForeground(new Color(0, 0, 0));
        registerbutton.setBackground(new Color(229, 255, 252));
        registerbutton.setBounds(175,500,150,35);
        registerbutton.setFocusPainted(false);
        registerbox.add(registerbutton);

        loginbutton=new JLabel("Login?");
        loginbutton.setFont(new Font("Segoe UI", Font.BOLD, 20));
        loginbutton.setForeground(new Color(229, 255, 252, 65));
        loginbutton.setBounds(220,540,150,35);
        registerbox.add(loginbutton);






    }
}
