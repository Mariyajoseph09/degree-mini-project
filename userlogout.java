import java.util.*;
import java.lang.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
public class userlogout extends JFrame implements ActionListener
{
JPanel p;
JButton jb1,jb2; 
JFrame contentPane;
public userlogout(String n)
{
super(n);
contentPane=new JFrame();
contentPane.setLayout(null);
JButton jb1=new JButton("View Drives");
jb1.addActionListener(this);
jb1.setBounds(400,200,100,50);
contentPane.add(jb1);
contentPane.setSize(790,500);
contentPane.setVisible(true);
JButton jb2=new JButton("Logout");
jb2.addActionListener(this);
jb2.setBounds(400,300, 100,50);
contentPane.add(jb2);
contentPane.setSize(790,500);
contentPane.setVisible(true);
}
public void actionPerformed (ActionEvent ae)
{
String s=ae.getActionCommand();
Vector colname= new Vector();
Vector data= new Vector();
try
{
if(s.equals("View Drives"))
{
try
{
Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
Connection con=DriverManager.getConnection("jdbc:odbc:PCMS"," "," ");
String sql="SELECT * FROM ViewDrive";
PreparedStatement ps=con.prepareStatement(sql);
ResultSet rs=ps.executeQuery();
ResultSetMetaData md=rs.getMetaData();
int col=md.getColumnCount();
for(int i=1;i<=col;i++)
{
colname.addElement(md.getColumnName(i));
}
while(rs.next())
{
Vector row=new Vector(col);
for(int i=1;i<=col;i++)
{
row.addElement(rs.getObject(i));
}
data.addElement(row);
}
JTable table=new JTable(data,colname);
JScrollPane sp=new JScrollPane(table);
p=new JPanel();
setContentPane(p);
p.setLayout(new BorderLayout());
p.add(sp);
setSize(700,700);
setVisible(true);
}
catch(Exception e)
{
System.out.println(e);
}
}
else if(s.equals("Logout"))
{
userlogin f=new userlogin("next");
JFrame g = new JFrame();
}
}
catch (Exception e)
{
System.out.println(e);
}
}
public static void main(String args[])
{
userlogout a=new userlogout("logout");
a.setSize(500,500);
a.setVisible(false);
}
}






