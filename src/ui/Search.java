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

public class Search extends JFrame {

    private JPanel MainJPanel;
    private JTable table;
    private JComboBox cbClass;
    private JComboBox cbSubject;
    private JButton btnShow;

    private DefaultTableModel model;

    public Search() {
        setTitle("Tìm kiếm sinh viên theo lớp và môn học");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setContentPane(MainJPanel);

        // --- Tạo bảng ---
        model = new DefaultTableModel();
        model.setColumnIdentifiers(new Object[]{"Mã SV", "Họ Tên", "Ngày Sinh", "Giới Tính", "Môn học", "Điểm"});
        table.setModel(model);

        // --- Load comboBox ---
        loadClassCombo();
        loadSubjectCombo();

        // --- Nút hiển thị ---
        btnShow.addActionListener(e -> showClassScores());
    }

    // Load danh sách lớp
    private void loadClassCombo() {
        cbClass.removeAllItems();
        ArrayList<model.Class> classes = ClassDAO.getAllClass();
        for (model.Class c : classes) {
            cbClass.addItem(c.getClassId() + " - " + c.getClassName());
        }
    }

    // Load danh sách môn
    private void loadSubjectCombo() {
        cbSubject.removeAllItems();
        cbSubject.addItem("Tất cả"); // mặc định hiển thị tất cả môn
        ArrayList<Subject> subjects = SubjectDAO.getAllSubjects();
        for (Subject s : subjects) {
            cbSubject.addItem(s.getSubjectId() + " - " + s.getSubjectName());
        }
    }

    // Hiển thị dữ liệu theo lớp và môn
    private void showClassScores() {
        if (cbClass.getSelectedItem() == null || cbSubject.getSelectedItem() == null) return;

        int classId = Integer.parseInt(cbClass.getSelectedItem().toString().split(" - ")[0]);
        String subjectSelected = cbSubject.getSelectedItem().toString();
        Integer subjectId = null;

        if (!subjectSelected.equals("Tất cả")) {
            subjectId = Integer.parseInt(subjectSelected.split(" - ")[0]);
        }

        model.setRowCount(0); // xóa dữ liệu cũ

        ArrayList<Score> scores = ScoreDAO.searchScores(classId, subjectId);
        for (Score sc : scores) {
            Student st = StudentDAO.getStudentById(sc.getStudentId());
            Subject sub = SubjectDAO.getSubjectById(sc.getSubjectId());
            model.addRow(new Object[]{
                    st.getStudentId(),
                    st.getFullName(),
                    st.getBirth(),
                    st.getGender(),
                    sub.getSubjectName(),
                    sc.getScore()
            });
        }
    }

    // Main test
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Search f = new Search();
            f.setVisible(true);
        });
    }
}
