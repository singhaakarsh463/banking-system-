package gui;

import model.Account;
import model.Transaction;
import model.User;
import service.BankService;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class BankingGUI extends JFrame {

```
private static final Color BG = new Color(0xF7F5F2);
private static final Color CARD = Color.WHITE;
private static final Color ACCENT = new Color(0x2A7C6F);
private static final Color TEXT = new Color(0x1E2A2A);
private static final Color SUBTEXT = new Color(0x6B7E7E);
private static final Color DANGER = new Color(0xC0392B);

private static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 22);
private static final Font FONT_LABEL = new Font("Segoe UI", Font.PLAIN, 13);
private static final Font FONT_SMALL = new Font("Segoe UI", Font.PLAIN, 11);
private static final Font FONT_BOLD = new Font("Segoe UI", Font.BOLD, 14);

private final BankService bank = new BankService();
private User currentUser = null;

private final CardLayout cardLayout = new CardLayout();
private final JPanel rootPanel = new JPanel(cardLayout);

public BankingGUI() {
    super("JavaBank");

    setDefaultCloseOperation(EXIT_ON_CLOSE);
    setSize(900, 600);
    setLocationRelativeTo(null);

    rootPanel.setBackground(BG);

    rootPanel.add(buildLoginPanel(), "LOGIN");
    rootPanel.add(buildRegisterPanel(), "REGISTER");

    add(rootPanel);
    setVisible(true);
}

// ================= LOGIN =================
private JPanel buildLoginPanel() {
    JPanel outer = new JPanel(new GridBagLayout());
    outer.setBackground(BG);

    JPanel card = new JPanel();
    card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
    card.setBackground(CARD);
    card.setBorder(new EmptyBorder(40, 50, 40, 50));

    Dimension size = new Dimension(260, 38);

    JLabel title = new JLabel("🏦 JavaBank");
    title.setFont(FONT_TITLE);
    title.setForeground(ACCENT);
    title.setAlignmentX(Component.CENTER_ALIGNMENT);

    JLabel subtitle = new JLabel("Sign in");
    subtitle.setFont(FONT_BOLD);
    subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

    JTextField user = new JTextField();
    styleField(user, size);

    JPasswordField pass = new JPasswordField();
    styleField(pass, size);

    JLabel error = new JLabel("");
    error.setForeground(DANGER);
    error.setAlignmentX(Component.CENTER_ALIGNMENT);

    JButton login = new JButton("Sign In");
    styleButton(login, size);

    login.addActionListener(e -> {
        String u = user.getText();
        String p = new String(pass.getPassword());

        currentUser = bank.login(u, p);

        if (currentUser == null) {
            error.setText("Invalid login");
        } else {
            JOptionPane.showMessageDialog(this, "Login Successful!");
        }
    });

    card.add(title);
    card.add(Box.createRigidArea(new Dimension(0, 20)));
    card.add(subtitle);
    card.add(Box.createRigidArea(new Dimension(0, 20)));

    card.add(new JLabel("Username"));
    card.add(user);

    card.add(Box.createRigidArea(new Dimension(0, 10)));

    card.add(new JLabel("Password"));
    card.add(pass);

    card.add(Box.createRigidArea(new Dimension(0, 10)));
    card.add(error);

    card.add(Box.createRigidArea(new Dimension(0, 20)));
    card.add(login);

    outer.add(card);
    return outer;
}

// ================= REGISTER =================
private JPanel buildRegisterPanel() {
    JPanel outer = new JPanel(new GridBagLayout());
    outer.setBackground(BG);

    JPanel card = new JPanel();
    card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
    card.setBackground(CARD);
    card.setBorder(new EmptyBorder(40, 50, 40, 50));

    Dimension size = new Dimension(260, 38);

    JLabel title = new JLabel("Create Account");
    title.setFont(FONT_TITLE);
    title.setAlignmentX(Component.CENTER_ALIGNMENT);

    JTextField name = new JTextField();
    JTextField user = new JTextField();
    JPasswordField pass = new JPasswordField();

    styleField(name, size);
    styleField(user, size);
    styleField(pass, size);

    JLabel error = new JLabel("");
    error.setForeground(DANGER);

    JButton register = new JButton("Register");
    styleButton(register, size);

    register.addActionListener(e -> {
        boolean ok = bank.register(
                user.getText(),
                new String(pass.getPassword()),
                name.getText()
        );

        if (ok) error.setText("Account created!");
        else error.setText("Username taken");
    });

    card.add(title);
    card.add(Box.createRigidArea(new Dimension(0, 20)));

    card.add(new JLabel("Full Name"));
    card.add(name);

    card.add(Box.createRigidArea(new Dimension(0, 10)));

    card.add(new JLabel("Username"));
    card.add(user);

    card.add(Box.createRigidArea(new Dimension(0, 10)));

    card.add(new JLabel("Password"));
    card.add(pass);

    card.add(Box.createRigidArea(new Dimension(0, 10)));
    card.add(error);

    card.add(Box.createRigidArea(new Dimension(0, 20)));
    card.add(register);

    outer.add(card);
    return outer;
}

// ================= STYLING =================
private void styleField(JTextField f, Dimension size) {
    f.setMaximumSize(size);
    f.setPreferredSize(size);
    f.setBackground(new Color(0xF0EEEB));
    f.setBorder(new EmptyBorder(5, 10, 5, 10));
}

private void styleButton(JButton b, Dimension size) {
    b.setMaximumSize(size);
    b.setBackground(ACCENT);
    b.setForeground(Color.WHITE);
    b.setFocusPainted(false);
}

public static void main(String[] args) {
    SwingUtilities.invokeLater(BankingGUI::new);
}
```

}
