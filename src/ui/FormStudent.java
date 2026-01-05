package ui;

import dao.StudentDAO;
import model.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.util.ArrayList;

public class FormStudent extends JFrame {

    private JTable tableStudent;
    private JPanel MainJPanel;
    private JTextField txtStudentId;
    private JTextField txtFullName;
    private JTextField txtBirth;
    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnClear;
    private JComboBox cbGender;
    private JComboBox cbClass;

    DefaultTableModel model;

    public FormStudent() {
        setTitle("Quản lý sinh viên");
        setContentPane(MainJPanel);
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Table
        model = new DefaultTableModel();
        model.setColumnIdentifiers(new Object[]{"ID", "Họ Tên", "Ngày Sinh", "Giới Tính", "Lớp"});
        tableStudent.setModel(model);

        loadGenderCombo();
        loadClassCombo();
        loadDataTable();

        btnAdd.addActionListener(e -> addStudent());
        btnUpdate.addActionListener(e -> updateStudent());
        btnDelete.addActionListener(e -> deleteStudent());
        btnClear.addActionListener(e -> clearForm());

        tableStudent.getSelectionModel().addListSelectionListener(e -> tableRowClick());
    }

    private void loadGenderCombo() {
        cbGender.removeAllItems();
        cbGender.addItem("Nam");
        cbGender.addItem("Nữ");
    }

    private void loadClassCombo() {
        cbClass.removeAllItems();
        try {
            Connection conn = dao.DBConnection.getConnection();
            String sql = "SELECT class_id, class_name FROM class";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                cbClass.addItem(rs.getInt("class_id") + " - " + rs.getString("class_name"));
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadDataTable() {
        model.setRowCount(0);
        ArrayList<Student> list = StudentDAO.getAllStudents();
        for (Student st : list) {
            model.addRow(new Object[]{
                    st.getStudentId(),
                    st.getFullName(),
                    st.getBirth(),
                    st.getGender(),
                    st.getClassId()
            });
        }
    }

    private int getSelectedClassId() {
        String selected = cbClass.getSelectedItem().toString();
        return Integer.parseInt(selected.split(" - ")[0]);
    }

    private void addStudent() {
        Student st = new Student(
                0,
                txtFullName.getText(),
                txtBirth.getText(),
                cbGender.getSelectedItem().toString(),
                getSelectedClassId()
        );

        if (StudentDAO.insertStudent(st)) {
            JOptionPane.showMessageDialog(this, "Thêm thành công!");
            loadDataTable();
            clearForm();
        }
    }

    private void updateStudent() {
        Student st = new Student(
                Integer.parseInt(txtStudentId.getText()),
                txtFullName.getText(),
                txtBirth.getText(),
                cbGender.getSelectedItem().toString(),
                getSelectedClassId()
        );

        if (StudentDAO.updateStudent(st)) {
            JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
            loadDataTable();
            clearForm();
        }
    }

    private void deleteStudent() {
        int id = Integer.parseInt(txtStudentId.getText());
        if (StudentDAO.deleteStudent(id)) {
            JOptionPane.showMessageDialog(this, "Xóa thành công!");
            loadDataTable();
            clearForm();
        }
    }

    private void clearForm() {
        txtStudentId.setText("");
        txtFullName.setText("");
        txtBirth.setText("");
        cbGender.setSelectedIndex(0);
        cbClass.setSelectedIndex(0);
    }

    private void tableRowClick() {
        int row = tableStudent.getSelectedRow();
        if (row >= 0) {
            txtStudentId.setText(model.getValueAt(row, 0).toString());
            txtFullName.setText(model.getValueAt(row, 1).toString());
            txtBirth.setText(model.getValueAt(row, 2).toString());
            cbGender.setSelectedItem(model.getValueAt(row, 3).toString());

            int classId = Integer.parseInt(model.getValueAt(row, 4).toString());
            for (int i = 0; i < cbClass.getItemCount(); i++) {
                if (cbClass.getItemAt(i).toString().startsWith(classId + " -")) {
                    cbClass.setSelectedIndex(i);
                    break;
                }
            }
        }
    }
}
