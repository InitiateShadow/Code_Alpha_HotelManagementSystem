package hotel.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class CustomerInfo extends JFrame {

JTable table;
JButton back;

CustomerInfo() {

    getContentPane().setBackground(Color.WHITE);
    setLayout(null);

    JLabel heading = new JLabel("CUSTOMER INFORMATION");
    heading.setBounds(420, 10, 350, 30);
    heading.setFont(new Font("Tahoma", Font.BOLD, 20));
    add(heading);

    table = new JTable();

    try {
        Conn c = new Conn();

        ResultSet rs = c.s.executeQuery(
            "select document as 'Document', " +
            "number as 'Number', " +
            "name as 'Name', " +
            "gender as 'Gender', " +
            "country as 'Country', " +
            "room as 'Room', " +
            "checkintime as 'Check In Time', " +
            "deposit as 'Deposit' " +
            "from customer"
        );

        table.setModel(DbUtils.resultSetToTableModel(rs));

        table.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 14));
        table.setFont(new Font("Tahoma", Font.PLAIN, 13));
        table.setRowHeight(25);

    } catch (Exception e) {
        e.printStackTrace();
    }

    JScrollPane sp = new JScrollPane(table);
    sp.setBounds(20, 70, 1050, 350);
    add(sp);

    back = new JButton("Back");
    back.setBounds(470, 450, 120, 30);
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
    new CustomerInfo();
}


}
