import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class MenuApplication extends JFrame {
    
    private JPanel mainPanel;
    private JTextArea textArea;
    private JMenuBar menuBar;
    private JMenu optionsMenu;
    
    private JMenuItem dateTimeItem;
    private JMenuItem saveLogItem;
    private JMenuItem backgroundItem;
    private JMenuItem exitItem;


    public MenuApplication() {
        setTitle("Menus Application");
        setSize(300, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        textArea = new JTextArea();
        textArea.setEditable(false);

        mainPanel.add(new JScrollPane(textArea), BorderLayout.CENTER);

        add(mainPanel);

        createMenu();
        
        setVisible(true);
        
    }
    
    private void displayDateTime() {
        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm:ss a");
        String formattedDateTime = currentDateTime.format(formatter);
        textArea.setText(formattedDateTime);
    }

    private void createMenu() {
        menuBar = new JMenuBar();
        optionsMenu = new JMenu("Options");

        dateTimeItem = new JMenuItem("Date and Time");
        saveLogItem = new JMenuItem("Save Log");
        backgroundItem = new JMenuItem("Change Background");
        exitItem = new JMenuItem("Exit");

        optionsMenu.add(dateTimeItem);
        optionsMenu.add(saveLogItem);
        optionsMenu.add(backgroundItem);
        optionsMenu.add(exitItem);

        menuBar.add(optionsMenu);
        setJMenuBar(menuBar);
       
        dateTimeItem.addActionListener(e-> displayDateTime());
        saveLogItem.addActionListener(e -> textArea.setText("Save Log selected"));
        backgroundItem.addActionListener(e -> textArea.setText("Change Background selected")); 
        exitItem.addActionListener(e -> textArea.setText("Exit selected"));

    }          
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MenuApplication());
    }

}