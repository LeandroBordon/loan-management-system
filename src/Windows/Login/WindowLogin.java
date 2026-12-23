package Windows.Login;

import Windows.Window.WindowUI;

import javax.swing.*;

public class WindowLogin extends WindowUI {
    private JPanel panel1;
    private JTextField textField1;
    private JPasswordField passwordField1;
    private JButton loginButton;
    private JButton cancelButton;

    public WindowLogin() {
        setContentPane(panel1);
        setLocationRelativeTo(null);
        JTextField jTextField1 = new JTextField(20);
        textField1.setColumns(20);
    }
}
