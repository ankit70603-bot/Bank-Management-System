package Bank.management.systm;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class BalanceEnqury extends JFrame implements ActionListener {
    JLabel l1;
    JButton b1,b2;
    String pin;
    BalanceEnqury(String pin){
        this.pin=pin;
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icon/atm.png"));
        Image i2=i1.getImage().getScaledInstance(1550,850,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel l3=new JLabel(i3);
        l3.setBounds(0,0,1550,830);
        add(l3);
        JLabel l1=new JLabel("YOUR CURRENT BALANCE IS RS");
        l1.setForeground(Color.WHITE);
        l1.setFont(new Font("sc",Font.BOLD,16));
        l1.setBounds(430,180,700,35);
        l3.add(l1);
        JLabel l2=new JLabel();
        l2.setForeground(Color.WHITE);
        l2.setFont(new Font("wd",Font.BOLD,16));
        l2.setBounds(430,220,400,35);
        l3.add(l2);
        b1=new JButton("BACK");
        b1.setBounds(700,406,150,35);
        b1.setBackground(new Color(65,125,128));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        l3.add(b1);
        int balance=0;
        try {
            Con c=new Con();
            ResultSet resultSet=c.statement.executeQuery("select * from bank where pin='"+pin+"'");
            while (resultSet.next()){
                if (resultSet.getString("type").equals("Deposit")){
                    balance +=Integer.parseInt(resultSet.getString("amount"));
                }else {
                    balance -=Integer.parseInt(resultSet.getString("amount"));
                }
            }
        }catch (Exception E){
            E.printStackTrace();
        }
        l2.setText(""+balance);
        setLayout(null);
        setSize(1550,1080);
        setLocation(0,0);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
setVisible(false);
new main_Class(pin);
    }

    public static void main(String[] args) {
        new BalanceEnqury("");
    }
}
