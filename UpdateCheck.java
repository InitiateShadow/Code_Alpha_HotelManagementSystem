package hotel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateCheck extends JFrame implements ActionListener, ItemListener {

    Choice caadhar;
    JTextField tfroom, tfname, tfcheckin, tfpaid, tfpending;
    JButton check, update, back;

    UpdateCheck() {

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("UPDATE CHECK STATUS");
        heading.setBounds(90, 20, 300, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(heading);

        JLabel lblAadhar = new JLabel("Aadhar No");
        lblAadhar.setBounds(30, 80, 100, 20);
        add(lblAadhar);

        caadhar = new Choice();
        caadhar.setBounds(200, 80, 150, 25);
        caadhar.addItemListener(this);
        add(caadhar);

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select number from customer");

            while (rs.next()) {
                caadhar.add(rs.getString("number"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel lblRoom = new JLabel("Room Number");
        lblRoom.setBounds(30, 120, 100, 20);
        add(lblRoom);

        tfroom = new JTextField();
        tfroom.setBounds(200, 120, 150, 25);
        add(tfroom);

        JLabel lblName = new JLabel("Name");
        lblName.setBounds(30, 160, 100, 20);
        add(lblName);

        tfname = new JTextField();
        tfname.setBounds(200, 160, 150, 25);
        add(tfname);

        JLabel lblCheckin = new JLabel("Check-in Time");
        lblCheckin.setBounds(30, 200, 100, 20);
        add(lblCheckin);

        tfcheckin = new JTextField();
        tfcheckin.setBounds(200, 200, 150, 25);
        add(tfcheckin);

        JLabel lblPaid = new JLabel("Amount Paid");
        lblPaid.setBounds(30, 240, 100, 20);
        add(lblPaid);

        tfpaid = new JTextField();
        tfpaid.setBounds(200, 240, 150, 25);
        add(tfpaid);

        JLabel lblPending = new JLabel("Pending Amount");
        lblPending.setBounds(30, 280, 120, 20);
        add(lblPending);

        tfpending = new JTextField();
        tfpending.setBounds(200, 280, 150, 25);
        add(tfpending);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/nine.jpg"));
        Image i2 = i1.getImage().getScaledInstance(300, 300, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(430, 70, 300, 300);
        add(image);

        check = new JButton("Check");
        check.setBounds(30, 340, 100, 30);
        check.setBackground(Color.BLACK);
        check.setForeground(Color.WHITE);
        check.addActionListener(this);
        add(check);

        update = new JButton("Update");
        update.setBounds(150, 340, 100, 30);
        update.setBackground(Color.BLACK);
        update.setForeground(Color.WHITE);
        update.addActionListener(this);
        add(update);

        back = new JButton("Back");
        back.setBounds(270, 340, 100, 30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        loadCustomerDetails();

        setBounds(350, 180, 800, 480);
        setVisible(true);
    }

    public void itemStateChanged(ItemEvent ie) {
        loadCustomerDetails();
    }

    public void loadCustomerDetails() {

        String aadhar = caadhar.getSelectedItem();

        try {
            Conn c = new Conn();

            ResultSet rs = c.s.executeQuery(
                    "select * from customer where number = '" + aadhar + "'"
            );

            if (rs.next()) {
                tfroom.setText(rs.getString("room"));
                tfname.setText(rs.getString("name"));
                tfcheckin.setText(rs.getString("checkintime"));
                tfpaid.setText(rs.getString("deposit"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == check) {

            try {
                Conn c = new Conn();

                ResultSet rs = c.s.executeQuery(
                        "select price from room where roomnumber = '" + tfroom.getText() + "'"
                );

                if (rs.next()) {
                    int price = Integer.parseInt(rs.getString("price"));
                    int paid = Integer.parseInt(tfpaid.getText());

                    int pending = price - paid;
                    tfpending.setText("" + pending);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == update) {

            String aadhar = caadhar.getSelectedItem();
            String room = tfroom.getText();
            String name = tfname.getText();
            String checkin = tfcheckin.getText();
            String deposit = tfpaid.getText();

            try {
                Conn c = new Conn();

                c.s.executeUpdate(
                        "update customer set room = '" + room + "', name = '" + name +
                                "', checkintime = '" + checkin + "', deposit = '" + deposit +
                                "' where number = '" + aadhar + "'"
                );

                JOptionPane.showMessageDialog(null, "Data Updated Successfully");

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
        new UpdateCheck();
    }
}