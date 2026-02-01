import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Zawieszajace extends JFrame {
    private JButton startButton;
    private JLabel statusLabel;

    public Zawieszajace() {
        setTitle("Zawieszające");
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
                for (int i = 0; i < 5; i++) {
                    try {
                        Thread.sleep(1000); // BLOKADA UI
                        statusLabel.setText("Pracuję... " + (i + 1) + "s");
                    } catch (InterruptedException ex) {
                        ex.printStackTrace();
                    }
                }
                statusLabel.setText("Zakończono blokadę.");
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Zawieszajace().setVisible(true));
    }
}