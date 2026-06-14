package Bank.management.systm;
import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class singup extends JFrame implements ActionListener {
    JRadioButton r1, r2, m1, m2, m3;
    JButton next;
    JTextField textName, textFname, textEmail, textAdd, textcity, levale, textState, textPin;
    JDateChooser dateChooser;
    Random ram = new Random();
    long first4 = (ram.nextLong() % 9000) + 10000;
    String first = " " + Math.abs(first4);

    singup(String formno) {
        super("APPLICATION FROM");
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png."));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(25, 10, 100, 100);
        add(image);
        JLabel label1 = new JLabel("APPLICATION FROM NO" + first);
        label1.setBounds(160, 20, 600, 40);
        label1.setFont(new Font("gafw", Font.BOLD, 38));
        add(label1);
        JLabel label2 = new JLabel("Page 1");
        label2.setFont(new Font("tfffr", Font.BOLD, 22));
        label2.setBounds(330, 70, 600, 30);
        add(label2);
        JLabel label3 = new JLabel("Personal Details");
        label3.setFont(new Font("gff6", Font.BOLD, 22));
        label3.setBounds(290, 90, 600, 30);
        add(label3);
        JLabel labelName = new JLabel("Name");
        labelName.setFont(new Font("hsgfku", Font.BOLD, 23));
        labelName.setBounds(100, 190, 100, 30);
        add(labelName);
        textName = new JTextField();
        textName.setFont(new Font("asds", Font.BOLD, 14));
        textName.setBounds(300, 195, 400, 30);
        add(textName);
        JLabel labelFName = new JLabel("father S'Name");
        labelFName.setFont(new Font("hsgfku", Font.BOLD, 23));
        labelFName.setBounds(100, 240, 200, 30);
        add(labelFName);
        textFname = new JTextField();
        textFname.setFont(new Font("asds", Font.BOLD, 14));
        textFname.setBounds(300, 240, 400, 30);
        add(textFname);
        JLabel DOB = new JLabel("Date of Birth");
        DOB.setFont(new Font("edsbd", Font.BOLD, 23));
        DOB.setBounds(100, 340, 200, 30);
        add(DOB);
        dateChooser = new JDateChooser();
        dateChooser.setForeground(new Color(105, 105, 105));
        dateChooser.setBounds(300, 340, 400, 30);
        add(dateChooser);
        JLabel jLabelg = new JLabel("Gender");
        jLabelg.setFont(new Font("dgf", Font.BOLD, 23));
        jLabelg.setBounds(100, 290, 200, 20);
        add(jLabelg);
        r1 = new JRadioButton("MALE");
        r1.setFont(new Font("gdytds", Font.BOLD, 14));
        r1.setBackground(new Color(222, 225, 228));
        r1.setBounds(300, 290, 80, 30);
        add(r1);
        r2 = new JRadioButton("FEMALE");
        r2.setFont(new Font("vdff", Font.BOLD, 14));
        r2.setBackground(new Color(222, 225, 228));
        r2.setBounds(450, 290, 90, 30);
        add(r2);
        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(r1);
        buttonGroup.add(r2);

        JLabel jLabelEmail = new JLabel("Email address");
        jLabelEmail.setFont(new Font("bjbhv", Font.BOLD, 20));
        jLabelEmail.setBounds(100, 390, 200, 30);
        add(jLabelEmail);
        textEmail = new JTextField();
        textEmail.setFont(new Font("fgy6", Font.BOLD, 14));
        textEmail.setBounds(300, 390, 400, 30);
        add(textEmail);
        JLabel jLabelMs = new JLabel("Marital status");
        jLabelMs.setFont(new Font("fdg", Font.BOLD, 20));
        jLabelMs.setBounds(100, 440, 200, 30);
        add(jLabelMs);
        m1 = new JRadioButton("marred");
        m1.setBounds(300, 440, 100, 30);
        m1.setBackground(new Color(222, 255, 228));
        m1.setFont(new Font("gfrty", Font.BOLD, 14));
        add(m1);
        m2 = new JRadioButton("unmarred");
        m2.setBounds(450, 440, 100, 30);
        m2.setBackground(new Color(222, 255, 228));
        m2.setFont(new Font("rgdgf", Font.BOLD, 14));
        add(m2);
        m3 = new JRadioButton("other");
        m3.setBounds(635, 440, 100, 30);
        m3.setBackground(new Color(222, 255, 228));
        m3.setFont(new Font("fghgf", Font.BOLD, 14));
        add(m3);
        ButtonGroup buttonGroup1 = new ButtonGroup();
        buttonGroup1.add(m1);
        buttonGroup1.add(m2);
        buttonGroup1.add(m3);

        JLabel labelAdd = new JLabel("Address");
        labelAdd.setFont(new Font("fdg", Font.BOLD, 20));
        labelAdd.setBounds(100, 490, 200, 30);
        add(labelAdd);
        textAdd = new JTextField();
        textAdd.setFont(new Font("sddgd", Font.BOLD, 14));
        textAdd.setBounds(300, 490, 400, 30);
        add(textAdd);
        JLabel labelCity = new JLabel("City");
        labelCity.setFont(new Font("fdg", Font.BOLD, 20));
        labelCity.setBounds(100, 540, 200, 30);
        add(labelCity);
        textcity = new JTextField();
        textcity.setFont(new Font("sddgd", Font.BOLD, 14));
        textcity.setBounds(300, 540, 400, 30);
        add(textcity);
        JLabel labelPin = new JLabel("Pin code");
        labelPin.setFont(new Font("fdg", Font.BOLD, 20));
        labelPin.setBounds(100, 590, 200, 30);
        add(labelPin);
        textPin = new JTextField();
        textPin.setFont(new Font("sddgd", Font.BOLD, 14));
        textPin.setBounds(300, 590, 400, 30);
        add(textPin);
        JLabel lavelstate = new JLabel("State");
        lavelstate.setFont(new Font("fdg", Font.BOLD, 20));
        lavelstate.setBounds(100, 640, 200, 30);
        add(lavelstate);
        textState = new JTextField();


       textState.setFont(new Font("jbvjc", Font.BOLD, 14));
            textState.setBounds(300, 640, 400, 30);
            add(textState);
            next = new JButton("next");
            next.setFont(new Font("bdj", Font.BOLD, 14));
            next.setBackground(Color.BLACK);
            next.setForeground(Color.WHITE);
            next.setBounds(620, 710, 80, 30);
            next.addActionListener(this);
            add(next);
            getContentPane().setBackground(new Color(222, 255, 228));
            setLayout(null);
            setSize(850, 800);
            setLocation(360, 40);
            setVisible(true);
        }
        public void actionPerformed(ActionEvent e){
            String formno=first;
            String name=textName.getText();
            String fname=textFname.getText();
            String dob=((JTextField)dateChooser.getDateEditor().getUiComponent()).getText();
            String gender=null;
            if (r1.isSelected()){
                gender="Male";
            } else if (r2.isSelected()) {
                gender="female";

            }
            String email=textEmail.getText();
            String marital=null;
            if (m1.isSelected()){
            marital="Marred";

        } else if (m2.isSelected()) {
            marital="Unmarred";
        } else if (m3.isSelected()) {
            marital = "other";
        }
        String address=textAdd.getText();
        String city=textcity.getText();
        String pin=textPin.getText();
        String state=textState.getText();
        try {
            if (textName.getText().equals("")){
                JOptionPane.showMessageDialog(null,"Fill all the fields");
            }else {
                Con con1=new Con();
                String q="INSERT INTO singup VALUES('"+formno+"','"+name+"','"+fname+"','"+dob+"','"+gender+"','"+email+"'," +
                        "'"+marital+"','"+address+"','"+city+"','"+pin+"','"+state+"')";
                con1.statement.executeUpdate(q);
                new singup1(first);
                setVisible(false);
            }

        }catch (Exception E){
            E.printStackTrace();
        }

    }

    public static void main(String[] args) {
new singup("");
    }
    }



