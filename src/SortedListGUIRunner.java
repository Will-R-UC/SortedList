import javax.swing.*;

public class SortedListGUIRunner {
    public static void main() {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new SortedListGUI();
            frame.setVisible(true);
        });
    }
}
