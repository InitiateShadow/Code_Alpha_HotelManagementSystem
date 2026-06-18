package hotel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;

public class NewCustomer extends JFrame implements ActionListener {

    JComboBox<String> comboId, comboRoom;
    JTextField tfNumber, tfName, tfCountry, tfDeposit;
    JRadioButton male, female;
    JButton add, back;

    NewCustomer() {
        setLayout(null);

        JLabel text = new JLabel("NEW CUSTOMER FORM");
        text.setBounds(100, 20, 300, 30);
        text.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(text);

        JLabel lblId = new JLabel("ID");
        lblId.setBounds(35, 80, 100, 20);
        add(lblId);

        comboId = new JComboBox<>(new String[]{"Passport", "Aadhar Card", "Voter ID", "Driving License"});
        comboId.setBounds(200, 80, 150, 25);
        add(comboId);

        JLabel lblNumber = new JLabel("Number");
        lblNumber.setBounds(35, 120, 100, 20);
        add(lblNumber);

        tfNumber = new JTextField();
        tfNumber.setBounds(200, 120, 150, 25);
        add(tfNumber);

        JLabel lblName = new JLabel("Name");
        lblName.setBounds(35, 160, 100, 20);
        add(lblName);

        tfName = new JTextField();
        tfName.setBounds(200, 160, 150, 25);
        add(tfName);

        JLabel lblGender = new JLabel("Gender");
        lblGender.setBounds(35, 200, 100, 20);
        add(lblGender);

        male = new JRadioButton("Male");
        male.setBounds(200, 200, 70, 25);
        male.setBackground(Color.WHITE);
        add(male);

        female = new JRadioButton("Female");
        female.setBounds(270, 200, 80, 25);
        female.setBackground(Color.WHITE);
        add(female);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);

        JLabel lblCountry = new JLabel("Country");
        lblCountry.setBounds(35, 240, 100, 20);
        add(lblCountry);

        tfCountry = new JTextField();
        tfCountry.setBounds(200, 240, 150, 25);
        add(tfCountry);

        JLabel lblRoom = new JLabel("Room Number");
        lblRoom.setBounds(35, 280, 100, 20);
        add(lblRoom);

        comboRoom = new JComboBox<>();
        comboRoom.setBounds(200, 280, 150, 25);
        add(comboRoom);

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from room where availability = 'Available'");
            while (rs.next()) {
                comboRoom.addItem(rs.getString("roomnumber"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel lblCheckin = new JLabel("Check-in Time");
        lblCheckin.setBounds(35, 320, 100, 20);
        add(lblCheckin);

        Date date = new Date();
        JLabel checkinTime = new JLabel("" + date);
        checkinTime.setBounds(200, 320, 200, 20);
        add(checkinTime);

        JLabel lblDeposit = new JLabel("Deposit");
        lblDeposit.setBounds(35, 360, 100, 20);
        add(lblDeposit);

        tfDeposit = new JTextField();
        tfDeposit.setBounds(200, 360, 150, 25);
        add(tfDeposit);

        add = new JButton("Add");
        add.setBounds(50, 420, 120, 30);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        add(add);

        back = new JButton("Back");
        back.setBounds(200, 420, 120, 30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/fifth.png"));
        Image i2 = i1.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(450, 80, 250, 250);
        add(image);

        getContentPane().setBackground(Color.WHITE);
        setBounds(350, 200, 800, 550);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

if (ae.getSource() == add) {

    String id = (String) comboId.getSelectedItem();
    String number = tfNumber.getText();
    String name = tfName.getText();
    String gender = male.isSelected() ? "Male" : "Female";
    String country = tfCountry.getText();
    String room = (String) comboRoom.getSelectedItem();
    String time = new Date().toString();
    String deposit = tfDeposit.getText();

    try {

        Conn c = new Conn();

        String query1 =
                "insert into customer(document, number, name, gender, country, room, checkintime, deposit) values('"
                        + id + "','"
                        + number + "','"
                        + name + "','"
                        + gender + "','"
                        + country + "','"
                        + room + "','"
                        + time + "','"
                        + deposit + "')";

        String query2 =
                "update room set availability = 'Occupied' where roomnumber = '" + room + "'";

        c.s.executeUpdate(query1);
        c.s.executeUpdate(query2);

        JOptionPane.showMessageDialog(null,
                "Customer Added Successfully");

        setVisible(false);
        new Reception();

    } catch (Exception e) {

        JOptionPane.showMessageDialog(null,
                "Error : " + e.getMessage());

        e.printStackTrace();
    }

    } else if (ae.getSource() == back) {

    setVisible(false);
    new Reception();
    }

}


    public static void main(String[] args) {
        new NewCustomer();
    }
}