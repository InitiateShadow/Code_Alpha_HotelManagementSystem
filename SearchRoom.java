package hotel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class SearchRoom extends JFrame implements ActionListener {

    JTable table;
    JButton search, back;
    JComboBox<String> bedType;
    JCheckBox available;

    SearchRoom() {

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("SEARCH ROOM");
        heading.setBounds(420, 20, 250, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(heading);

        JLabel lblBed = new JLabel("Bed Type");
        lblBed.setBounds(50, 80, 100, 25);
        add(lblBed);

        bedType = new JComboBox<>(new String[]{"Single Bed", "Double Bed"});
        bedType.setBounds(150, 80, 150, 25);
        bedType.setBackground(Color.WHITE);
        add(bedType);

        available = new JCheckBox("Only display Available");
        available.setBounds(350, 80, 200, 25);
        available.setBackground(Color.WHITE);
        add(available);

        table = new JTable();

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery(
                    "select roomnumber as 'Room Number', availability as 'Availability', cleaning_status as 'Cleaning Status', price as 'Price', bed_type as 'Bed Type' from room"
            );
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 130, 850, 300);
        add(sp);

        search = new JButton("Search");
        search.setBounds(250, 460, 120, 30);
        search.setBackground(Color.BLACK);
        search.setForeground(Color.WHITE);
        search.addActionListener(this);
        add(search);

        back = new JButton("Back");
        back.setBounds(450, 460, 120, 30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        setBounds(250, 150, 920, 560);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == search) {

            String selectedBed = (String) bedType.getSelectedItem();

            try {
                Conn c = new Conn();
                ResultSet rs;

                if (available.isSelected()) {
                    rs = c.s.executeQuery(
                            "select roomnumber as 'Room Number', availability as 'Availability', cleaning_status as 'Cleaning Status', price as 'Price', bed_type as 'Bed Type' from room where bed_type = '" 
                            + selectedBed + "' and availability = 'Available'"
                    );
                } else {
                    rs = c.s.executeQuery(
                            "select roomnumber as 'Room Number', availability as 'Availability', cleaning_status as 'Cleaning Status', price as 'Price', bed_type as 'Bed Type' from room where bed_type = '" 
                            + selectedBed + "'"
                    );
                }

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
        new SearchRoom();
    }
}