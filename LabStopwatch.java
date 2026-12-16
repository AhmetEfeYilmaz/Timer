 package labstopwatch;


import javax.swing.*;
import java.awt.*;

public class LabStopwatch extends JFrame {

    private int elapsedSeconds = 0;
    private int recordCount = 0;

    private final JLabel timeLabel;
    private final JTextArea recordedTimesArea;
    private final Timer timer;

    public LabStopwatch() {
        setTitle("Lab Stopwatch");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 350);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // 1. Üst Panel: Geçen Süre (JLabel) ve Kontroller
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        timeLabel = new JLabel("00:00", SwingConstants.CENTER);
        timeLabel.setFont(new Font("SansSerif", Font.BOLD, 42));
        topPanel.add(timeLabel, BorderLayout.NORTH);

        // Buton Paneli (2x2 Grid)
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        JButton startButton = new JButton("Start");
        JButton stopButton = new JButton("Stop");
        JButton recordButton = new JButton("Record");
        JButton restartButton = new JButton("Restart");

        buttonPanel.add(startButton);
        buttonPanel.add(stopButton);
        buttonPanel.add(recordButton);
        buttonPanel.add(restartButton);

        topPanel.add(buttonPanel, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);

        // 2. Alt Panel: Kaydedilen Süreler (JTextArea)
        recordedTimesArea = new JTextArea();
        recordedTimesArea.setEditable(false);
        recordedTimesArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
        JScrollPane scrollPane = new JScrollPane(recordedTimesArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Recorded times"));

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 15, 15));
        bottomPanel.add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.CENTER);

        // 3. Tek bir javax.swing.Timer ile saniye sayımı (1000 ms = 1 saniye)
        timer = new Timer(1000, e -> {
            elapsedSeconds++;
            updateDisplay();
        });

        // Start: Kaldığı yerden devam eder, tekrar tıklanırsa hızı bozmaz
        startButton.addActionListener(e -> {
            if (!timer.isRunning()) {
                timer.start();
            }
        });

        // Stop: Sayımı duraklatır, mevcut süreyi ekranda tutar
        stopButton.addActionListener(e -> timer.stop());

        // Record: Mevcut süreyi alt satıra ekler, sayacı durdurmaz
        recordButton.addActionListener(e -> {
            recordCount++;
            recordedTimesArea.append(recordCount + " " + formatTime(elapsedSeconds) + "\n");
        });

        // Restart: Süreyi ve kayıtları sıfırlar, anında yeniden başlatır
        restartButton.addActionListener(e -> {
            elapsedSeconds = 0;
            recordCount = 0;
            updateDisplay();
            recordedTimesArea.setText("");
            timer.restart();
        });
    }

    private void updateDisplay() {
        timeLabel.setText(formatTime(elapsedSeconds));
    }

    private String formatTime(int totalSeconds) {
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LabStopwatch().setVisible(true));
    }
}
