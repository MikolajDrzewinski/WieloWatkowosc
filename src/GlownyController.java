import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GlownyController {
    private GlownyView view;
    private UzytkownikModel model;

    public GlownyController(GlownyView view, UzytkownikModel model) {
        this.view = view;
        this.model = model;
        initController();
    }

    private void initController() {
        view.getLoginButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performLogin();
            }
        });
    }

    private void performLogin() {
        new SwingWorker<Boolean, Void>() {
            @Override
            protected Boolean doInBackground() throws Exception {
                return model.walidujLogowanie(view.getUser(), view.getPass());
            }

            @Override
            protected void done() {
                try {
                    boolean result = get();
                    if (result) {
                        view.setStatus("Logowanie pomyślne!");
                    } else {
                        view.setStatus("Błędny login lub hasło!");
                    }
                } catch (Exception e) {
                    view.setStatus("Błąd: " + e.getMessage());
                } finally {
                    view.setButtonEnabled(true);
                }
            }
        }.execute();

        view.setButtonEnabled(false);
        view.setStatus("Trwa weryfikacja danych...");
    }
}