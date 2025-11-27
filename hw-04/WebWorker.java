import java.io.*;
import java.net.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.Semaphore;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class WebWorker extends Thread {
    private final String urlString;
    private final JLabel completedLabel;
    private final int row;
    private final DefaultTableModel tableModel;
    private final long startTime;
    private final JLabel runningLabel;
    private final Semaphore semaphore;
    private final JProgressBar progressBar;


    public WebWorker(String url, int row, DefaultTableModel tableModel, JLabel runningLabel, JLabel completedLabel, JProgressBar progressBar, Semaphore semaphore) {
        this.urlString = url;
        this.completedLabel = completedLabel;
        this.row = row;
        this.tableModel = tableModel;
        this.startTime = System.currentTimeMillis();
        this.runningLabel = runningLabel;
        this.semaphore = semaphore;
        this.progressBar = progressBar;
    }

    @Override
    public void run() {
        updateRunningCount(1);

        try {
            String result = download();
            updateTable(row, result);
        } finally {
            updateRunningCount(-1);
            updateCompletedCount(1);
            updateProgressBar();
            semaphore.release();
        }
    }

    private String download() {
        InputStream input = null;
        StringBuilder contents = new StringBuilder(1000);
        try {
            if (isInterrupted()) {
                return "interrupted";
            }
            URL url = new URL(urlString);
            URLConnection connection = url.openConnection();
            connection.setConnectTimeout(5000);
            connection.connect();
            if (isInterrupted()) {
                return "interrupted";
            }
            input = connection.getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(input));
            char[] buffer = new char[1000];
            int bytesRead;
            while ((bytesRead = reader.read(buffer, 0, buffer.length)) > 0) {
                if (isInterrupted()) {
                    return "interrupted";
                }
                contents.append(buffer, 0, bytesRead);
                Thread.sleep(100);
            }
            long endTime = System.currentTimeMillis();
            SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
            return String.format("%s %dms %d bytes", sdf.format(new Date(endTime)), (endTime - startTime), contents.length());
        } catch (MalformedURLException e) {
            return "err";
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "interrupted";
        } catch (IOException e) {
            return "err";
        } finally {
            try {
                if (input != null) {
                    input.close();
                }
            } catch (IOException ignored) {

            }
        }
    }

    private void updateRunningCount(final int delta) {
        SwingUtilities.invokeLater(() -> {
            int current = Integer.parseInt(runningLabel.getText());
            runningLabel.setText(String.valueOf(current + delta));
        });
    }

    private void updateTable(final int row, final String status) {
        SwingUtilities.invokeLater(() -> {tableModel.setValueAt(status, row, 1);});
    }

    private void updateProgressBar() {
        SwingUtilities.invokeLater(() -> {progressBar.setValue(progressBar.getValue() + 1);});
    }

    private void updateCompletedCount(final int delta) {
        SwingUtilities.invokeLater(() -> {
            int current = Integer.parseInt(completedLabel.getText());
            completedLabel.setText(String.valueOf(current + delta));
        });
    }
}