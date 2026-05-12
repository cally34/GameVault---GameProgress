/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gamelibrary;

/**
 *
 * @author gmlol
 */
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.util.List;
import java.util.stream.Collectors;

public class GameVaultUI extends JFrame {
    private VaultManager manager;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtTitle, txtGenre, txtExtra, txtSearch;
    private JComboBox<String> comboTracker, comboChapter, comboLevel;
    private JCheckBox chkStory;
    private String currentImagePath = "none";
    private JLabel lblImageName;

    public GameVaultUI() {
        manager = new VaultManager();
        setupLayout();
    }

    private void setupLayout() {
        setTitle("GameVault: Collection Manager");
        setSize(1050, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top Panel: Search
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Search: "));
        txtSearch = new JTextField(25);
        searchPanel.add(txtSearch);
        add(searchPanel, BorderLayout.NORTH);

        txtSearch.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { filterTable(); }
            public void removeUpdate(DocumentEvent e) { filterTable(); }
            public void changedUpdate(DocumentEvent e) { filterTable(); }
        });

        // Table Setup
        String[] columns = {"Cover", "Title", "Genre", "Detail", "Status", "Story Progress"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
            @Override
            public Class<?> getColumnClass(int column) {
                return column == 0 ? Icon.class : String.class;
            }
        };
        
