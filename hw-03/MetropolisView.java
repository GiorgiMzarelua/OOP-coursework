import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class MetropolisView extends JFrame {
    private JTextField metropolisField, continentField, populationField, searchResultsField, searchCriteriaField;
    private JComboBox<String> populationCombo, matchCombo;
    private JTable table;
    private MetropolisTableModel tableModel;
    private JPanel northPanel, eastPanel, comboPanel, buttonPanel;
    private JButton addButton, searchButton;

    private void backGround(){
        JLabel background = new JLabel(new ImageIcon("world_map_sunset.jpg"));
        background.setLayout(new BorderLayout());
        setContentPane(background);
    }

    private void table() throws SQLException {
        tableModel = new MetropolisTableModel();
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

    }

    private void north(){
        northPanel = new JPanel(new GridLayout(2, 3, 5, 5));
        northPanel.setOpaque(false);
        northPanel.add(new JLabel("Metropolis:"));
        northPanel.add(new JLabel("Continent:"));
        northPanel.add(new JLabel("Population:"));
        metropolisField = new JTextField(15);
        continentField = new JTextField(15);
        populationField = new JTextField(15);
        northPanel.add(metropolisField);
        northPanel.add(continentField);
        northPanel.add(populationField);
        add(northPanel, BorderLayout.NORTH);
    }

    private void east(){
        eastPanel = new JPanel();
        eastPanel.setLayout(new BoxLayout(eastPanel, BoxLayout.Y_AXIS));
        eastPanel.setOpaque(false);
    }

    private void buttons(){
        buttonPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        buttonPanel.setOpaque(false);
        addButton = new JButton("Add");
        searchButton = new JButton("Search");
        buttonPanel.add(addButton);
        buttonPanel.add(searchButton);
    }

    private void combo(){
        comboPanel = new JPanel(new GridLayout(10, 1, 5, 5));
        comboPanel.setOpaque(false);
        comboPanel.add(new JLabel("Search Options"));
        populationCombo = new JComboBox<>(new String[]{"Population Larger Than", "Population Smaller Than"});
        matchCombo = new JComboBox<>(new String[]{"Exact Match", "Partial Match"});
        comboPanel.add(populationCombo);
        comboPanel.add(matchCombo);
    }

    public MetropolisView() throws SQLException {
        setTitle("Metropolis Tour");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        backGround();
        table();
        north();
        east();
        buttons();
        combo();
        eastPanel.add(buttonPanel);
        eastPanel.add(comboPanel);
        add(eastPanel, BorderLayout.EAST);
        addButton.addActionListener(e -> {
            try {
                long population = populationField.getText().isEmpty() ? 0 : Long.parseLong(populationField.getText());
                tableModel.add(metropolisField.getText(), continentField.getText(), population);
            } catch (SQLException | NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Error adding entry: " + ex.getMessage());
            }
        });

        searchButton.addActionListener(e -> {
            try {
                boolean populationLargerThan = populationCombo.getSelectedIndex() == 0;
                boolean exactMatch = matchCombo.getSelectedIndex() == 0;
                tableModel.search(metropolisField.getText(), continentField.getText(), populationField.getText(),
                        populationLargerThan, exactMatch);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error searching: " + ex.getMessage());
            }
        });

        setSize(600, 400);
        setVisible(true);
    }
}


