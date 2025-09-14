import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
public class drivenotice extends JFrame implements ActionListener
{
JTextField jtf1,jtf2,jtf3,jtf4,jtf5,jtf6,jtf7,jtf8,jtf9;
JFrame contentPane;
public drivenotice(String n)
{
super(n);
contentPane=new JFrame();
contentPane.setLayout(null);
JLabel j11=new JLabel("DRIVE NOTICE");
j11.setBounds(280,50,450,50);
j11.setFont(new Font("serif",Font.BOLD,20));
contentPane.add(j11);
JLabel j12=new JLabel("Company Name");
j12.setBounds(200,100,350,50);
contentPane.add(j12);
jtf1=new JTextField(15); 
jtf1.setBounds (290,120,150,20);
contentPane.add(jtf1);
JLabel j13=new JLabel("Email ID");
j13.setBounds(200,130,350,50);
contentPane.add(j13);
jtf2=new JTextField(15);
jtf2.setBounds (290,150,150,20);
contentPane.add(jtf2);
JLabel j14=new JLabel("Post");
j14.setBounds(200,160,350,50);
contentPane.add(j14);
jtf3=new JTextField(15); 
jtf3.setBounds (290,180, 150,20);
contentPane.add(jtf3);
JLabel j15=new JLabel("Drive Date");
j15.setBounds(200,190,350,50);
contentPane.add(j15);
jtf4=new JTextField(15); 
jtf4.setBounds (290,210,150,20);
contentPane.add(jtf4);
JLabel j16=new JLabel("Contact");
j16.setBounds(200,220,350,50);
contentPane.add(j16);
jtf5=new JTextField(16); 
jtf5.setBounds (290,240,150,20);
contentPane.add(jtf5);
JButton jb1=new JButton("Add Drive");
jb1.addActionListener(this);
jb1.setBounds(275,280, 100,50);
contentPane.add(jb1);
contentPane.setSize(790,500);
contentPane.setVisible(true);
JButton jb2=new JButton("Back");
jb2.addActionListener(this);
jb2.setBounds(385,280, 100,50);
contentPane.add(jb2);
contentPane.setSize(790,500);
contentPane.setVisible(true);
}
public void actionPerformed(ActionEvent ae)
{
String s= ae.getActionCommand();
try
{ 
if(s.equals("Add Drive"))
{
Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
Connection con=DriverManager.getConnection("jdbc:odbc:PCMS"," "," ");
String st="INSERT INTO ViewDrive VALUES (?,?,?,?)";
PreparedStatement ps=con.prepareStatement(st);
ps.setString(1,jtf1.getText());
ps.setString(2,jtf2.getText());
ps.setString(3,jtf3.getText());
ps.setString(4,jtf4.getText());
ps.executeUpdate();
con.close();
jtf1.setText("");
jtf2.setText("");
jtf3.setText("");
jtf4.setText("");
JOptionPane.showMessageDialog(this,"Added successfully");
System.out.println("Added");
}
else if(s.equals("Back"))
{
ahome c=new ahome("Welcome");
c.setSize(700,700);
c.setVisible(true);
}
}
catch(Exception e)
{
System.out.println("Error"+e);
}
}
public static void main(String args[])
{
drivenotice a=new drivenotice("drivenotice");
}
}