        table = new JTable(tableModel);
        table.setRowHeight(80); 
        refreshTable(manager.getGames().values());
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Input Panel
        JPanel inputPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; inputPanel.add(new JLabel("Title:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0; txtTitle = new JTextField(15); inputPanel.add(txtTitle, gbc);
        gbc.gridx = 2; gbc.weightx = 0; inputPanel.add(new JLabel("Genre:"), gbc);
        gbc.gridx = 3; gbc.weightx = 1.0; txtGenre = new JTextField(15); inputPanel.add(txtGenre, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0; inputPanel.add(new JLabel("Extra:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0; txtExtra = new JTextField(15); inputPanel.add(txtExtra, gbc);
        gbc.gridx = 2; gbc.weightx = 0; inputPanel.add(new JLabel("Status:"), gbc);
        gbc.gridx = 3; gbc.weightx = 1.0; 
        comboTracker = new JComboBox<>(new String[]{"Still Playing", "Finished", "Dropped"});
        inputPanel.add(comboTracker, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0; 
        chkStory = new JCheckBox("Story Game");
        inputPanel.add(chkStory, gbc);
        
        JPanel storyPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        storyPanel.add(new JLabel("Chapter:"));
        comboChapter = new JComboBox<>(new String[]{"Prologue", "Chapter 1", "Chapter 2", "Chapter 3", "Chapter 4", "Chapter 5", "Chapter 6", "Chapter 7", "Chapter 8", "Chapter 9", "Chapter 10", "Chapter 11", "Chapter 12", "Chapter 13", "Chapter 14", "Chapter 15", "Chapter 16", "Chapter 17", "Chapter 18", "Chapter 19", "Chapter 20", "Chapter 21", "Chapter 22", "Chapter 23", "Chapter 24", "Chapter 25", "Chapter 26", "Chapter 27", "Chapter 28", "Chapter 29", "Chapter 30", "Chapter 31", "Chapter 32", "Chapter 33", "Chapter 34", "Chapter 35", "Chapter 36", "Chapter 37", "Chapter 38", "Chapter 39", "Chapter 40", "Chapter 41", "Chapter 42", "Chapter 43", "Chapter 44", "Chapter 45", "Chapter 46", "Chapter 47", "Chapter 48", "Chapter 49", "Chapter 50", "Chapter 51", "Chapter 52", "Chapter 53", "Chapter 54", "Chapter 55", "Chapter 56", "Chapter 57", "Chapter 58", "Chapter 59", "Chapter 60", "Chapter 61", "Chapter 62", "Chapter 63", "Chapter 64", "Chapter 65", "Chapter 66", "Chapter 67", "Chapter 68", "Chapter 69", "Chapter 70", "Chapter 71", "Chapter 72", "Chapter 73", "Chapter 74", "Chapter 75", "Chapter 76", "Chapter 77", "Chapter 78", "Chapter 79", "Chapter 80", "Chapter 81", "Chapter 82", "Chapter 83", "Chapter 84", "Chapter 85", "Chapter 86", "Chapter 87", "Chapter 88", "Chapter 89", "Chapter 90", "Chapter 91", "Chapter 92", "Chapter 93", "Chapter 94", "Chapter 95", "Chapter 96", "Chapter 97", "Chapter 98", "Chapter 99", "Chapter 100", "Epilogue"});
        storyPanel.add(comboChapter);
        
        storyPanel.add(new JLabel("Level:"));
        comboLevel = new JComboBox<>(new String[]{"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59", "60", "61", "62", "63", "64", "65", "66", "67", "68", "69", "70", "71", "72", "73", "74", "75", "76", "77", "78", "79", "80", "81", "82", "83", "84", "85", "86", "87", "88", "89", "90", "91", "92", "93", "94", "95", "96", "97", "98", "99", "100"});
        storyPanel.add(comboLevel);
        
        comboChapter.setEnabled(false);
        comboLevel.setEnabled(false);
        
        gbc.gridx = 1; gbc.gridwidth = 3; inputPanel.add(storyPanel, gbc);

        chkStory.addActionListener(e -> {
            boolean isSelected = chkStory.isSelected();
            comboChapter.setEnabled(isSelected);
            comboLevel.setEnabled(isSelected);
        });

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 1; inputPanel.add(new JLabel("Cover:"), gbc);
        JPanel imagePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        JButton btnImage = new JButton("Select Image");
        lblImageName = new JLabel(" No file chosen");
        imagePanel.add(btnImage); imagePanel.add(lblImageName);
        gbc.gridx = 1; gbc.gridwidth = 3; inputPanel.add(imagePanel, gbc);

        // Buttons
        JButton btnAdd = new JButton("Insert");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnOpen = new JButton("Open File...");
        JButton btnSaveAs = new JButton("Save As...");

        JPanel btnPanel = new JPanel();
        btnPanel.add(btnAdd); btnPanel.add(btnUpdate); btnPanel.add(btnDelete);
        btnPanel.add(new JLabel(" | "));
        btnPanel.add(btnOpen); btnPanel.add(btnSaveAs);

        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        southPanel.add(inputPanel, BorderLayout.NORTH);
        southPanel.add(btnPanel, BorderLayout.SOUTH);
        add(southPanel, BorderLayout.SOUTH);

        // Listeners
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    txtTitle.setText(tableModel.getValueAt(row, 1).toString());
                    txtGenre.setText(tableModel.getValueAt(row, 2).toString());
                    txtExtra.setText(tableModel.getValueAt(row, 3).toString());
                    comboTracker.setSelectedItem(tableModel.getValueAt(row, 4).toString());
                    
                    String storyInfo = tableModel.getValueAt(row, 5).toString();
                    if (!storyInfo.equals("N/A")) {
                        chkStory.setSelected(true);
                        comboChapter.setEnabled(true); comboLevel.setEnabled(true);
                        String[] parts = storyInfo.split("\\|");
                        comboChapter.setSelectedItem(parts[0].replace("Ch: ", "").trim());
                        comboLevel.setSelectedItem(parts[1].replace("Lvl: ", "").trim());
                    } else {
                        chkStory.setSelected(false);
                        comboChapter.setEnabled(false); comboLevel.setEnabled(false);
                    }
                }
            }
        });

        btnImage.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                currentImagePath = fc.getSelectedFile().getAbsolutePath();
                lblImageName.setText(" " + fc.getSelectedFile().getName());
            }
        });

        btnAdd.addActionListener(e -> {
            Game g;
            if (chkStory.isSelected()) {
                g = new StoryGame(txtTitle.getText(), txtGenre.getText(), txtExtra.getText(), 
                    comboTracker.getSelectedItem().toString(), currentImagePath, 
                    comboChapter.getSelectedItem().toString(), comboLevel.getSelectedItem().toString());
            } else {
                g = new Game(txtTitle.getText(), txtGenre.getText(), txtExtra.getText(), 
                    comboTracker.getSelectedItem().toString(), currentImagePath);
            }
            
            if (manager.insert(g)) { resetUI(); } 
            else { JOptionPane.showMessageDialog(this, "A game with this title already exists!"); }
        });

        btnUpdate.addActionListener(e -> {
            if (manager.update(txtTitle.getText(), txtGenre.getText(), txtExtra.getText(), 
                               comboTracker.getSelectedItem().toString(), currentImagePath,
                               chkStory.isSelected(), 
                               comboChapter.getSelectedItem().toString(), 
                               comboLevel.getSelectedItem().toString())) {
                resetUI();
            } else { JOptionPane.showMessageDialog(this, "Title not found!"); }
        });

        btnDelete.addActionListener(e -> {
            if (manager.delete(txtTitle.getText())) { resetUI(); }
            else { JOptionPane.showMessageDialog(this, "Title not found!"); }
        });

        btnOpen.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            fc.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("CSV Files", "csv"));
            if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                manager.setFileName(fc.getSelectedFile().getAbsolutePath());
                resetUI(); 
            }
        });

        btnSaveAs.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            fc.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("CSV Files", "csv"));
            if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                String path = fc.getSelectedFile().getAbsolutePath();
                if (!path.endsWith(".csv")) path += ".csv";
                manager.saveAsFile(path);
                JOptionPane.showMessageDialog(this, "Library saved to: " + path);
            }
        });
    }

    private void filterTable() {
        String query = txtSearch.getText().toLowerCase();
        List<Game> filtered = manager.getGames().values().stream()
            .filter(g -> g.getTitle().toLowerCase().contains(query) || 
                         g.getTracker().toLowerCase().contains(query))
            .collect(Collectors.toList());
        refreshTable(filtered);
    }

    private void refreshTable(Iterable<Game> gamesToDisplay) {
        tableModel.setRowCount(0);
        for (Game g : gamesToDisplay) {
            ImageIcon icon = null;
            if (!g.getImagePath().equals("none") && new File(g.getImagePath()).exists()) {
                Image img = new ImageIcon(g.getImagePath()).getImage();
                Image scaledImg = img.getScaledInstance(60, 80, Image.SCALE_SMOOTH);
                icon = new ImageIcon(scaledImg);
            }
            
            String storyDisplay = "N/A";
            if (g instanceof StoryGame) {
                StoryGame sg = (StoryGame) g;
                storyDisplay = "Ch: " + sg.getChapter() + " | Lvl: " + sg.getLevel();
            }
            
            tableModel.addRow(new Object[]{icon, g.getTitle(), g.getGenre(), g.getExtraDetail(), g.getTracker(), storyDisplay});
        }
    }

    private void resetUI() {
        txtSearch.setText("");
        txtTitle.setText(""); txtGenre.setText(""); txtExtra.setText("");
        comboTracker.setSelectedIndex(0);
        chkStory.setSelected(false);
        comboChapter.setEnabled(false); comboLevel.setEnabled(false);
        currentImagePath = "none";
        lblImageName.setText(" No file chosen");
        refreshTable(manager.getGames().values());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GameVaultUI().setVisible(true));
    }
}