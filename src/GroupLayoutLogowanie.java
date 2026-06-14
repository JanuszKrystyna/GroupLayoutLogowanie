import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GroupLayoutLogowanie extends JFrame {
    // Deklaracja komponentów
    private JLabel lblLogin;
    private JLabel lblHaslo;
    private JLabel lblSerwer;
    private JTextField txtLogin;
    private JTextField txtHaslo;
    private JTextField txtSerwer;
    private JButton btnPolacz;
    private JButton btnAnuluj;
    private JLabel lblStatus;

    public GroupLayoutLogowanie() {
        // Ustawienia okna
        setTitle("Logowanie do serwera (GroupLayout)");
        setSize(400, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Tworzymy panel
        JPanel panel = new JPanel();

        // Tworzymy GroupLayout i przypisujemy do panelu
        GroupLayout layout = new GroupLayout(panel);
        panel.setLayout(layout);

        // Automatyczne odstępy między komponentami i od krawędzi kontenera
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        // Tworzenie komponentów
        lblLogin = new JLabel("Login:");
        lblHaslo = new JLabel("Hasło:");
        lblSerwer = new JLabel("Serwer:");

        txtLogin = new JTextField(15);
        txtHaslo = new JTextField(15);
        txtSerwer = new JTextField(15);

        btnPolacz = new JButton("Połącz");
        btnAnuluj = new JButton("Anuluj");

        lblStatus = new JLabel(" ");
        lblStatus.setForeground(Color.GRAY);

        // === Definicja układu POZIOMEGO ===
        // Dwie kolumny: etykiety (parallel) → pola/przyciski (parallel)
        layout.setHorizontalGroup(
                layout.createSequentialGroup()
                        // Kolumna 1: etykiety – wyrównane do prawej (TRAILING)
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
                                .addComponent(lblLogin)
                                .addComponent(lblHaslo)
                                .addComponent(lblSerwer)
                        )
                        // Kolumna 2: pola tekstowe i przyciski
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                .addComponent(txtLogin)
                                .addComponent(txtHaslo)
                                .addComponent(txtSerwer)
                                // Przyciski w jednym wierszu (sequential w ramach kolumny)
                                .addGroup(layout.createSequentialGroup()
                                        .addComponent(btnPolacz)
                                        .addComponent(btnAnuluj))
                                .addComponent(lblStatus)
                        )
        );
        // === Definicja układu PIONOWEGO ===
        // Każdy wiersz to grupa parallel (elementy na tej samej wysokości)
        layout.setVerticalGroup(
                layout.createSequentialGroup()
                        // Wiersz 1: login
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(lblLogin)
                                .addComponent(txtLogin))
                        // Wiersz 2: hasło
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(lblHaslo)
                                .addComponent(txtHaslo))
                        // Wiersz 3: serwer
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(lblSerwer)
                                .addComponent(txtSerwer))
                        // Wiersz 4: przyciski
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                                .addComponent(btnPolacz)
                                .addComponent(btnAnuluj))
                        // Wiersz 5: status
                        .addComponent(lblStatus)
        );
        // Dodajemy panel do okna
        add(panel);
        // === Obsługa zdarzeń ===
        btnPolacz.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (txtLogin.getText().trim().isEmpty() ||
                        txtHaslo.getText().trim().isEmpty() ||
                        txtSerwer.getText().trim().isEmpty()) {
                    lblStatus.setForeground(Color.RED);
                    lblStatus.setText("Wypełnij wszystkie pola logowania.");
                } else {
                    lblStatus.setForeground(new Color(0, 128, 0));
                    lblStatus.setText("Łączenie z serwerem: " + txtSerwer.getText());
                }
            }
        });
        btnAnuluj.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                txtLogin.setText("");
                txtHaslo.setText("");
                txtSerwer.setText("");
                lblStatus.setForeground(Color.GRAY);
                lblStatus.setText("Anulowano logowanie.");
            }
        });
        setVisible(true);
    }

    public static void main(String[] args) {
        new GroupLayoutLogowanie();
    }
}