import java.lang.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
public class userregistration extends JFrame implements ActionListener
{
JTextField j1;
JLabel l1;
JPasswordField pf1;
JFrame contentPane;
JTextField text1,text2,text3,text4,text5,text6,text7,text8;
public userregistration(String n)
{
super(n);
Container contentPane=getContentPane();
contentPane.setLayout(null);
l1=new JLabel();
JLabel title=new JLabel("User Registration");
title.setFont(new Font("Serif",Font.BOLD,22));
contentPane.add(title);
title.setBounds(190,100,450,50);
JLabel label1=new JLabel("Username");
label1.setBounds(100,160,100,20);
contentPane.add(label1);
text1=new JTextField();
text1.setBounds(200,160,160,20);
contentPane.add(text1);
JLabel label2=new JLabel("Password");
label2.setBounds(100,190,100,20);
contentPane.add(label2);
text2=new JTextField();
text2.setBounds(200,190,160,20);
contentPane.add(text2);
JLabel label3=new JLabel("Email ID");
label3.setBounds(100,220,100,20);
contentPane.add(label3);
text3=new JTextField();
text3.setBounds(200,220,160,20);
contentPane.add(text3);
JLabel label4=new JLabel("DOB");
label4.setBounds(100,250,100,20);
contentPane.add(label4);
text4=new JTextField();
text4.setBounds(200,250,160,20);
contentPane.add(text4);
JLabel label5=new JLabel("Gender");
label5.setBounds(100,280,100,20);
contentPane.add(label5);
text5=new JTextField();
text5.setBounds(200,280,160,20);
contentPane.add(text5);
JLabel label6=new JLabel("Branch");
label6.setBounds(100,310,100,20);
contentPane.add(label6);
text6=new JTextField();
text6.setBounds(200,310,160,20);
contentPane.add(text6);
JLabel label7=new JLabel("Aggregate");
label7.setBounds(100,340,100,20);
contentPane.add(label7);
text7=new JTextField();
text7.setBounds(200,340,160,20);
contentPane.add(text7);
JLabel label8=new JLabel("Mobile Number");
label8.setBounds(100,370,100,20);
contentPane.add(label8);
text8=new JTextField();
text8.setBounds(200,370,160,20);
contentPane.add(text8);
JButton b1=new JButton("Register");
b1.addActionListener(this);
b1.setBounds(100,400,100,50);
contentPane.add(b1);
JButton b2=new JButton("Clear form");
b2.addActionListener(this);
b2.setBounds(200,400,100,50);
contentPane.add(b2);
JButton b3=new JButton("Next");
b3.addActionListener(this);
b3.setBounds(300,400,100,50);
contentPane.add(b3);
}
public void actionPerformed(ActionEvent ae)
{
String s=ae.getActionCommand();
try
{
if(s.equals("Register"))
{
Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
Connection con=DriverManager.getConnection("jdbc:odbc:PCMS"," "," ");
String st="INSERT INTO ViewUser VALUES (?,?,?,?,?,?,?,?)";
PreparedStatement ps=con.prepareStatement(st);
ps.setString(1,text1.getText());
ps.setString(2,text2.getText());
ps.setString(3,text3.getText());
ps.setString(4,text4.getText());
ps.setString(5,text5.getText());
ps.setString(6,text6.getText());
ps.setString(7,text7.getText());
ps.setString(8,text8.getText());
ps.executeUpdate();
con.close();
text1.setText("");
text2.setText("");
text3.setText("");
text4.setText("");
text5.setText("");
text6.setText("");
text7.setText("");
text8.setText("");
JOptionPane.showMessageDialog(this,"Registered successfully");
System.out.println("Registered");
}
else if(s.equals("Clear form"))
{
userregistration.main(new String[]{});
contentPane.dispose();
}
else if(s.equals("Next"))
{
userlogin a=new userlogin("user");
}
}
catch(Exception e)
{
System.out.println("Error"+e);
}
}
public static void main(String args[]) 
{
userregistration c1=new userregistration("PLACEMENT MANAGEMENT SYSTEM");
c1.setSize(500,500);
c1.setVisible(true);
}
}