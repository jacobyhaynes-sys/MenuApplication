import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class MenuApplication extends JFrame {
    
    private JPanel mainPanel;
    private JTextArea textArea;
    private JMenuBar menuBar;
    private JMenu optionsMenu;
    
    private JMenuItem dateTimeItem;
    private JMenuItem saveLogItem;
    private JMenuItem backgroundItem;
    private JMenuItem exitItem;
    
    private Color randomGreen;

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

        randomGreen = generateRandomGreen();
        
        createMenu();
        
        setVisible(true);
        
    }
    
    
    private void displayDateTime() {
        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss");
        String formattedDateTime = currentDateTime.format(formatter);
        textArea.setText(formattedDateTime);
    }

    private void saveLog() {
        try (FileWriter writer = new FileWriter("log.txt")) {
            writer.write(textArea.getText());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving log: " + e.getMessage());
            return;
        }
        JOptionPane.showMessageDialog(this, "Log saved successfully.");
    }

    
    private Color generateRandomGreen() {
        Random random = new Random();
        float hue = 0.25f + random.nextFloat() / 6.0f;
        return Color.getHSBColor(hue, 0.30f, 0.46f);
    }

    private void changeBackgroundColor() {
        mainPanel.setBackground(randomGreen);
        getContentPane().setBackground(randomGreen);
    }

    private void exitApplication() {
        System.exit(0);
    }
    
    

    private void createMenu() {
        menuBar = new JMenuBar();
        optionsMenu = new JMenu("Options");

        String hexColor = String.format("#%02x%02x%02x", 
            randomGreen.getRed(), 
            randomGreen.getGreen(), 
            randomGreen.getBlue());

        dateTimeItem = new JMenuItem("Date and Time");
        saveLogItem = new JMenuItem("Save Log");
        backgroundItem = new JMenuItem("Change Background" + " " + hexColor);
        exitItem = new JMenuItem("Exit");

        optionsMenu.add(dateTimeItem);
        optionsMenu.add(saveLogItem);
        optionsMenu.add(backgroundItem);
        optionsMenu.add(exitItem);

        menuBar.add(optionsMenu);
        setJMenuBar(menuBar);
       
        dateTimeItem.addActionListener(e-> displayDateTime());
        saveLogItem.addActionListener(e -> saveLog());
        backgroundItem.addActionListener(e -> changeBackgroundColor()); 
        exitItem.addActionListener(e -> exitApplication());

        

    }          
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MenuApplication());
    }

}