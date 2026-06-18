package hotel.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class EmployeeInfo extends JFrame {

    JTable table;
    JButton back;

    EmployeeInfo() {

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("EMPLOYEE INFORMATION");
        heading.setBounds(390, 10, 350, 30);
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
        table.setBounds(20, 70, 1050, 350);
        table.setRowHeight(28);
        table.setFont(new Font("Tahoma", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 13));
        add(table);

        try {
            Conn c = new Conn();

            ResultSet rs = c.s.executeQuery(
                "select name as Name, age as Age, gender as Gender, job as Job, salary as Salary, phone as Phone, email as Email, aadhar as Aadhar from employee"
            );

            table.setModel(DbUtils.resultSetToTableModel(rs));

            table.getColumnModel().getColumn(0).setPreferredWidth(120);
            table.getColumnModel().getColumn(1).setPreferredWidth(60);
            table.getColumnModel().getColumn(2).setPreferredWidth(90);
            table.getColumnModel().getColumn(3).setPreferredWidth(120);
            table.getColumnModel().getColumn(4).setPreferredWidth(100);
            table.getColumnModel().getColumn(5).setPreferredWidth(130);
            table.getColumnModel().getColumn(6).setPreferredWidth(180);
            table.getColumnModel().getColumn(7).setPreferredWidth(150);

        } catch (Exception e) {
            e.printStackTrace();
        }

        back = new JButton("Back");
        back.setBounds(470, 450, 120, 30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        add(back);

        back.addActionListener(e -> {
            setVisible(false);
            new Reception();
        });

        setBounds(200, 150, 1120, 550);
        setVisible(true);
    }

    public static void main(String[] args) {
        new EmployeeInfo();
    }
}