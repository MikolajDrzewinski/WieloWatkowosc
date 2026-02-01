import javax.swing.*;
import java.awt.*;

public class GlownyView extends JFrame {
    private JTextField userField;
    private JPasswordField passField;
    private JButton loginButton;
    private JLabel statusLabel;

    public GlownyView() {
        setTitle("System Logowania");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 1));

        JPanel userPanel = new JPanel();
        userPanel.add(new JLabel("Login:"));
        userField = new JTextField(15);
        userPanel.add(userField);

        JPanel passPanel = new JPanel();
        passPanel.add(new JLabel("Hasło:"));
        passField = new JPasswordField(15);
        passPanel.add(passField);

        loginButton = new JButton("Zaloguj");
        statusLabel = new JLabel("Podaj dane", SwingConstants.CENTER);

        add(userPanel);
        add(passPanel);
        add(loginButton);
        add(statusLabel);
    }

    public String getUser() { return userField.getText(); }
    public String getPass() { return new String(passField.getPassword()); }
    public JButton getLoginButton() { return loginButton; }

    public void setStatus(String text) {
        statusLabel.setText(text);
    }

    public void setButtonEnabled(boolean enabled) {
        loginButton.setEnabled(enabled);
    }
}