package ui;

import dao.AccountDAO;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormLogin extends JFrame {

    private JButton Login;
    private JTextField txtAccount;
    private JPasswordField txtPassWord;
    private JPanel MainJPanel;

    public FormLogin() {
        setTitle("Đăng nhập hệ thống");
        setContentPane(MainJPanel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 250);
        setLocationRelativeTo(null);

        Login.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String user = txtAccount.getText().trim();
                String pass = String.valueOf(txtPassWord.getPassword());

                if (user.isEmpty() || pass.isEmpty()) {
                    JOptionPane.showMessageDialog(FormLogin.this,
                            "Vui lòng nhập đầy đủ tài khoản và mật khẩu!");
                    return;
                }

                boolean check = AccountDAO.checkLogin(user, pass);

                if (check) {
                    JOptionPane.showMessageDialog(FormLogin.this, "Đăng nhập thành công!");

                    // Mở form chính
                    FormMain main = new FormMain();
                    main.setVisible(true);

                    dispose();  // đóng form login
                } else {
                    JOptionPane.showMessageDialog(FormLogin.this,
                            "Sai tài khoản hoặc mật khẩu!");
                }
            }
        });
    }

    public static void main(String[] args) {
        new FormLogin().setVisible(true);
    }
}
