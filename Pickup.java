package hotel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class Pickup extends JFrame implements ActionListener {

    JTable table;
    JComboBox<String> brandBox;
    JButton search, back;

    Pickup() {

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("PICKUP SERVICE");
        heading.setBounds(380, 20, 250, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(heading);

        JLabel lblBrand = new JLabel("Brand");
        lblBrand.setBounds(50, 80, 100, 25);
        add(lblBrand);

        brandBox = new JComboBox<>();
        brandBox.setBounds(150, 80, 180, 25);
        brandBox.setBackground(Color.WHITE);
        add(brandBox);

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select distinct brand from driver");

            while (rs.next()) {
                brandBox.addItem(rs.getString("brand"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        table = new JTable();

        try {
            Conn c = new Conn();

            ResultSet rs = c.s.executeQuery(
                    "select name as Name, age as Age, gender as Gender, " +
                    "company as Company, brand as Brand, available as Available, " +
                    "location as Location from driver"
            );

            table.setModel(DbUtils.resultSetToTableModel(rs));
            table.setRowHeight(25);
            table.setFont(new Font("Tahoma", Font.PLAIN, 13));
            table.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 13));

        } catch (Exception e) {
            e.printStackTrace();
        }

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 130, 900, 300);
        add(sp);

        search = new JButton("Search");
        search.setBounds(220, 470, 120, 30);
        search.setBackground(Color.BLACK);
        search.setForeground(Color.WHITE);
        search.addActionListener(this);
        add(search);

        back = new JButton("Back");
        back.setBounds(520, 470, 120, 30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        setBounds(250, 150, 950, 580);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == search) {

            String brand = (String) brandBox.getSelectedItem();

            try {
                Conn c = new Conn();

                ResultSet rs = c.s.executeQuery(
                        "select name as Name, age as Age, gender as Gender, " +
                        "company as Company, brand as Brand, available as Available, " +
                        "location as Location from driver where brand = '" + brand + "'"
                );

                table.setModel(DbUtils.resultSetToTableModel(rs));

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == back) {
            setVisible(false);
            new Reception();
        }
    }

    public static void main(String[] args) {
        new Pickup();
    }
}