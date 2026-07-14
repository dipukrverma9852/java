import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
class LoginS1 extends JFrame
{
JLabel l1,l2,l3,l4;
JTextField t1;
JPasswordField t2;
JButton b1,b2,b3,b5;
LoginS1(String s1)
{
super(s1);
}
LoginS1()
{

}
void setComponents()
{
Cursor c1=new Cursor(Cursor.HAND_CURSOR);
Font f1=new Font("Times New Roman",Font.BOLD,28);
l1=new JLabel("welcome to dipu");
l1.setFont(f1);
l1.setForeground(Color.RED);
l2=new JLabel("UserNAme");
l3=new JLabel("Password");
l4=new JLabel();
t1=new JTextField();
t2=new JPasswordField();
b1=new JButton("Login");
b1.setCursor(c1);
b5=new JButton("AutoFill");
b2=new JButton("Clear");
b3=new JButton("Add");
setLayout(null);
add(l1);
add(l2);
add(l3);
add(l4);
add(t1);
add(t2);
add(b1);
add(b2);
add(b3);
add(b5);
l1.setBounds(100,50,300,30);
l2.setBounds(100,200,100,30);
l3.setBounds(100,350,100,30);
l4.setBounds(100,550,100,30);
t1.setBounds(350,200,100,30);
t2.setBounds(350,350,100,30);
b1.setBounds(200,450,100,30);
b2.setBounds(400,450,100,30);
b3.setBounds(500,550,100,30);
b5.setBounds(400,550,100,30);
b1.addActionListener(new Log());
b2.addActionListener(new Clear());
b5.addActionListener(new AutoFill());
b3.addActionListener(new Add());
}
public static void main(String []args)
{
LoginS1 s1=new LoginS1("welcome To Dipu Singh Kushwaha");
s1.setVisible(true);
s1.setSize(700,700);
s1.setComponents();
s1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
}
class Log implements ActionListener
{
public void actionPerformed(ActionEvent e1){
String s1=t1.getText();
String s2=t2.getText();
if(s1.equals("coding")&& s2.equals("sekho"))
{
JOptionPane.showMessageDialog(null,"LOgin SuccessFul");
l4.setText("Login SuccessFul");
}
else {
//l4.setText("login Unsuccessful");
JOptionPane.showMessageDialog(null,"LOgin UnSuccessFul");
}
}
}
class Clear implements ActionListener
{
public void actionPerformed(ActionEvent e1)
{
t1.setText(" ");
t2.setText(" ");
}
}
class AutoFill implements ActionListener
{
public void actionPerformed(ActionEvent e1)
{
t1.setText("dipu");
t2.setText("kumar");
}
}

class Add implements ActionListener
{
public void actionPerformed(ActionEvent e1)
{
try
{
int a=Integer.parseInt(t1.getText());
int b=Integer.parseInt(t2.getText());
int c=a+b;
l4.setText("Addition is "+c);
}
catch(Exception e2)
{
l4.setText("please enter a number only");
}
}
}
}