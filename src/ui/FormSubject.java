package ui;

import dao.SubjectDAO;
import model.Subject;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class FormSubject extends JFrame {

    private JTable tableSubject;
    private JPanel MainJPanel;
    private JTextField txtSubjectId;
    private JTextField txtSubjectName;
    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnClear;

    DefaultTableModel model;

    public FormSubject() {
        setTitle("Quản lý Môn học");
        setContentPane(MainJPanel);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Table
        model = new DefaultTableModel();
        model.setColumnIdentifiers(new Object[]{"ID", "Tên Môn"});
        tableSubject.setModel(model);

        loadDataTable();

        // Nút chức năng
        btnAdd.addActionListener(e -> addSubject());
        btnUpdate.addActionListener(e -> updateSubject());
        btnDelete.addActionListener(e -> deleteSubject());
        btnClear.addActionListener(e -> clearForm());

        // Click vào bảng
        tableSubject.getSelectionModel().addListSelectionListener(e -> tableRowClick());
    }

    private void loadDataTable() {
        model.setRowCount(0);
        ArrayList<Subject> list = SubjectDAO.getAllSubjects();
        for (Subject s : list) {
            model.addRow(new Object[]{s.getSubjectId(), s.getSubjectName()});
        }
    }

    private void addSubject() {
        String name = txtSubjectName.getText();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tên môn không được để trống!");
            return;
        }
        if (SubjectDAO.insertSubject(name)) {
            JOptionPane.showMessageDialog(this, "Thêm môn học thành công!");
            loadDataTable();
            clearForm();
        }
    }

    private void updateSubject() {
        if (txtSubjectId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Chọn môn học cần cập nhật!");
            return;
        }
        int id = Integer.parseInt(txtSubjectId.getText());
        String name = txtSubjectName.getText();
        if (SubjectDAO.updateSubject(id, name)) {
            JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
            loadDataTable();
            clearForm();
        }
    }

    private void deleteSubject() {
        if (txtSubjectId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Chọn môn học cần xóa!");
            return;
        }
        int id = Integer.parseInt(txtSubjectId.getText());
        if (SubjectDAO.deleteSubject(id)) {
            JOptionPane.showMessageDialog(this, "Xóa thành công!");
            loadDataTable();
            clearForm();
        }
    }

    private void clearForm() {
        txtSubjectId.setText("");
        txtSubjectName.setText("");
    }

    private void tableRowClick() {
        int row = tableSubject.getSelectedRow();
        if (row >= 0) {
            txtSubjectId.setText(model.getValueAt(row, 0).toString());
            txtSubjectName.setText(model.getValueAt(row, 1).toString());
        }
    }
}
