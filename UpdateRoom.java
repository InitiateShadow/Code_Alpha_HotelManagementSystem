package hotel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateRoom extends JFrame implements ActionListener, ItemListener {

    Choice croom;
    JTextField tfAvailability, tfCleaningStatus, tfPrice, tfBedType;
    JButton update, back;

    UpdateRoom() {

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("UPDATE ROOM STATUS");
        heading.setBounds(90, 20, 300, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(heading);

        JLabel lblRoom = new JLabel("Room Number");
        lblRoom.setBounds(30, 80, 120, 20);
        add(lblRoom);

        croom = new Choice();
        croom.setBounds(200, 80, 150, 25);
        croom.addItemListener(this);
        add(croom);

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select roomnumber from room");

            while (rs.next()) {
                croom.add(rs.getString("roomnumber"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel lblAvailability = new JLabel("Availability");
        lblAvailability.setBounds(30, 130, 120, 20);
        add(lblAvailability);

        tfAvailability = new JTextField();
        tfAvailability.setBounds(200, 130, 150, 25);
        add(tfAvailability);

        JLabel lblCleaning = new JLabel("Cleaning Status");
        lblCleaning.setBounds(30, 180, 120, 20);
        add(lblCleaning);

        tfCleaningStatus = new JTextField();
        tfCleaningStatus.setBounds(200, 180, 150, 25);
        add(tfCleaningStatus);

        JLabel lblPrice = new JLabel("Price");
        lblPrice.setBounds(30, 230, 120, 20);
        add(lblPrice);

        tfPrice = new JTextField();
        tfPrice.setBounds(200, 230, 150, 25);
        add(tfPrice);

        JLabel lblBed = new JLabel("Bed Type");
        lblBed.setBounds(30, 280, 120, 20);
        add(lblBed);

        tfBedType = new JTextField();
        tfBedType.setBounds(200, 280, 150, 25);
        add(tfBedType);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/seventh.jpg"));
        Image i2 = i1.getImage().getScaledInstance(300, 300, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(420, 80, 300, 300);
        add(image);

        update = new JButton("Update");
        update.setBounds(80, 350, 100, 30);
        update.setBackground(Color.BLACK);
        update.setForeground(Color.WHITE);
        update.addActionListener(this);
        add(update);

        back = new JButton("Back");
        back.setBounds(220, 350, 100, 30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        if (croom.getItemCount() > 0) {
            loadRoomDetails();
        }

        setBounds(350, 180, 800, 480);
        setVisible(true);
    }

    public void itemStateChanged(ItemEvent ie) {
        loadRoomDetails();
    }

    public void loadRoomDetails() {

        String room = croom.getSelectedItem();

        try {
            Conn c = new Conn();

            ResultSet rs = c.s.executeQuery(
                    "select * from room where roomnumber = '" + room + "'"
            );

            if (rs.next()) {
                tfAvailability.setText(rs.getString("availability"));
                tfCleaningStatus.setText(rs.getString("cleaning_status"));
                tfPrice.setText(rs.getString("price"));
                tfBedType.setText(rs.getString("bed_type"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == update) {

            String room = croom.getSelectedItem();
            String availability = tfAvailability.getText();
            String cleaning = tfCleaningStatus.getText();
            String price = tfPrice.getText();
            String bed = tfBedType.getText();

            try {
                Conn c = new Conn();

                c.s.executeUpdate(
                        "update room set availability = '" + availability +
                                "', cleaning_status = '" + cleaning +
                                "', price = '" + price +
                                "', bed_type = '" + bed +
                                "' where roomnumber = '" + room + "'"
                );

                JOptionPane.showMessageDialog(null, "Room Status Updated Successfully");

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
        new UpdateRoom();
    }
}