import javax.swing.*;
import java.awt.*;

public class SortedListGUI extends JFrame {
    SortedList list = new SortedList();

    JTextField listCSV;
    JButton createListButton;

    JTextField searchField;
    JButton searchButton;

    JTextArea resultsArea;
    String resultsText;

    private final Font TITLE_FONT = new Font("SansSerif", Font.PLAIN, 25);

    public SortedListGUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        adjustSelf();
        createGUI();
    }

    private void adjustSelf() {
        Toolkit kit = Toolkit.getDefaultToolkit();
        Dimension screenSize = kit.getScreenSize();
        int screenHeight = screenSize.height;
        int screenWidth = screenSize.width;

        setSize(3 * screenWidth / 4, 3 * screenHeight / 4);
        setLocation(screenWidth / 8, screenHeight / 8);

        setTitle("Sorted List Manager");
    }

    private void createGUI() {
        // ==== Main ====
        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        this.setContentPane(main);

        // ==== Title =====
        JLabel title = new JLabel("Sorted List Manager", SwingConstants.CENTER);
        title.setFont(TITLE_FONT);
        main.add(title, BorderLayout.NORTH);

        // ==== Center VFlexbox ====
        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setPreferredSize(new Dimension(Integer.MAX_VALUE, 500));

        JPanel createListRow = new JPanel(new GridLayout(1,3));
        createListRow.add(new JLabel("Enter List as CSV: "));
        listCSV = new JTextField();
        createListRow.add(listCSV);
        createListButton = new JButton("Create List");
        createListButton.addActionListener((_) -> {handleCreateList();});
        createListRow.add(createListButton);
        center.add(createListRow);

        JPanel searchListRow = new JPanel(new GridLayout(1,3));
        searchListRow.add(new JLabel("Search List: "));
        searchField = new JTextField();
        searchListRow.add(searchField);
        searchButton = new JButton("Search");
        searchButton.addActionListener((_) -> {handleSearch();});
        searchListRow.add(searchButton);
        center.add(searchListRow);

        resultsArea = new JTextArea(15, 40);
        resultsArea.setText("\n");
        resultsArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultsArea);
        center.add(scrollPane);

        main.add(center, BorderLayout.CENTER);

        // ==== Quit Button ====
        JPanel bottom = new JPanel();
        JButton quitButton = new JButton("Quit");
        quitButton.setPreferredSize(new Dimension(200,70));
        quitButton.addActionListener(e -> System.exit(0));
        bottom.add(quitButton);
        main.add(bottom, BorderLayout.SOUTH);
    }

    private void handleCreateList() {
        list.clear();
        String[] items = listCSV.getText().split(",");

        for (String item: items) {
            list.add(item.trim());
        }

        resultsText = list.toLines();

        resultsArea.setText(resultsText);
    }

    private void handleSearch() {
        resultsArea.setText(resultsText); //reset to the state without arrow

        String item = searchField.getText().trim();
        int index = list.search(item);

        String[] lines = resultsArea.getText().split("\n", -1);

        if (index >= 0 && index < lines.length) {
            lines[index] = lines[index] + " <------" + (list.get(index).equals(item)? "Search Result" : "Search Insertion Point");
        }

        resultsArea.setText(String.join("\n", lines));
    }

}
