//epiej używać setEnabled(false) zamiast setVisible(false), gdy chcemy,
// aby element pozostał widoczny dla użytkownika
// ale nie był możliwy do użycia. Dzięki temu użytkownik wie, że dana funkcja istnieje,
// ale nie ma do niej uprawnień lub nie jest aktualnie dostępna.
import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch(Exception e){}

        new LoginDialog(null);
    }
}

class Session {

    public static String user;
    public static String role;

}

class LoginDialog extends JDialog {

    JTextField loginField;
    JPasswordField passwordField;

    LoginDialog(JFrame parent) {

        super(parent, "Logowanie", true);

        setSize(300,200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3,2,10,10));

        add(new JLabel("Login:"));
        loginField = new JTextField();
        add(loginField);

        add(new JLabel("Hasło:"));
        passwordField = new JPasswordField();
        add(passwordField);

        JButton loginButton = new JButton("Zaloguj");
        add(new JLabel());
        add(loginButton);

        loginButton.addActionListener(e -> login());

        setVisible(true);
    }

    void login() {

        String login = loginField.getText();
        String pass = new String(passwordField.getPassword());

        // symulacja sprawdzenia w bazie
        if(login.equals("admin") && pass.equals("admin123")) {

            Session.user = "admin";
            Session.role = "ADMIN";

            new MainWindow();
            dispose();
        }
        else if(login.equals("user") && pass.equals("user123")) {

            Session.user = "user";
            Session.role = "USER";

            new MainWindow();
            dispose();
        }
        else {

            JOptionPane.showMessageDialog(this,"Błędny login lub hasło!");

        }
    }
}

class MainWindow extends JFrame {

    JLabel statusBar;

    MainWindow() {

        setTitle("System Obsługi Sklepu");
        setSize(600,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JMenuBar menuBar = new JMenuBar();

        JMenu sprzedaz = new JMenu("Sprzedaż");
        JMenu raporty = new JMenu("Raporty");
        JMenu users = new JMenu("Zarządzanie Użytkownikami");

        menuBar.add(sprzedaz);
        menuBar.add(raporty);

        if(Session.role.equals("ADMIN")) {
            menuBar.add(users);
        }

        if(Session.role.equals("USER")) {
            raporty.setEnabled(false);
        }

        setJMenuBar(menuBar);

        statusBar = new JLabel(
                "Zalogowano jako: " +
                        Session.user +
                        " | Rola: " +
                        Session.role
        );

        statusBar.setBorder(BorderFactory.createEmptyBorder(5,5,5,5));

        add(statusBar, BorderLayout.SOUTH);

        setVisible(true);
    }
}