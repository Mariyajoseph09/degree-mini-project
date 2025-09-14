import java .awt.event.*;
import java.lang.*;
import javax.swing.*;
import java.sql.*;
import java.awt.*;
import java.util.*;
public class searchuser extends JFrame implements ActionListener
{
JPanel p;
JTextField jtf1;
JLabel j15;
JFrame contentPane;
public searchuser(String n)
{
super(n);
contentPane=new JFrame();
contentPane.setLayout(null);
JLabel j11=new JLabel("SEARCH USER");
j11.setBounds(310,50,550,200);
j11.setFont(new Font("serif",Font.BOLD,20));
contentPane.add(j11);
JLabel j12=new JLabel("Username:");
j12.setBounds(200,200,350,50);
contentPane.add(j12);
jtf1=new JTextField(15); 
jtf1.setBounds (290,220, 150, 20);
contentPane.add(jtf1);
JButton jb1=new JButton("Search");
jb1.addActionListener(this);
jb1.setBounds(275,300, 100,50);
contentPane.add(jb1);
contentPane.setSize(790,500);
contentPane.setVisible(true);
JButton jb2=new JButton("Back");
jb2.addActionListener(this);
jb2.setBounds(385,300, 100,50);
contentPane.add(jb2);
contentPane.setSize(790,500);
contentPane.setVisible(true);
}
public void actionPerformed (ActionEvent ae)
{
String s=ae.getActionCommand();
Vector colname=new Vector();
Vector data=new Vector();
if(s.equals("Search"))
{
try
{
String st=jtf1.getText();
Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
Connection con=DriverManager.getConnection("jdbc:odbc:PCMS","","");
String sql="SELECT*FROM ViewUser WHERE Username=?";
PreparedStatement ps=con.prepareStatement(sql);
ps.setString(1,st);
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
for (int i=1;i<=col;i++)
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
setSize(1400,700);
setVisible(true);
}
catch(Exception e)
{
System.out.println(e);
}
}
else if(s.equals("Back"))
{
ahome c=new ahome("Welcome");
c.setSize(700,700);
c.setVisible(true);
}
}
public static void main(String args[])
{
searchuser a=new searchuser("Search");
}
}


