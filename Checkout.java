package hotel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Checkout extends JFrame implements ActionListener {

    Choice ccustomer;
    JLabel lblRoom, lblCheckin, lblCheckout;
    JButton checkout, back;

    Checkout() {

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("CHECKOUT");
        heading.setBounds(120, 20, 200, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(heading);

        JLabel lblId = new JLabel("Customer ID");
        lblId.setBounds(30, 80, 100, 20);
        add(lblId);

        ccustomer = new Choice();
        ccustomer.setBounds(150, 80, 150, 25);
        add(ccustomer);

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select number from customer");
            while (rs.next()) {
                ccustomer.add(rs.getString("number"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel room = new JLabel("Room Number");
        room.setBounds(30, 130, 100, 20);
        add(room);

        lblRoom = new JLabel();
        lblRoom.setBounds(150, 130, 150, 20);
        add(lblRoom);

        JLabel checkin = new JLabel("Check-in Time");
        checkin.setBounds(30, 180, 100, 20);
        add(checkin);

        lblCheckin = new JLabel();
        lblCheckin.setBounds(150, 180, 250, 20);
        add(lblCheckin);

        JLabel checkoutTime = new JLabel("Checkout Time");
        checkoutTime.setBounds(30, 230, 100, 20);
        add(checkoutTime);

        lblCheckout = new JLabel(new java.util.Date().toString());
        lblCheckout.setBounds(150, 230, 250, 20);
        add(lblCheckout);

        checkout = new JButton("Checkout");
        checkout.setBounds(30, 300, 120, 30);
        checkout.setBackground(Color.BLACK);
        checkout.setForeground(Color.WHITE);
        checkout.addActionListener(this);
        add(checkout);

        back = new JButton("Back");
        back.setBounds(180, 300, 120, 30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/sixth.jpg"));
        Image i2 = i1.getImage().getScaledInstance(300, 250, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(400, 70, 300, 250);
        add(image);

        ccustomer.addItemListener(e -> loadCustomerDetails());
        loadCustomerDetails();

        setBounds(350, 200, 800, 450);
        setVisible(true);
    }

    private void loadCustomerDetails() {
        try {
            Conn c = new Conn();

            ResultSet rs = c.s.executeQuery(
                    "select room, checkintime from customer where number = '" +
                            ccustomer.getSelectedItem() + "'"
            );

            if (rs.next()) {
                lblRoom.setText(rs.getString("room"));
                lblCheckin.setText(rs.getString("checkintime"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == checkout) {

            String customerId = ccustomer.getSelectedItem();
            String room = lblRoom.getText();

            try {
                Conn c = new Conn();

                c.s.executeUpdate("delete from customer where number = '" + customerId + "'");
                c.s.executeUpdate("update room set availability = 'Available' where roomnumber = '" + room + "'");

                JOptionPane.showMessageDialog(null, "Checkout Done Successfully");

                setVisible(false);
                new Reception();

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == back) {
            setVisible(false);
            new Reception();
        }
    }

    public static void main(String[] args) {
        new Checkout();
    }
}