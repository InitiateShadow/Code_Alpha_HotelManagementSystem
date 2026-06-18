package hotel.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class Room extends JFrame {

    JTable table;
    JButton back;

    Room() {

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("ROOM INFORMATION");
        heading.setBounds(250, 10, 250, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(heading);

        JLabel l1 = new JLabel("Room No");
        l1.setBounds(20, 60, 100, 20);
        add(l1);

        JLabel l2 = new JLabel("Availability");
        l2.setBounds(140, 60, 100, 20);
        add(l2);

        JLabel l3 = new JLabel("Cleaning Status");
        l3.setBounds(260, 60, 120, 20);
        add(l3);

        JLabel l4 = new JLabel("Price");
        l4.setBounds(420, 60, 100, 20);
        add(l4);

        JLabel l5 = new JLabel("Bed Type");
        l5.setBounds(540, 60, 100, 20);
        add(l5);

        table = new JTable();
        table.setBounds(0, 90, 650, 350);
        add(table);

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from room");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/eight.jpg"));
        Image i2 = i1.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(680, 100, 250, 250);
        add(image);

        back = new JButton("Back");
        back.setBounds(280, 470, 120, 30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        add(back);

        back.addActionListener(e -> {
            setVisible(false);
            new Reception();
        });

        setBounds(250, 150, 1000, 600);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Room();
    }
}