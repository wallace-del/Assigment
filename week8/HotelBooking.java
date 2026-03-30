package week8;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class HotelBooking extends JFrame implements ActionListener {

    JTable table;
    DefaultTableModel model;
    JComboBox<String> roomType;
    JButton bookBtn, receiptBtn;

    public HotelBooking() {
        setTitle("Hotel Booking System");
        setSize(600,400);

        JTabbedPane tabs = new JTabbedPane();

        // Booking Panel
        JPanel booking = new JPanel();
        booking.add(new JLabel("Room Type:"));
        roomType = new JComboBox<>(new String[]{"Single","Double","Suite"});
        booking.add(roomType);

        bookBtn = new JButton("Book Now");
        receiptBtn = new JButton("Generate Receipt");

        bookBtn.addActionListener(this);
        receiptBtn.addActionListener(this);

        booking.add(bookBtn);
        booking.add(receiptBtn);

        // Rooms Panel
        model = new DefaultTableModel(new String[]{"Room","Status"},0);
        for(int i=1;i<=5;i++){
            model.addRow(new Object[]{"Room "+i,"Available"});
        }

        table = new JTable(model);
        JPanel rooms = new JPanel(new BorderLayout());
        rooms.add(new JScrollPane(table), BorderLayout.CENTER);

        tabs.add("Booking", booking);
        tabs.add("Rooms", rooms);

        add(tabs);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == bookBtn){
            int row = table.getSelectedRow();
            if(row == -1){
                JOptionPane.showMessageDialog(this,"Select a room!");
                return;
            }
            model.setValueAt("Booked", row, 1);
        }

        if(e.getSource() == receiptBtn){
            JDialog dialog = new JDialog(this,"Receipt",true);
            dialog.setSize(300,200);
            dialog.setLayout(new FlowLayout());

            dialog.add(new JLabel("Booking Confirmed"));
            dialog.add(new JLabel("Room: " + roomType.getSelectedItem()));

            dialog.setVisible(true);
        }
    }

    public static void main(String[] args) {
        new HotelBooking();
    }
}