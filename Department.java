package hotel.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class Department extends JFrame {

JTable table;
JButton back;

Department() {

    getContentPane().setBackground(Color.WHITE);
    setLayout(null);

    JLabel heading = new JLabel("DEPARTMENT DETAILS");
    heading.setBounds(220, 10, 300, 30);
    heading.setFont(new Font("Tahoma", Font.BOLD, 20));
    add(heading);

    JLabel l1 = new JLabel("Department");
    l1.setBounds(80, 60, 150, 20);
    add(l1);

    JLabel l2 = new JLabel("Budget");
    l2.setBounds(350, 60, 150, 20);
    add(l2);

    table = new JTable();
    table.setBounds(0, 90, 650, 280);
    add(table);

    try {
        Conn c = new Conn();
        ResultSet rs = c.s.executeQuery("select * from department");
        table.setModel(DbUtils.resultSetToTableModel(rs));
    } catch (Exception e) {
        e.printStackTrace();
    }

    back = new JButton("Back");
    back.setBounds(270, 390, 120, 30);
    back.setBackground(Color.BLACK);
    back.setForeground(Color.WHITE);
    add(back);

    back.addActionListener(e -> {
        setVisible(false);
        new Reception();
    });

    setBounds(350, 200, 700, 500);
    getContentPane().setBackground(Color.WHITE);
    setVisible(true);
}

public static void main(String[] args) {
    new Department();
}


}
