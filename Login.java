import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class Login {
    JPanel loginpanel;
    JPanel loginbox;
    JLabel logintitle;
    JLabel usernamelabel;
    JLabel passwordlabel;
    JTextField username;
    JPasswordField password;
    JButton loginbutton;
    JLabel registerbutton;
    Border border;
    Login()
    {
        loginpanel=new JPanel();
       loginpanel.setBackground(new Color(179, 241, 231, 255));
       loginpanel.setLayout(null);

       loginbox=new JPanel();
       loginbox.setBackground(new Color(80, 136, 177, 255));
       loginbox.setLayout(null);
       loginbox.setBounds(500,100,500,600);
       border=BorderFactory.createLineBorder(new Color(0, 0, 0), 3);
       loginbox.setBorder(border);
       loginpanel.add(loginbox);

       logintitle=new JLabel("LOGIN");
       logintitle.setFont(new Font("Segoe UI", Font.BOLD, 30));
       logintitle.setForeground(new Color(0, 0, 0));
       logintitle.setBounds(205,15,100,50);
       loginbox.add(logintitle);

       usernamelabel=new JLabel("Username  :");
       usernamelabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
       usernamelabel.setForeground(new Color(0, 0, 0));
       usernamelabel.setBounds(60,150,150,30);
       loginbox.add(usernamelabel);
       username=new JTextField();
       username.setFont(new Font("Segoe UI", Font.BOLD, 15));
       username.setForeground(new Color(0, 0, 0));
       username.setBounds(200,152,200,30);
       loginbox.add(username);

        passwordlabel=new JLabel("Password    :");
       passwordlabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
       passwordlabel.setForeground(new Color(0, 0, 0));
       passwordlabel.setBounds(60,250,150,30);
       loginbox.add(passwordlabel);
       password=new JPasswordField();
       password.setFont(new Font("Segoe UI", Font.BOLD, 15));
       password.setForeground(new Color(0, 0, 0));
       password.setBounds(200,252,200,30);
       loginbox.add(password);

       loginbutton=new JButton("LOGIN");
       loginbutton.setFont(new Font("Segoe UI", Font.BOLD, 20));
       loginbutton.setForeground(new Color(0, 0, 0));
       loginbutton.setBackground(new Color(229, 255, 252));
       loginbutton.setBounds(175,350,150,35);
       loginbutton.setFocusPainted(false);
       loginbox.add(loginbutton);

       registerbutton=new JLabel("Register?");
       registerbutton.setFont(new Font("Segoe UI", Font.BOLD, 20));
       registerbutton.setForeground(new Color(229, 255, 252, 65));
       registerbutton.setBounds(210,390,150,35);
       loginbox.add(registerbutton);






    }
}
