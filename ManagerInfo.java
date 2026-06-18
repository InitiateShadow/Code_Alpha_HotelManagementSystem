package hotel.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class ManagerInfo extends JFrame {

JTable table;
JButton back;

ManagerInfo() {

    getContentPane().setBackground(Color.WHITE);
    setLayout(null);

    JLabel heading = new JLabel("MANAGER INFORMATION");
    heading.setBounds(420, 10, 300, 30);
    heading.setFont(new Font("Tahoma", Font.BOLD, 20));
    add(heading);

    JLabel l1 = new JLabel("Name");
    l1.setBounds(30, 50, 100, 20);
    add(l1);

    JLabel l2 = new JLabel("Age");
    l2.setBounds(160, 50, 100, 20);
    add(l2);

    JLabel l3 = new JLabel("Gender");
    l3.setBounds(250, 50, 100, 20);
    add(l3);

    JLabel l4 = new JLabel("Job");
    l4.setBounds(360, 50, 100, 20);
    add(l4);

    JLabel l5 = new JLabel("Salary");
    l5.setBounds(480, 50, 100, 20);
    add(l5);

    JLabel l6 = new JLabel("Phone");
    l6.setBounds(620, 50, 100, 20);
    add(l6);

    JLabel l7 = new JLabel("Aadhar");
    l7.setBounds(760, 50, 100, 20);
    add(l7);

    JLabel l8 = new JLabel("Email");
    l8.setBounds(920, 50, 100, 20);
    add(l8);

    table = new JTable();

    try {
        Conn c = new Conn();


    } catch (Exception e) {
        e.printStackTrace();
    }

    JScrollPane sp = new JScrollPane(table);
    sp.setBounds(20, 80, 1050, 300);
    add(sp);

    back = new JButton("Back");
    back.setBounds(470, 420, 120, 30);
    back.setBackground(Color.BLACK);
    back.setForeground(Color.WHITE);
    add(back);

    back.addActionListener(e -> {
        setVisible(false);
        new Reception();
    });

    setBounds(180, 150, 1120, 550);
    setVisible(true);
}

public static void main(String[] args) {
    new ManagerInfo();
}


}
