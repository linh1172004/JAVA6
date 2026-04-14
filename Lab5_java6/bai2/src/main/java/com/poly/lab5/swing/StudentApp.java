package com.poly.lab5.swing;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class StudentApp extends JFrame {

    // Form fields
    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtMark;
    private JRadioButton rdMale;
    private JRadioButton rdFemale;
    private ButtonGroup genderGroup;

    // Buttons
    private JButton btnCreate;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnReset;

    // Table
    private JTable table;
    private DefaultTableModel tableModel;

    // Lưu key đang chọn
    private String selectedKey = null;
    // Lưu danh sách entries để lấy key theo row
    private List<Map.Entry<String, Student>> entries;

    public StudentApp() {
        setTitle("Quản lý sinh viên");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 550);
        setLocationRelativeTo(null);
        initComponents();
        loadTable();
    }

    private void initComponents() {
        // ---- Form Panel ----
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Id
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        formPanel.add(new JLabel("Id"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        txtId = new JTextField(20);
        formPanel.add(txtId, gbc);

        // Full Name
        gbc.gridx = 2; gbc.weightx = 0;
        formPanel.add(new JLabel("Full Name"), gbc);
        gbc.gridx = 3; gbc.weightx = 1;
        txtName = new JTextField(20);
        formPanel.add(txtName, gbc);

        // Gender
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        formPanel.add(new JLabel("Gender"), gbc);
        gbc.gridx = 1;
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        rdMale = new JRadioButton("Male");
        rdFemale = new JRadioButton("Female");
        rdFemale.setSelected(true);
        genderGroup = new ButtonGroup();
        genderGroup.add(rdMale);
        genderGroup.add(rdFemale);
        genderPanel.add(rdMale);
        genderPanel.add(rdFemale);
        formPanel.add(genderPanel, gbc);

        // Average Mark
        gbc.gridx = 2; gbc.weightx = 0;
        formPanel.add(new JLabel("Average Mark"), gbc);
        gbc.gridx = 3; gbc.weightx = 1;
        txtMark = new JTextField("0.0", 20);
        formPanel.add(txtMark, gbc);

        // Buttons
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 4;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        JPanel btnPanel = new JPanel(new FlowLayout());
        btnCreate = new JButton("Create");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnReset = new JButton("Reset");
        btnPanel.add(btnCreate);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);
        btnPanel.add(btnReset);
        formPanel.add(btnPanel, gbc);

        // ---- Table ----
        String[] columns = {"Id", "Full Name", "Gender", "Mark"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(table);

        // ---- Layout ----
        setLayout(new BorderLayout());
        add(formPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // ---- Events ----
        btnCreate.addActionListener(e -> onCreate());
        btnUpdate.addActionListener(e -> onUpdate());
        btnDelete.addActionListener(e -> onDelete());
        btnReset.addActionListener(e -> resetForm());

        table.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 2) {
                    onTableDoubleClick();
                }
            }
        });
    }

    private void loadTable() {
        tableModel.setRowCount(0);
        entries = StudentService.getAll();
        for (var entry : entries) {
            Student s = entry.getValue();
            tableModel.addRow(new Object[]{
                s.getId(), s.getName(), s.isGender(), s.getMark()
            });
        }
    }

    private void onTableDoubleClick() {
        int row = table.getSelectedRow();
        if (row < 0 || entries == null || row >= entries.size()) return;
        var entry = entries.get(row);
        selectedKey = entry.getKey();
        Student s = entry.getValue();
        txtId.setText(s.getId());
        txtName.setText(s.getName());
        txtMark.setText(String.valueOf(s.getMark()));
        if (s.isGender()) rdMale.setSelected(true);
        else rdFemale.setSelected(true);
    }

    private void onCreate() {
        Student student = buildStudentFromForm();
        if (student == null) return;
        StudentService.post(student);
        resetForm();
        loadTable();
    }

    private void onUpdate() {
        if (selectedKey == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sinh viên cần cập nhật!");
            return;
        }
        Student student = buildStudentFromForm();
        if (student == null) return;
        StudentService.put(selectedKey, student);
        loadTable();
    }

    private void onDelete() {
        if (selectedKey == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sinh viên cần xóa!");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xóa?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            StudentService.delete(selectedKey);
            resetForm();
            loadTable();
        }
    }

    private void resetForm() {
        txtId.setText("");
        txtName.setText("");
        txtMark.setText("0.0");
        rdFemale.setSelected(true);
        selectedKey = null;
        table.clearSelection();
    }

    private Student buildStudentFromForm() {
        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String markStr = txtMark.getText().trim();
        if (id.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Id và Name không được để trống!");
            return null;
        }
        double mark;
        try {
            mark = Double.parseDouble(markStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Mark phải là số!");
            return null;
        }
        boolean gender = rdMale.isSelected();
        return new Student(id, name, mark, gender);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentApp().setVisible(true));
    }
}
