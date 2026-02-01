import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class Dzialajace extends JFrame {
    private JButton startButton;
    private JLabel statusLabel;

    public Dzialajace() {
        setTitle("Dzialajace");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        startButton = new JButton("Start");
        statusLabel = new JLabel("Gotowy");

        add(startButton);
        add(statusLabel);

        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startWorker();
            }
        });
    }

    private void startWorker() {
        SwingWorker<Void, String> worker = new SwingWorker<Void, String>() {
            @Override
            protected Void doInBackground() throws Exception {
                for (int i = 0; i < 5; i++) {
                    Thread.sleep(1000);
                    publish("Pracuję... " + (i + 1) + "s");
                }
                return null;
            }

            @Override
            protected void process(List<String> chunks) {
                String latestStatus = chunks.get(chunks.size() - 1);
                statusLabel.setText(latestStatus);
            }

            @Override
            protected void done() {
                statusLabel.setText("Zakończono pomyślnie!");
            }
        };

        worker.execute();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Dzialajace().setVisible(true));
    }
}