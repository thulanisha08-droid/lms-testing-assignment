package com.example.lmstestingassignment;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LmsDesktopClient extends JFrame {

    private JTextArea resultArea;
    private final HttpClient httpClient;
    private final String BASE_URL = "http://localhost:8080/api";


    private final Color COLOR_APP_BG = new Color(210, 218, 226);

    private final Color COLOR_F1 = new Color(174, 198, 207);
    private final Color COLOR_F2 = new Color(119, 221, 119);
    private final Color COLOR_F3 = new Color(253, 253, 150);
    private final Color COLOR_F4 = new Color(255, 105, 97);

    public LmsDesktopClient() {
        httpClient = HttpClient.newHttpClient();
        setupGUI();
    }

    private void setupGUI() {
        setTitle("LMS Administrative Dashboard");
        setSize(850, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        getContentPane().setBackground(COLOR_APP_BG);

        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBorder(new EmptyBorder(25, 25, 25, 25));
        mainPanel.setBackground(COLOR_APP_BG);

        // --- 1. HEADER
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        headerPanel.setBackground(COLOR_APP_BG);

        // Logo on the left
        JLabel logoLabel = new JLabel();
        try {
            ImageIcon icon = new ImageIcon("src/main/java/com/example/lmstestingassignment/logo2.png");
            Image img = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
            logoLabel.setIcon(new ImageIcon(img));
        } catch (Exception e) {
            logoLabel.setText("[LOGO MISSING]");
            logoLabel.setFont(new Font("Arial", Font.BOLD, 14));
        }

        // Text Panel for Title and "by Thulasi"
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setBackground(COLOR_APP_BG); // Ensuring it matches

        JLabel titleLabel = new JLabel("Learning Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 32));
        titleLabel.setForeground(new Color(40, 40, 40));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subLabel = new JLabel("by Thulasi");
        subLabel.setFont(new Font("Arial", Font.ITALIC, 16));
        subLabel.setForeground(new Color(80, 80, 80));
        subLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        textPanel.add(titleLabel);
        textPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        textPanel.add(subLabel);

        headerPanel.add(logoLabel);
        headerPanel.add(textPanel);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // --- 2. BUTTONS
        JPanel gridPanel = new JPanel(new GridLayout(2, 2, 25, 25));
        gridPanel.setBackground(COLOR_APP_BG); // Ensuring it matches

        JButton btnF1 = createButton("Student Enrollments", COLOR_F1);
        JButton btnF2 = createButton("Active Students", COLOR_F2);
        JButton btnF3 = createButton("Most Active Instructor", COLOR_F3);
        JButton btnF4 = createButton("Instructors with No Enrollments", COLOR_F4);

        btnF1.setForeground(Color.DARK_GRAY);
        btnF2.setForeground(Color.DARK_GRAY);
        btnF3.setForeground(Color.DARK_GRAY);
        btnF4.setForeground(Color.WHITE);

        gridPanel.add(btnF1);
        gridPanel.add(btnF2);
        gridPanel.add(btnF3);
        gridPanel.add(btnF4);
        mainPanel.add(gridPanel, BorderLayout.CENTER);

        // --- 3. OUTPUT BOX ---
        resultArea = new JTextArea(12, 50);
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.BOLD, 14));
        resultArea.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Output",
                TitledBorder.LEFT, TitledBorder.TOP, new Font("Arial", Font.BOLD, 14)));

        mainPanel.add(scrollPane, BorderLayout.SOUTH);

        add(mainPanel);

        // --- ACTIONS ---
        btnF1.addActionListener(e -> {
            String id = JOptionPane.showInputDialog(this, "Enter Student ID:", "Query Input", JOptionPane.QUESTION_MESSAGE);
            if (id != null && !id.trim().isEmpty()) fetchData("/students/" + id.trim() + "/enrollments", "STUDENT ENROLLMENTS");
        });
        btnF2.addActionListener(e -> fetchData("/students/active", "ACTIVE STUDENTS"));
        btnF3.addActionListener(e -> fetchData("/instructors/most-active", "MOST ACTIVE INSTRUCTOR"));
        btnF4.addActionListener(e -> fetchData("/instructors/no-enrollments", "INSTRUCTORS WITH NO ENROLLMENTS"));
    }

    private JButton createButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 18));
        btn.setBackground(bg);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createRaisedBevelBorder());
        return btn;
    }

    private void fetchData(String endpoint, String title) {
        resultArea.setText("Fetching " + title + "...");
        new SwingWorker<String, Void>() {
            @Override
            protected String doInBackground() {
                try {
                    HttpRequest req = HttpRequest.newBuilder().uri(URI.create(BASE_URL + endpoint)).GET().build();
                    HttpResponse<String> resp = httpClient.send(req, HttpResponse.BodyHandlers.ofString());
                    return (resp.statusCode() == 200) ? formatResponse(title, resp.body()) : "Error: Server returned " + resp.statusCode();
                } catch (Exception ex) { return "Connection Error! Is the Backend Server running?"; }
            }
            @Override
            protected void done() {
                try { resultArea.setText(get()); } catch (Exception ex) { resultArea.setText("Update Failed."); }
            }
        }.execute();
    }

    private String formatResponse(String title, String raw) {
        if (raw.equals("[]") || raw.equals("{}")) return title + "\n-------------------\nNo data found.";

        StringBuilder sb = new StringBuilder(title + "\n-------------------\n");
        if (raw.contains("name")) {
            Matcher m = Pattern.compile("\"name\":\"(.*?)\"").matcher(raw);
            int i = 1;
            while (m.find()) sb.append(i++).append(" - ").append(m.group(1)).append("\n");
        } else {
            String[] items = raw.replaceAll("[\\[\\]\"]", "").split(",");
            for (int i = 0; i < items.length; i++) sb.append((i+1)).append(". ").append(items[i].trim()).append("\n");
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LmsDesktopClient client = new LmsDesktopClient();
            client.setLocationRelativeTo(null);
            client.setVisible(true);
        });
    }
}