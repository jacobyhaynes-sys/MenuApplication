import javax.swing.*;
import java.awt.*;

public class MenuApplication extends JFrame {
    
    private JPanel mainPanel;
    private JTextArea textArea;

    public MenuApplication() {
        setTitle("Menus Application");
        setSize(300, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        textArea = new JTextArea();
        textArea.setEditable(false);

        mainPanel.add(new JScrollPane(textArea), BorderLayout.CENTER);

        add(mainPanel);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MenuApplication());
    }
}