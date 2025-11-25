import javax.swing.*;
import java.awt.*;

public class SortedListGUI extends JFrame {

    private SortedList list;

    private JTextField addField;
    private JTextField searchField;
    private JTextArea output;

    public SortedListGUI() {

        list = new SortedList();

        setTitle("Sorted List (Binary Search)");
        setSize(550, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ----------------- TOP PANEL -----------------
        JPanel top = new JPanel(new GridLayout(2, 3, 5, 5));

        // Add input row
        top.add(new JLabel("Add item:"));
        addField = new JTextField();
        top.add(addField);
        JButton addButton = new JButton("Add");
        top.add(addButton);

        // Search input row
        top.add(new JLabel("Search item:"));
        searchField = new JTextField();
        top.add(searchField);
        JButton searchButton = new JButton("Search");
        top.add(searchButton);

        add(top, BorderLayout.NORTH);

        // ----------------- TEXT AREA -----------------
        output = new JTextArea();
        output.setEditable(false);
        JScrollPane scroll = new JScrollPane(output);
        add(scroll, BorderLayout.CENTER);

        // ----------------- ADD BUTTON -----------------
        addButton.addActionListener(e -> {
            String text = addField.getText().trim();
            if (!text.isEmpty()) {
                list.add(text);
                output.setText(list.display());
                addField.setText("");
            }
        });

        // ----------------- SEARCH BUTTON -----------------
        searchButton.addActionListener(e -> {
            String text = searchField.getText().trim();
            if (!text.isEmpty()) {
                int result = list.binarySearch(text);
                if (result >= 0) {
                    output.append("\nFOUND at index: " + result + "\n");
                } else {
                    int insertPos = -(result + 1);
                    output.append("\nNOT FOUND — would be at index: " + insertPos + "\n");
                }
            }
        });
    }
}
