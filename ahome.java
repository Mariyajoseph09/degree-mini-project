import java.util.*;
import java.lang.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
public class ahome extends JFrame implements ActionListener
{
JPanel p;
JLabel j11;
JButton jb1,jb2,jb3,jb4;
JFrame contentPane;
public ahome(String n)
{
super(n);
Container contentPane=getContentPane();
contentPane.setLayout(null);
JLabel j11=new JLabel(" PLACEMENTS MANAGEMENT SYSTEM");
j11.setBounds(50,20,600,100);
j11.setFont(new Font("serif",Font.BOLD,20));
contentPane.add(j11);
JButton jb1=new JButton("VIEW USERS");
jb1.addActionListener(this);
jb1.setBounds(170,100,100,50);
contentPane.add(jb1);
contentPane.setSize(790,500);
contentPane.setVisible(true);
JButton jb2=new JButton("DRIVE NOTICE");
jb2.addActionListener(this);
jb2.setBounds(170,200, 100,50);
contentPane.add(jb2);
contentPane.setSize(790,500);
contentPane.setVisible(true);
JButton jb3=new JButton("SEARCH USER");
jb3.addActionListener(this);
jb3.setBounds(170,300,100,50);
contentPane.add(jb3);
contentPane.setSize(790,500);
contentPane.setVisible(true);
JButton jb4=new JButton("LOGOUT");
jb4.addActionListener(this);
jb4.setBounds(170,400,100,50);
contentPane.add(jb4);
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
if(s.equals("VIEW USERS"))
{
try
{
Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
Connection con=DriverManager.getConnection("jdbc:odbc:PCMS"," "," ");
String sql="SELECT * FROM ViewUser";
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
else if(s.equals("DRIVE NOTICE"))
{
drivenotice c=new drivenotice("next");
}
else if(s.equals("SEARCH USER"))
{
searchuser e=new searchuser("next");
}
else if(s.equals("LOGOUT"))
{
adminlogin f=new adminlogin("next");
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
ahome a=new ahome("Welcome");
a.setSize(500,500);
a.setVisible(true);
}
}
