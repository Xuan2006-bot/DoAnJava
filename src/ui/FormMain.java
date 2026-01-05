package ui;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormMain extends JFrame {

    private JPanel mainPanel;
    private JButton btnStudent;
    private JButton btnClass;
    private JButton btnSubject;
    private JButton btnScore;
    private JButton btnLogout;
    private JPanel MainJPanel;
    private JButton btnSearch;

    public FormMain() {
        setTitle("Menu Chính");
        setContentPane(MainJPanel);
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // mở form Student
        btnStudent.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                FormStudent f = new FormStudent();
                f.setVisible(true);
            }
        });

        btnClass.addActionListener(e -> {
            FormClass f = new FormClass();
            f.setVisible(true);
        });

        btnSubject.addActionListener(e -> {
            FormSubject f = new FormSubject();
            f.setVisible(true);
        });

        btnScore.addActionListener(e -> {
            FormScore f = new FormScore();
            f.setVisible(true);
        });

        btnSearch.addActionListener(e -> {
            Search f = new Search();
            f.setVisible(true);
        });

        btnLogout.addActionListener(e -> {
            dispose(); // đóng menu
            new FormLogin().setVisible(true);
        });
    }
}
