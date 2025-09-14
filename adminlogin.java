import java.lang.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
public class adminlogin extends JFrame implements ActionListener
{
JTextField jtf1;
JLabel j15;
JPasswordField jtf2;
JFrame contentPane;
public adminlogin(String n)
{
super(n);
contentPane=new JFrame();
contentPane.setLayout(null);

JLabel j11=new JLabel("PLACEMENT  MANAGEMENT SYSTEM");

j11.setBounds(180, 10,450,50);
j11.setFont(new Font("serif", Font. BOLD,20));

contentPane.add(j11);

JLabel j12=new JLabel("ADMIN LOGIN");

j12.setBounds(310,70,450,50);

contentPane.add(j12);

JLabel j13=new JLabel("Username");

j13.setBounds(200,155,350,50);

contentPane.add(j13);

jtf1=new JTextField(15); 
jtf1.setBounds (290,170, 150, 20);

contentPane.add(jtf1);

JLabel j14=new JLabel("password");

j14.setBounds(200,207,250,70);

contentPane.add(j14);

jtf2=new JPasswordField(15);

jtf2.setBounds (290,235,150,20);

contentPane.add(jtf2);

JLabel j15=new JLabel("wrong password");

j15.setBounds(300,80,300,55);

contentPane.add(j15);

j15.setVisible(false);

JButton jb1=new JButton("Login");

jb1.addActionListener(this);

jb1.setBounds(275,300,100,50);
contentPane.add(jb1);

contentPane.setSize(790,500);

contentPane.setVisible(true);

JButton jb2=new JButton("Back");

jb2.addActionListener(this);

jb2.setBounds(385,300,100,50);
contentPane.add(jb2);

contentPane.setSize(790,500);

contentPane.setVisible(true);
}
public void actionPerformed (ActionEvent ae)
{
String u1="",p1="";
String s=ae.getActionCommand();
System.out.println(s);
String u=jtf1.getText();
String p=jtf2.getText();
try
{
Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
Connection con=DriverManager.getConnection("jdbc:odbc:PCMS"," ","");
String st="Select * from LOGIN where UserName=?";
PreparedStatement ps=con.prepareStatement(st);
ps.setString(1,u);
ResultSet rs=ps.executeQuery();
while(rs.next())
{
u1=rs.getString("Username");
p1=rs.getString("password");
if(s.equals("Login"))
{
if(u1.equals(u)&&p1.equals(p))
{
JFrame f = new JFrame();
JOptionPane.showMessageDialog(f,"Login Successfully");
ahome.main(new String[]{});
contentPane.dispose();
}
}
}
/*else if
{
System.out.println("WRONG PASSWORD");
}*/
 if(s.equals("Back"))
{

home a=new home("home");
a.setSize(100,100);
a.setVisible(false);
}
}

catch(Exception e)
{
System.out.println("Error"+e);
}
}
public static void main(String args[])
{
adminlogin a=new adminlogin("LOGIN");
}
}



