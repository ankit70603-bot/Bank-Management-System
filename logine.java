package Bank.management.systm;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;


public class logine extends JFrame implements ActionListener {
    JLabel label1,lable2,label3;
    JTextField textField2;
    JPasswordField passwordField3;
    JButton button1,button2,button3;

    logine(){

        super("Bank management System");

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icon/bank.png."));
        Image i2=i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(350,10,100,100);
        add(image);
        ImageIcon i4=new ImageIcon(ClassLoader.getSystemResource("icon/card.png"));
        Image i5=i4.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i6=new ImageIcon(i5);
        JLabel iimage=new JLabel(i6);
        iimage.setBounds(650,350,100,100);
        add(iimage);

        label1=new JLabel("WELCOME TO ATM");
        label1.setForeground(Color.white);
        label1.setFont(new Font("Avantgarda",Font.BOLD,40));
        label1.setBounds(230,125,450,40);
        add(label1);
        lable2=new JLabel("Card No");
        lable2.setFont(new Font("railway",Font.BOLD,30));
        lable2.setForeground(Color.WHITE);
        lable2.setBounds(150,190,375,30);
        add(lable2);
        textField2=new JTextField(15);
        textField2.setBounds(325,190,230,30);
        textField2.setFont(new Font("area",Font.BOLD,14));
        add(textField2);

        label3=new JLabel("PIN NO");
        label3.setFont(new Font("rodbus",Font.BOLD,30));
        label3.setForeground(Color.white);
        label3.setBounds(150,250,375,30);
        add(label3);
        passwordField3=new JPasswordField(15);
        passwordField3.setBounds(325,250,230,30);
        passwordField3.setFont(new Font("area",Font.BOLD,14));
        add(passwordField3);
        button1=new JButton("SING IN");

        button1.setFont(new Font("area",Font.BOLD,14));
        button1.setForeground(Color.WHITE);
        button1.setBackground(Color.BLACK);
        button1.setBounds(300,300,100,30);
        button1.addActionListener(this);
        add(button1);
        button2=new JButton("CLEAR");
        button2.setFont(new Font("area",Font.BOLD,14));
        button2.setForeground(Color.WHITE);
        button2.setBackground(Color.BLACK);
        button2.setBounds(430,300,100,30);
        button2.addActionListener(this);
        add(button2);
        button3=new JButton("SING UP");
        button3.setFont(new Font("aer",Font.BOLD,14));
        button3.setForeground(Color.WHITE);
        button3.setBackground(Color.BLACK);
        button3.setBounds(300,350,250,30);
        button3.addActionListener(this);
        add(button3);

        ImageIcon iii1=new ImageIcon(ClassLoader.getSystemResource("icon/backpg.png"));
        Image iii2=iii1.getImage().getScaledInstance(850,480,Image.SCALE_DEFAULT);
        ImageIcon iii3=new ImageIcon(iii2);
        JLabel iiimage=new JLabel(iii3);
        iiimage.setBounds(0,0,850,480);
        add(iiimage);

        setLayout(null);
setSize(850,480);
setLocation(450,200);
setUndecorated(true);
setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource()==button1){
                Con c=new Con();
                String cardno=textField2.getText();
                String pin=passwordField3.getText();
                String q="select*from loing where card_no='"+cardno+"' and pin='"+pin+"'";
                ResultSet resultSet=c.statement.executeQuery(q);
                if (resultSet.next()){
                    setVisible(false);
                    new main_Class(pin);
                }else {
                    JOptionPane.showMessageDialog(null,"incorrect card No,Incorrect Pin");
                }
            } else if (e.getSource()==button2) {
                textField2.setText("");
                passwordField3.setText("");
                
            } else if (e.getSource()==button3) {
                new singup("");
                setVisible(false);
            }

        }
        catch (Exception E){
            E.printStackTrace();
        }

    }

    public static void main(String[] args) {

new logine();
    }
}
