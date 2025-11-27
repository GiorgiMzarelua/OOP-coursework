import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.concurrent.Semaphore;

public class WebFrame extends JFrame {
    private final DefaultTableModel tableModel;
    private final JLabel runningLabel;
    private final JLabel completedLabel;
    private final JLabel elapsedLabel;
    private final JProgressBar progressBar;
    private final JButton singleThreadBtn;
    private final JButton concurrentThreadBtn;
    private final JButton stopBtn;
    private Thread launcherThread;

    public WebFrame() {
        setTitle("Web Loader");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(new String[]{"URL", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(tableModel);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(600, 300));
        add(scrollPane, BorderLayout.CENTER);
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new BoxLayout(controlPanel, BoxLayout.Y_AXIS));
        controlPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        runningLabel = new JLabel("0");
        statusPanel.add(new JLabel("Running:"));
        statusPanel.add(runningLabel);
        statusPanel.add(Box.createHorizontalStrut(15));
        completedLabel = new JLabel("0");
        statusPanel.add(new JLabel("Completed:"));
        statusPanel.add(completedLabel);
        statusPanel.add(Box.createHorizontalStrut(15));
        elapsedLabel = new JLabel("0ms");
        statusPanel.add(new JLabel("Elapsed:"));
        statusPanel.add(elapsedLabel);
        controlPanel.add(statusPanel);
        progressBar = new JProgressBar();
        controlPanel.add(progressBar);
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        singleThreadBtn = new JButton("Single Thread Fetch");
        concurrentThreadBtn = new JButton("Concurrent Fetch");
        stopBtn = new JButton("Stop");
        stopBtn.setEnabled(false);
        JTextField threadsField = new JTextField("4", 3);
        threadsField.setMaximumSize(new Dimension(50, 25));
        buttonPanel.add(singleThreadBtn);
        buttonPanel.add(concurrentThreadBtn);
        buttonPanel.add(new JLabel("Threads:"));
        buttonPanel.add(threadsField);
        buttonPanel.add(stopBtn);
        controlPanel.add(buttonPanel);
        add(controlPanel, BorderLayout.SOUTH);
        loadURLs("links.txt");
        singleThreadBtn.addActionListener(e -> startWorkers(1));
        concurrentThreadBtn.addActionListener(e -> {
            try {
                int threads = Integer.parseInt(threadsField.getText());
                startWorkers(threads);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number of threads");
            }
        });
        stopBtn.addActionListener(e -> stopWorkers());
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void loadURLs(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                tableModel.addRow(new Object[]{line, ""});
            }
            progressBar.setMaximum(tableModel.getRowCount());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading URLs: " + e.getMessage());
        }
    }

    private void startWorkers(int maxThreads) {
        singleThreadBtn.setEnabled(false);
        concurrentThreadBtn.setEnabled(false);
        stopBtn.setEnabled(true);
        runningLabel.setText("0");
        completedLabel.setText("0");
        elapsedLabel.setText("0ms");
        progressBar.setValue(0);
        Semaphore semaphore = new Semaphore(maxThreads);
        long startTime = System.currentTimeMillis();
        launcherThread = new Thread(() -> {
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                try {
                    semaphore.acquire();
                    if (Thread.interrupted()) {
                        break;
                    }
                    String url = (String) tableModel.getValueAt(i, 0);
                    new WebWorker(url, i, tableModel, runningLabel, completedLabel, progressBar, semaphore).start();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
            while (Integer.parseInt(runningLabel.getText()) > 1) {
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
            SwingUtilities.invokeLater(() -> {
                elapsedLabel.setText(String.format("%.3fs", (System.currentTimeMillis() - startTime) / 1000.0));
                singleThreadBtn.setEnabled(true);
                concurrentThreadBtn.setEnabled(true);
                stopBtn.setEnabled(false);
            });
        });
        launcherThread.start();
        updateRunningCount(1);
    }

    private void updateRunningCount(int delta) {
        SwingUtilities.invokeLater(() -> {
            int current = Integer.parseInt(runningLabel.getText());
            runningLabel.setText(String.valueOf(current + delta));
        });
    }

    private void stopWorkers() {
        if (launcherThread != null) launcherThread.interrupt();
        stopBtn.setEnabled(false);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new WebFrame());
    }
}