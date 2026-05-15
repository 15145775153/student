package com.student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StudentSystemGUI extends JFrame {
    private StudentSystem system;
    private JTable studentTable;
    private DefaultTableModel tableModel;
    private JLabel statusLabel;

    public StudentSystemGUI() {
        system = new StudentSystem();
        initUI();
    }

    private void initUI() {
        setTitle("简易学生信息管理系统");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        topPanel.setBackground(new Color(66, 133, 244));
        
        JButton btnAdd = createButton("添加学生", new Color(52, 168, 83));
        JButton btnModify = createButton("修改学生", new Color(251, 188, 5));
        JButton btnDelete = createButton("删除学生", new Color(234, 67, 53));
        JButton btnQuery = createButton("查询学生", new Color(156, 39, 176));
        JButton btnSort = createButton("排序学生", new Color(255, 152, 0));
        JButton btnStats = createButton("统计人数", new Color(0, 172, 193));
        JButton btnAbout = createButton("关于信息", new Color(66, 133, 244));

        btnAdd.addActionListener(e -> showAddDialog());
        btnModify.addActionListener(e -> showModifyDialog());
        btnDelete.addActionListener(e -> deleteSelectedStudent());
        btnQuery.addActionListener(e -> showQueryDialog());
        btnSort.addActionListener(e -> showSortDialog());
        btnStats.addActionListener(e -> showStatistics());
        btnAbout.addActionListener(e -> showAboutDialog());

        topPanel.add(btnAdd);
        topPanel.add(btnModify);
        topPanel.add(btnDelete);
        topPanel.add(btnQuery);
        topPanel.add(btnSort);
        topPanel.add(btnStats);
        topPanel.add(btnAbout);

        String[] columns = {"学号", "姓名", "年龄", "班级", "类型", "专业/导师", "地址", "总分", "平均分"};
        tableModel = new DefaultTableModel(columns, 0);
        studentTable = new JTable(tableModel);
        studentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        studentTable.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        studentTable.setRowHeight(25);
        studentTable.getColumnModel().getColumn(6).setPreferredWidth(150);
        JScrollPane scrollPane = new JScrollPane(studentTable);

        JButton btnDetail = createButton("查看详情", new Color(66, 133, 244));
        btnDetail.addActionListener(e -> showDetailDialog());
        topPanel.add(btnDetail);

        statusLabel = new JLabel("当前共 " + system.getStudents().size() + " 名学生");
        statusLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(statusLabel, BorderLayout.SOUTH);

        add(mainPanel);
        updateTable();
    }

    private JButton createButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("微软雅黑", Font.BOLD, 14));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void updateTable() {
        tableModel.setRowCount(0);
        for (Student s : system.getStudents()) {
            String extra = s instanceof Undergraduate ? 
                ((Undergraduate) s).getMajor() : ((Graduate) s).getSupervisor();
            String address = s.getAddress().getProvince() + " " + 
                            s.getAddress().getCity() + " " +
                            s.getAddress().getStreet() + " " +
                            s.getAddress().getHouseNumber();
            Object[] row = {
                s.getStudentId(),
                s.getName(),
                s.getAge(),
                s.getClassName(),
                s.getStudentType(),
                extra,
                address,
                String.format("%.1f", s.getTotalScore()),
                String.format("%.1f", s.getAverageScore())
            };
            tableModel.addRow(row);
        }
        statusLabel.setText("当前共 " + system.getStudents().size() + " 名学生");
    }

    private void showDetailDialog() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "请先选择要查看的学生！");
            return;
        }

        String studentId = (String) tableModel.getValueAt(selectedRow, 0);
        Student student = system.findById(studentId);
        if (student == null) return;

        JDialog dialog = new JDialog(this, student.getStudentType() + "详细信息", true);
        dialog.setSize(500, 450);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 248, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 15, 8, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;
        
        JLabel title = new JLabel(student.getStudentType() + "详细信息");
        title.setFont(new Font("微软雅黑", Font.BOLD, 18));
        title.setForeground(new Color(66, 133, 244));
        gbc.gridx = 0; gbc.gridy = row++; gbc.gridwidth = 2; gbc.anchor = GridBagConstraints.CENTER;
        panel.add(title, gbc);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 1;
        panel.add(new JLabel("学号："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(new JLabel(student.getStudentId()), gbc);

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("姓名："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(new JLabel(student.getName()), gbc);

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("年龄："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(new JLabel(String.valueOf(student.getAge())), gbc);

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("班级："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(new JLabel(student.getClassName()), gbc);

        if (student instanceof Undergraduate) {
            gbc.gridx = 0; gbc.gridy = row;
            panel.add(new JLabel("专业："), gbc);
            gbc.gridx = 1; gbc.gridy = row++;
            panel.add(new JLabel(((Undergraduate) student).getMajor()), gbc);
        } else {
            gbc.gridx = 0; gbc.gridy = row;
            panel.add(new JLabel("导师："), gbc);
            gbc.gridx = 1; gbc.gridy = row++;
            panel.add(new JLabel(((Graduate) student).getSupervisor()), gbc);

            gbc.gridx = 0; gbc.gridy = row;
            panel.add(new JLabel("研究方向："), gbc);
            gbc.gridx = 1; gbc.gridy = row++;
            panel.add(new JLabel(((Graduate) student).getResearchDirection()), gbc);
        }

        gbc.gridx = 0; gbc.gridy = row++; gbc.gridwidth = 2;
        panel.add(new JLabel("地址信息："), gbc);

        Address addr = student.getAddress();
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("  省份："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(new JLabel(addr.getProvince()), gbc);

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("  城市："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(new JLabel(addr.getCity()), gbc);

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("  街道："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(new JLabel(addr.getStreet()), gbc);

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("  门牌号："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(new JLabel(addr.getHouseNumber()), gbc);

        gbc.gridx = 0; gbc.gridy = row++; gbc.gridwidth = 2;
        panel.add(new JLabel("课程成绩："), gbc);

        if (student.getCourses().isEmpty()) {
            gbc.gridx = 0; gbc.gridy = row++; gbc.gridwidth = 2;
            panel.add(new JLabel("  暂无成绩记录"), gbc);
        } else {
            JTable courseTable = new JTable();
            String[] courseCols = {"课程名称", "成绩"};
            DefaultTableModel courseModel = new DefaultTableModel(courseCols, 0);
            for (Course c : student.getCourses()) {
                courseModel.addRow(new Object[]{c.getCourseName(), String.format("%.1f", c.getScore())});
            }
            courseTable.setModel(courseModel);
            courseTable.setFont(new Font("微软雅黑", Font.PLAIN, 13));
            courseTable.setRowHeight(22);
            courseTable.setEnabled(false);
            
            JScrollPane courseScroll = new JScrollPane(courseTable);
            courseScroll.setPreferredSize(new Dimension(400, 100));
            gbc.gridx = 0; gbc.gridy = row++; gbc.gridwidth = 2;
            panel.add(courseScroll, gbc);
        }

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("总成绩："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(new JLabel(String.format("%.1f", student.getTotalScore())), gbc);

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("平均分："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(new JLabel(String.format("%.1f", student.getAverageScore())), gbc);

        JButton btnClose = new JButton("关闭");
        btnClose.addActionListener(e -> dialog.dispose());

        JPanel btnPanel = new JPanel();
        btnPanel.add(btnClose);

        dialog.add(new JScrollPane(panel), BorderLayout.CENTER);
        dialog.add(btnPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    private void showAddDialog() {
        JDialog dialog = new JDialog(this, "添加学生", true);
        dialog.setSize(400, 500);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JRadioButton rbUndergrad = new JRadioButton("本科生");
        JRadioButton rbGraduate = new JRadioButton("研究生");
        ButtonGroup group = new ButtonGroup();
        group.add(rbUndergrad);
        group.add(rbGraduate);
        rbUndergrad.setSelected(true);

        JTextField txtId = new JTextField(20);
        JTextField txtName = new JTextField(20);
        JTextField txtAge = new JTextField(5);
        JTextField txtClass = new JTextField(20);
        JTextField txtProvince = new JTextField(10);
        JTextField txtCity = new JTextField(10);
        JTextField txtStreet = new JTextField(20);
        JTextField txtHouse = new JTextField(10);
        JTextField txtMajor = new JTextField(20);
        JTextField txtSupervisor = new JTextField(20);
        JTextField txtDirection = new JTextField(20);

        int row = 0;
        gbc.gridx = 0; gbc.gridy = row++; gbc.gridwidth = 2;
        panel.add(new JLabel("请选择学生类型："), gbc);
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 1;
        panel.add(rbUndergrad, gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(rbGraduate, gbc);

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("学号："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(txtId, gbc);

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("姓名："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(txtName, gbc);

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("年龄："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(txtAge, gbc);

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("班级："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(txtClass, gbc);

        gbc.gridx = 0; gbc.gridy = row++; gbc.gridwidth = 2;
        panel.add(new JLabel("地址信息："), gbc);

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("省份："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(txtProvince, gbc);

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("城市："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(txtCity, gbc);

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("街道："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(txtStreet, gbc);

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("门牌号："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(txtHouse, gbc);

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("专业："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(txtMajor, gbc);

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("导师："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(txtSupervisor, gbc);

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("研究方向："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(txtDirection, gbc);

        txtSupervisor.setEnabled(false);
        txtDirection.setEnabled(false);

        rbUndergrad.addActionListener(e -> {
            txtMajor.setEnabled(true);
            txtSupervisor.setEnabled(false);
            txtDirection.setEnabled(false);
        });

        rbGraduate.addActionListener(e -> {
            txtMajor.setEnabled(false);
            txtSupervisor.setEnabled(true);
            txtDirection.setEnabled(true);
        });

        JButton btnOk = new JButton("确定添加");
        btnOk.addActionListener(e -> {
            try {
                String id = txtId.getText().trim();
                String name = txtName.getText().trim();
                int age = Integer.parseInt(txtAge.getText().trim());
                String className = txtClass.getText().trim();
                Address addr = new Address(
                    txtProvince.getText().trim(),
                    txtCity.getText().trim(),
                    txtStreet.getText().trim(),
                    txtHouse.getText().trim()
                );

                if (id.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "学号不能为空！");
                    return;
                }

                Student student;
                if (rbUndergrad.isSelected()) {
                    student = new Undergraduate(id, name, age, className, addr, txtMajor.getText().trim());
                } else {
                    student = new Graduate(id, name, age, className, addr, 
                        txtSupervisor.getText().trim(), txtDirection.getText().trim());
                }

                boolean success = system.addStudent(student);
                if (success) {
                    updateTable();
                    JOptionPane.showMessageDialog(dialog, "学生 " + name + " 添加成功！");
                    dialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(dialog, "添加失败！可能学号重复或系统已满。");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "年龄必须是数字！");
            }
        });

        JButton btnCancel = new JButton("取消");
        btnCancel.addActionListener(e -> dialog.dispose());

        JPanel btnPanel = new JPanel();
        btnPanel.add(btnOk);
        btnPanel.add(btnCancel);

        dialog.add(new JScrollPane(panel), BorderLayout.CENTER);
        dialog.add(btnPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    private void showModifyDialog() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "请先选择要修改的学生！");
            return;
        }

        String studentId = (String) tableModel.getValueAt(selectedRow, 0);
        Student student = system.findById(studentId);
        if (student == null) return;

        JDialog dialog = new JDialog(this, "修改学生", true);
        dialog.setSize(400, 500);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField txtName = new JTextField(student.getName(), 20);
        JTextField txtAge = new JTextField(String.valueOf(student.getAge()), 5);
        JTextField txtClass = new JTextField(student.getClassName(), 20);
        JTextField txtProvince = new JTextField(student.getAddress().getProvince(), 10);
        JTextField txtCity = new JTextField(student.getAddress().getCity(), 10);
        JTextField txtStreet = new JTextField(student.getAddress().getStreet(), 20);
        JTextField txtHouse = new JTextField(student.getAddress().getHouseNumber(), 10);
        
        JTextField txtExtra1 = new JTextField(20);
        JTextField txtExtra2 = new JTextField(20);
        JLabel labelExtra1 = new JLabel();
        JLabel labelExtra2 = new JLabel();

        if (student instanceof Undergraduate) {
            labelExtra1.setText("专业：");
            txtExtra1.setText(((Undergraduate) student).getMajor());
            labelExtra2.setText("课程成绩：");
            txtExtra2.setText("点击下方按钮修改");
            txtExtra2.setEditable(false);
        } else {
            labelExtra1.setText("导师：");
            txtExtra1.setText(((Graduate) student).getSupervisor());
            labelExtra2.setText("研究方向：");
            txtExtra2.setText(((Graduate) student).getResearchDirection());
        }

        int row = 0;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("学号："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(new JLabel(studentId), gbc);

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("姓名："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(txtName, gbc);

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("年龄："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(txtAge, gbc);

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("班级："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(txtClass, gbc);

        gbc.gridx = 0; gbc.gridy = row++; gbc.gridwidth = 2;
        panel.add(new JLabel("地址信息："), gbc);

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("省份："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(txtProvince, gbc);

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("城市："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(txtCity, gbc);

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("街道："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(txtStreet, gbc);

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("门牌号："), gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(txtHouse, gbc);

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(labelExtra1, gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(txtExtra1, gbc);

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(labelExtra2, gbc);
        gbc.gridx = 1; gbc.gridy = row++;
        panel.add(txtExtra2, gbc);

        JButton btnOk = new JButton("确定修改");
        btnOk.addActionListener(e -> {
            try {
                student.setName(txtName.getText().trim());
                student.setAge(Integer.parseInt(txtAge.getText().trim()));
                student.setClassName(txtClass.getText().trim());
                student.setAddress(new Address(
                    txtProvince.getText().trim(),
                    txtCity.getText().trim(),
                    txtStreet.getText().trim(),
                    txtHouse.getText().trim()
                ));

                if (student instanceof Undergraduate) {
                    ((Undergraduate) student).setMajor(txtExtra1.getText().trim());
                } else {
                    ((Graduate) student).setSupervisor(txtExtra1.getText().trim());
                    ((Graduate) student).setResearchDirection(txtExtra2.getText().trim());
                }

                updateTable();
                JOptionPane.showMessageDialog(dialog, "修改成功！");
                dialog.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "年龄必须是数字！");
            }
        });

        JButton btnCancel = new JButton("取消");
        btnCancel.addActionListener(e -> dialog.dispose());

        JPanel btnPanel = new JPanel();
        btnPanel.add(btnOk);
        btnPanel.add(btnCancel);

        dialog.add(new JScrollPane(panel), BorderLayout.CENTER);
        dialog.add(btnPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    private void deleteSelectedStudent() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "请先选择要删除的学生！");
            return;
        }

        String studentId = (String) tableModel.getValueAt(selectedRow, 0);
        String name = (String) tableModel.getValueAt(selectedRow, 1);
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "确定要删除学生 " + name + " (" + studentId + ") 吗？",
            "确认删除", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            boolean success = system.deleteStudent(studentId);
            if (success) {
                updateTable();
                JOptionPane.showMessageDialog(this, "删除成功！");
            } else {
                JOptionPane.showMessageDialog(this, "删除失败！");
            }
        }
    }

    private void showQueryDialog() {
        JDialog dialog = new JDialog(this, "查询学生", true);
        dialog.setSize(400, 200);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JRadioButton rbId = new JRadioButton("按学号查询");
        JRadioButton rbName = new JRadioButton("按姓名查询");
        JRadioButton rbClass = new JRadioButton("按班级查询");
        ButtonGroup group = new ButtonGroup();
        group.add(rbId);
        group.add(rbName);
        group.add(rbClass);
        rbId.setSelected(true);

        JTextField txtQuery = new JTextField(20);

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 3;
        panel.add(rbId, gbc);
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(rbName, gbc);
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(rbClass, gbc);
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("查询内容："), gbc);
        gbc.gridx = 1; gbc.gridy = 3; gbc.gridwidth = 2;
        panel.add(txtQuery, gbc);

        JButton btnOk = new JButton("查询");
        btnOk.addActionListener(e -> {
            String query = txtQuery.getText().trim();
            List<Student> result = new java.util.ArrayList<>();

            if (rbId.isSelected()) {
                Student s = system.findById(query);
                if (s != null) result.add(s);
            } else if (rbName.isSelected()) {
                for (Student s : system.getStudents()) {
                    if (s.getName().contains(query)) result.add(s);
                }
            } else {
                for (Student s : system.getStudents()) {
                    if (s.getClassName().contains(query)) result.add(s);
                }
            }

            if (result.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "未找到匹配的学生！");
            } else {
                showStudentList(result);
            }
        });

        JButton btnCancel = new JButton("取消");
        btnCancel.addActionListener(e -> dialog.dispose());

        JPanel btnPanel = new JPanel();
        btnPanel.add(btnOk);
        btnPanel.add(btnCancel);

        dialog.add(panel, BorderLayout.CENTER);
        dialog.add(btnPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    private void showSortDialog() {
        JDialog dialog = new JDialog(this, "排序学生", true);
        dialog.setSize(400, 250);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JRadioButton rbTotal = new JRadioButton("按总成绩降序");
        JRadioButton rbId = new JRadioButton("按学号升序");
        JRadioButton rbName = new JRadioButton("按姓名升序");
        ButtonGroup group = new ButtonGroup();
        group.add(rbTotal);
        group.add(rbId);
        group.add(rbName);
        rbTotal.setSelected(true);

        JRadioButton rbAll = new JRadioButton("全部学生");
        JRadioButton rbUndergrad = new JRadioButton("仅本科生");
        JRadioButton rbGraduate = new JRadioButton("仅研究生");
        ButtonGroup rangeGroup = new ButtonGroup();
        rangeGroup.add(rbAll);
        rangeGroup.add(rbUndergrad);
        rangeGroup.add(rbGraduate);
        rbAll.setSelected(true);

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(new JLabel("排序方式："), gbc);
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(rbTotal, gbc);
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(rbId, gbc);
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(rbName, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        panel.add(new JLabel("显示范围："), gbc);
        gbc.gridx = 0; gbc.gridy = 5;
        panel.add(rbAll, gbc);
        gbc.gridx = 1; gbc.gridy = 5;
        panel.add(rbUndergrad, gbc);
        gbc.gridx = 0; gbc.gridy = 6;
        panel.add(rbGraduate, gbc);

        JButton btnOk = new JButton("排序");
        btnOk.addActionListener(e -> {
            List<Student> list = new java.util.ArrayList<>(system.getStudents());

            if (rbUndergrad.isSelected()) {
                list.removeIf(s -> !(s instanceof Undergraduate));
            } else if (rbGraduate.isSelected()) {
                list.removeIf(s -> !(s instanceof Graduate));
            }

            if (rbTotal.isSelected()) {
                list.sort((a, b) -> Double.compare(b.getTotalScore(), a.getTotalScore()));
            } else if (rbId.isSelected()) {
                list.sort((a, b) -> a.getStudentId().compareTo(b.getStudentId()));
            } else {
                list.sort((a, b) -> a.getName().compareTo(b.getName()));
            }

            showStudentList(list);
            dialog.dispose();
        });

        JButton btnCancel = new JButton("取消");
        btnCancel.addActionListener(e -> dialog.dispose());

        JPanel btnPanel = new JPanel();
        btnPanel.add(btnOk);
        btnPanel.add(btnCancel);

        dialog.add(panel, BorderLayout.CENTER);
        dialog.add(btnPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    private void showStudentList(List<Student> list) {
        JDialog dialog = new JDialog(this, "学生列表", true);
        dialog.setSize(800, 400);
        dialog.setLocationRelativeTo(this);

        String[] columns = {"学号", "姓名", "年龄", "班级", "类型", "专业/导师", "总分", "平均分"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        
        for (Student s : list) {
            String extra = s instanceof Undergraduate ? 
                ((Undergraduate) s).getMajor() : ((Graduate) s).getSupervisor();
            Object[] row = {
                s.getStudentId(), s.getName(), s.getAge(), s.getClassName(),
                s.getStudentType(), extra,
                String.format("%.1f", s.getTotalScore()),
                String.format("%.1f", s.getAverageScore())
            };
            model.addRow(row);
        }

        JTable table = new JTable(model);
        table.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        table.setRowHeight(25);

        dialog.add(new JScrollPane(table), BorderLayout.CENTER);
        dialog.setVisible(true);
    }

    private void showStatistics() {
        JDialog dialog = new JDialog(this, "学生人数统计", true);
        dialog.setSize(350, 200);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(66, 133, 244));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 20, 10, 20);

        JLabel title = new JLabel("学生人数统计");
        title.setFont(new Font("微软雅黑", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        
        JLabel undergrad = new JLabel("本科生人数：" + Undergraduate.getUndergraduateCount());
        JLabel graduate = new JLabel("研究生人数：" + Graduate.getGraduateCount());
        JLabel total = new JLabel("学生总人数：" + Student.getTotalCount());
        undergrad.setFont(new Font("微软雅黑", Font.PLAIN, 16));
        graduate.setFont(new Font("微软雅黑", Font.PLAIN, 16));
        total.setFont(new Font("微软雅黑", Font.BOLD, 16));
        undergrad.setForeground(Color.WHITE);
        graduate.setForeground(Color.WHITE);
        total.setForeground(Color.WHITE);

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(title, gbc);
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(undergrad, gbc);
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(graduate, gbc);
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(total, gbc);

        JButton btnClose = new JButton("关闭");
        btnClose.addActionListener(e -> dialog.dispose());

        JPanel btnPanel = new JPanel();
        btnPanel.add(btnClose);

        dialog.add(panel, BorderLayout.CENTER);
        dialog.add(btnPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    private void showAboutDialog() {
        JDialog dialog = new JDialog(this, "关于本系统", true);
        dialog.setSize(400, 350);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(66, 133, 244));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 20, 8, 20);

        JLabel title = new JLabel("简易学生信息管理系统");
        title.setFont(new Font("微软雅黑", Font.BOLD, 18));
        title.setForeground(Color.WHITE);

        JLabel version = new JLabel("版本：v1.0");
        JLabel studentId = new JLabel("学号：6007124025");
        JLabel name = new JLabel("姓名：于政淇");
        JLabel className = new JLabel("班级：软件工程2402");
        JLabel major = new JLabel("专业：软件工程");
        JLabel date = new JLabel("实验时间：2026-05-15");
        JLabel project = new JLabel("实验项目：期中综合测试");
        JLabel course = new JLabel("课程：面向对象程序设计");

        Font infoFont = new Font("微软雅黑", Font.PLAIN, 14);
        version.setFont(infoFont);
        studentId.setFont(infoFont);
        name.setFont(infoFont);
        className.setFont(infoFont);
        major.setFont(infoFont);
        date.setFont(infoFont);
        project.setFont(infoFont);
        course.setFont(infoFont);

        version.setForeground(Color.WHITE);
        studentId.setForeground(Color.WHITE);
        name.setForeground(Color.WHITE);
        className.setForeground(Color.WHITE);
        major.setForeground(Color.WHITE);
        date.setForeground(Color.WHITE);
        project.setForeground(Color.WHITE);
        course.setForeground(Color.WHITE);

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(title, gbc);
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(version, gbc);
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(studentId, gbc);
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(name, gbc);
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(className, gbc);
        gbc.gridx = 0; gbc.gridy = 5;
        panel.add(major, gbc);
        gbc.gridx = 0; gbc.gridy = 6;
        panel.add(date, gbc);
        gbc.gridx = 0; gbc.gridy = 7;
        panel.add(project, gbc);
        gbc.gridx = 0; gbc.gridy = 8;
        panel.add(course, gbc);

        JButton btnClose = new JButton("关闭");
        btnClose.addActionListener(e -> dialog.dispose());

        JPanel btnPanel = new JPanel();
        btnPanel.add(btnClose);

        dialog.add(panel, BorderLayout.CENTER);
        dialog.add(btnPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StudentSystemGUI().setVisible(true);
        });
    }
}