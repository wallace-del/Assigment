package week8;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class LibrarySearch extends JFrame implements ActionListener {

    JTextField searchField;
    JButton searchBtn;
    JTable table;
    DefaultTableModel model;
    DefaultListModel<String> historyModel;
    JList<String> historyList;

    String[][] books = {
        {"Java Basics","John Doe","111","Available"},
        {"Python Guide","Jane Smith","222","Available"},
        {"C++ Mastery","Mike Lee","333","Booked"},
        {"Web Dev","Ann Kim","444","Available"},
        {"DB Systems","Tom Ray","555","Booked"},
        {"AI Intro","Sara Khan","666","Available"},
        {"Networking","Paul Kim","777","Available"},
        {"Security","Ali Omar","888","Booked"},
        {"OS Concepts","Chris","999","Available"},
        {"Data Science","Lina","101","Available"}
    };

    public LibrarySearch() {
        setTitle("Library Search");
        setSize(700,500);
        setLayout(new BorderLayout());

        JPanel top = new JPanel();
        searchField = new JTextField(20);
        searchBtn = new JButton("Search");
        searchBtn.addActionListener(this);
        top.add(searchField);
        top.add(searchBtn);
        add(top, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"Title","Author","ISBN","Status"},0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        historyModel = new DefaultListModel<>();
        historyList = new JList<>(historyModel);
        add(new JScrollPane(historyList), BorderLayout.EAST);

        JMenuBar bar = new JMenuBar();
        JMenu file = new JMenu("File");
        JMenuItem exit = new JMenuItem("Exit");
        exit.addActionListener(e -> System.exit(0));

        JMenu view = new JMenu("View");
        JMenuItem clear = new JMenuItem("Clear History");
        clear.addActionListener(e -> historyModel.clear());

        JMenu help = new JMenu("Help");
        JMenuItem about = new JMenuItem("About");
        about.addActionListener(e -> JOptionPane.showMessageDialog(this,"Library System"));

        file.add(exit);
        view.add(clear);
        help.add(about);

        bar.add(file); bar.add(view); bar.add(help);
        setJMenuBar(bar);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String search = searchField.getText().toLowerCase();
        model.setRowCount(0);

        for(String[] book : books) {
            if(book[0].toLowerCase().contains(search)) {
                model.addRow(book);
            }
        }

        historyModel.addElement(searchField.getText());
    }

    public static void main(String[] args) {
        new LibrarySearch();
    }
}