package ui;

import dao.ClassDAO;
import model.Class;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class FormClass extends JFrame {

    private JTable tableClass;
    private JPanel MainJPanel;
    private JTextField txtClassId;
    private JTextField txtClassName;
    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnClear;

    DefaultTableModel model;

    public FormClass() {
        setTitle("Quản lý Lớp");
        setContentPane(MainJPanel);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Table
        model = new DefaultTableModel();
        model.setColumnIdentifiers(new Object[]{"ID", "Tên Lớp"});
        tableClass.setModel(model);

        loadDataTable();

        // Nút chức năng
        btnAdd.addActionListener(e -> addClass());
        btnUpdate.addActionListener(e -> updateClass());
        btnDelete.addActionListener(e -> deleteClass());
        btnClear.addActionListener(e -> clearForm());

        // Click vào bảng
        tableClass.getSelectionModel().addListSelectionListener(e -> tableRowClick());
    }

    private void loadDataTable() {
        model.setRowCount(0);
        ArrayList<Class> list = ClassDAO.getAllClass();
        for (Class c : list) {
            model.addRow(new Object[]{c.getClassId(), c.getClassName()});
        }
    }

    private void addClass() {
        String className = txtClassName.getText();
        if (className.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tên lớp không được để trống!");
            return;
        }
        if (ClassDAO.insertClass(className)) {
            JOptionPane.showMessageDialog(this, "Thêm lớp thành công!");
            loadDataTable();
            clearForm();
        }
    }

    private void updateClass() {
        if (txtClassId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Chọn lớp cần cập nhật!");
            return;
        }
        int classId = Integer.parseInt(txtClassId.getText());
        String className = txtClassName.getText();
        if (ClassDAO.updateClass(classId, className)) {
            JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
            loadDataTable();
            clearForm();
        }
    }

    private void deleteClass() {
        if (txtClassId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Chọn lớp cần xóa!");
            return;
        }
        int classId = Integer.parseInt(txtClassId.getText());
        if (ClassDAO.deleteClass(classId)) {
            JOptionPane.showMessageDialog(this, "Xóa thành công!");
            loadDataTable();
            clearForm();
        }
    }

    private void clearForm() {
        txtClassId.setText("");
        txtClassName.setText("");
    }

    private void tableRowClick() {
        int row = tableClass.getSelectedRow();
        if (row >= 0) {
            txtClassId.setText(model.getValueAt(row, 0).toString());
            txtClassName.setText(model.getValueAt(row, 1).toString());
        }
    }
}
