package ui;

import dao.ClassDAO;
import dao.ScoreDAO;
import dao.StudentDAO;
import dao.SubjectDAO;
import model.Score;
import model.Student;
import model.Subject;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class FormScore extends JFrame {

    private JPanel MainJPanel;
    private JTable tableScore;
    private JComboBox cbStudent;
    private JComboBox cbSubject;
    private JTextField txtScoreId;
    private JTextField txtScoreValue;
    private JButton btnAdd, btnUpdate, btnDelete, btnClear;

    DefaultTableModel model;

    public FormScore() {
        setTitle("Quản lý Điểm Sinh Viên");
        setContentPane(MainJPanel);
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        model = new DefaultTableModel();
        model.setColumnIdentifiers(new Object[]{"ID", "Học sinh", "Lớp", "Môn học", "Điểm"});
        tableScore.setModel(model);

        loadStudentCombo();
        loadSubjectCombo();
        loadDataTable();

        btnAdd.addActionListener(e -> addScore());
        btnUpdate.addActionListener(e -> updateScore());
        btnDelete.addActionListener(e -> deleteScore());
        btnClear.addActionListener(e -> clearForm());

        tableScore.getSelectionModel().addListSelectionListener(e -> tableRowClick());
    }

    private void loadStudentCombo() {
        cbStudent.removeAllItems();
        ArrayList<Student> list = StudentDAO.getAllStudents();
        for (Student s : list) {
            String className = ClassDAO.getClassNameById(s.getClassId());
            cbStudent.addItem(s.getStudentId() + " - " + s.getFullName() + " (" + className + ")");
        }
    }

    private void loadSubjectCombo() {
        cbSubject.removeAllItems();
        ArrayList<Subject> list = SubjectDAO.getAllSubjects();
        for (Subject s : list) {
            cbSubject.addItem(s.getSubjectId() + " - " + s.getSubjectName());
        }
    }

    private void loadDataTable() {
        model.setRowCount(0);
        ArrayList<Score> list = ScoreDAO.getAllScores();
        for (Score sc : list) {
            Student st = StudentDAO.getStudentById(sc.getStudentId());
            String className = ClassDAO.getClassNameById(st.getClassId());
            Subject sub = SubjectDAO.getSubjectById(sc.getSubjectId());
            model.addRow(new Object[]{
                    sc.getScoreId(),
                    st.getFullName(),
                    className,
                    sub.getSubjectName(),
                    sc.getScore()
            });
        }
    }

    private void addScore() {
        try {
            int studentId = Integer.parseInt(cbStudent.getSelectedItem().toString().split(" - ")[0]);
            int subjectId = Integer.parseInt(cbSubject.getSelectedItem().toString().split(" - ")[0]);
            float score = Float.parseFloat(txtScoreValue.getText());

            if (ScoreDAO.insertScore(studentId, subjectId, score)) {
                JOptionPane.showMessageDialog(this, "Thêm điểm thành công!");
                loadDataTable();
                clearForm();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
        }
    }

    private void updateScore() {
        try {
            int scoreId = Integer.parseInt(txtScoreId.getText());
            int studentId = Integer.parseInt(cbStudent.getSelectedItem().toString().split(" - ")[0]);
            int subjectId = Integer.parseInt(cbSubject.getSelectedItem().toString().split(" - ")[0]);
            float score = Float.parseFloat(txtScoreValue.getText());

            if (ScoreDAO.updateScore(scoreId, studentId, subjectId, score)) {
                JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
                loadDataTable();
                clearForm();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
        }
    }

    private void deleteScore() {
        try {
            int scoreId = Integer.parseInt(txtScoreId.getText());
            if (ScoreDAO.deleteScore(scoreId)) {
                JOptionPane.showMessageDialog(this, "Xóa thành công!");
                loadDataTable();
                clearForm();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
        }
    }

    private void clearForm() {
        txtScoreId.setText("");
        txtScoreValue.setText("");
        cbStudent.setSelectedIndex(0);
        cbSubject.setSelectedIndex(0);
    }

    private void tableRowClick() {
        int row = tableScore.getSelectedRow();
        if (row >= 0) {
            txtScoreId.setText(model.getValueAt(row, 0).toString());
            cbStudent.setSelectedItem(model.getValueAt(row, 1).toString() + " (" + model.getValueAt(row, 2).toString() + ")");
            cbSubject.setSelectedItem(model.getValueAt(row, 3).toString());
            txtScoreValue.setText(model.getValueAt(row, 4).toString());
        }
    }
}
