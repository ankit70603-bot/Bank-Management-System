package Bank.management.systm;

import javax.swing.*;
import javax.xml.transform.Result;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class withdrawl extends JFrame implements ActionListener {
    String pin;
    TextField textField;
    JButton b1,b2;
    withdrawl(String pin){
            this.pin=pin;
            ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icon/atm.png"));
            Image i2=i1.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
            ImageIcon i3=new ImageIcon(i2);
            JLabel l3=new JLabel(i3);
            l3.setBounds(0,0,1550,830);
            add(l3);
            JLabel l1=new JLabel("MAXIMUM WITHDRAWL  IS RS.10,000");
            l1.setForeground(Color.RED);
            l1.setFont(new Font("hsgd",Font.BOLD,16));
            l1.setBounds(460,180,700,35);
            l3.add(l1);
            JLabel l2=new JLabel("PLEASE ENTER YOUR AMOUNT");
            l2.setForeground(Color.RED);
            l2.setFont(new Font("hsgd",Font.BOLD,16));
            l2.setBounds(460,220,400,35);
            l3.add(l2);
            textField =new TextField();
            textField.setBackground(new Color(65,125,128));
            textField.setForeground(Color.WHITE);
            textField.setBounds(460,260,230,25);
            textField.setFont(new Font("sd",Font.BOLD,22));
            l3.add(textField);
            b1=new JButton("WITHDRAW");
            b1.setBounds(700,362,150,35);
            b1.setBackground(new Color(65,125,128));
            b1.setForeground(Color.WHITE);
           b1.addActionListener(this);
            l3.add(b1);
            b2=new JButton("BACK");
            b2.setBounds(700,406,150,35);
            b2.setBackground(new Color(65,125,128));
            b2.setForeground(Color.WHITE);
           b2.addActionListener(this);
            l3.add(b2);
            setLayout(null);
            setSize(1550,850);
            setLocation(0,0);

            setVisible(true);




        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource()==b1) {
                    try {
                            String amount = textField.getText();
                            Date date = new Date();
                            if (textField.getText().equals("")) {
                                    JOptionPane.showMessageDialog(null, "PEASE ENTER THE AMOUNT YOU WENT TO WITHRAWL");
                            } else {
                                    Con c = new Con();
                                    ResultSet resultSet = c.statement.executeQuery("select * from bank where pin ='" + pin + "'");
                                    int balance = 0;
                                    while (resultSet.next()) {
                                            if (resultSet.getString("type").equals("Deposit")) {
                                                    balance += Integer.parseInt(resultSet.getString("amount"));

                                            } else {
                                                    balance -= Integer.parseInt(resultSet.getString(amount));
                                            }
                                    }
                                    if (balance < Integer.parseInt(amount)) {
                                            JOptionPane.showMessageDialog(null, "Insuffient balance");
                                            return;
                                    }
                                    c.statement.executeUpdate("insert into bank values('" + pin + "','" + date + "','withdrawl','" + amount + "')");
                                    JOptionPane.showMessageDialog(null, "Rs." + amount + "Debited successfully");
                                    setVisible(false);
                                    new main_Class(pin);
                            }

                    } catch (Exception E) {
                            E.printStackTrace();
                    }
            } else if (e.getSource()==b2) {
                    setVisible(false);
                    new main_Class(pin);

            }
        }


        public static void main(String[] args) {
        new withdrawl("");
    }
}
