import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
public class home extends JFrame implements ActionListener
{
JLabel j15;
JFrame contentPane;
public home(String n)
{
super(n);
contentPane=new JFrame();
contentPane.setLayout(null);
JLabel j11=new JLabel(" PLACEMENTS MANAGEMENT SYSTEM");
j11.setBounds(180,10,600,100);
j11.setFont(new Font("serif", Font. BOLD,25));
contentPane.add(j11);
JLabel j12=new JLabel("WELCOME");
j12.setBounds(350,110,450,50);
j12.setFont(new Font("serif", Font. BOLD,20));
contentPane.add(j12);
JButton jb1=new JButton("Admin login");
jb1.addActionListener(this);
jb1.setBounds(350,200,100,50);
contentPane.add(jb1);
contentPane.setSize(790,500);
contentPane.setVisible(true);
JButton jb2=new JButton("User login");
jb2.addActionListener(this);
jb2.setBounds(350,300, 100,50);
contentPane.add(jb2);
contentPane.setSize(790,500);
contentPane.setVisible(true);
JButton jb3=new JButton("User Registration");
jb3.addActionListener(this);
jb3.setBounds(350,400, 100,50);
contentPane.add(jb3);
contentPane.setSize(790,500);
contentPane.setVisible(true);
}
public void actionPerformed (ActionEvent ae)
{
String s=ae.getActionCommand();
try
{
if(s.equals("Admin login"))
{
adminlogin b=new adminlogin("admin");
}
else if(s.equals("User login"))
{
userlogin c=new userlogin("user");
}
 if(s.equals("User Registration"))
{
userregistration d=new userregistration("register");
d.setSize(700,700);
d.setVisible(true);
}
}
catch (Exception e)
{
System.out.println("Error"+e);
}
}
public static void main(String args[])
{
 home a= new home("home");
}
}



