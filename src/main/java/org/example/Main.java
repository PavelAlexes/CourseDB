package org.example;

import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.util.Vector;
public class Main extends JFrame {
    private Connection connection;
    private static final String PROTOCOL = "jdbc:postgresql://";        // URL-prefix
    private static final String DRIVER = "org.postgresql.Driver";       // Driver name
    private static final String URL_LOCALE_NAME = "localhost/";
    private static final String DATABASE_NAME = "load_for_taechers";          // FIXME имя базы
    public static final String DATABASE_URL = PROTOCOL + URL_LOCALE_NAME + DATABASE_NAME;
    public static final String USER_NAME = "postgres";                  // FIXME имя пользователя
    public static final String DATABASE_PASS = "postgres";
    private void refreshPersonTable(JTable table) {
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM human");
            table.setModel(buildTableModel(rs));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Ошибка загрузки данных: " + e.getMessage(),
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }
    private void refreshStudentsTable(JTable table) {
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM student");
            table.setModel(buildTableModel(rs));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Ошибка загрузки данных: " + e.getMessage(),
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }
    private void refreshTeacherTable(JTable table) {
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM lecturer");
            table.setModel(buildTableModel(rs));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Ошибка загрузки данных: " + e.getMessage(),
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }
    private void refreshGroupTable(JTable table) {
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM study_group");
            table.setModel(buildTableModel(rs));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Ошибка загрузки данных: " + e.getMessage(),
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }
    private void refreshDisciplineTable(JTable table) {
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM discipline");
            table.setModel(buildTableModel(rs));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Ошибка загрузки данных: " + e.getMessage(),
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }
    private void refreshDepartmentTable(JTable table) {
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM department");
            table.setModel(buildTableModel(rs));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Ошибка загрузки данных: " + e.getMessage(),
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }
    private void refreshDepartmentLeadershipTable(JTable table) {
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM manual");
            table.setModel(buildTableModel(rs));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Ошибка загрузки данных: " + e.getMessage(),
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }
    private void refreshDisciplineLoadTable(JTable table) {
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM discipline_load");
            table.setModel(buildTableModel(rs));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Ошибка загрузки данных: " + e.getMessage(),
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }
    private void refreshTeachingLoadTable(JTable table) {
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM lecturer_load");
            table.setModel(buildTableModel(rs));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Ошибка загрузки данных: " + e.getMessage(),
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }
    private DefaultTableModel buildTableModel(ResultSet rs) throws SQLException {
        ResultSetMetaData metaData = rs.getMetaData();
        Vector<String> columnNames = new Vector<>();
        int columnCount = metaData.getColumnCount();
        for (int i = 1; i <= columnCount; i++) {
            columnNames.add(metaData.getColumnName(i));
        }
        Vector<Vector<Object>> data = new Vector<>();
        while (rs.next()) {
            Vector<Object> row = new Vector<>();
            for (int i = 1; i <= columnCount; i++) {
                row.add(rs.getObject(i));
            }
            data.add(row);
        }
        return new DefaultTableModel(data, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }
    private final Color BACKGROUND_COLOR = new Color(240, 248, 255); // AliceBlue
    private final Color BUTTON_COLOR = new Color(175, 238, 238); // PaleTurquoise
    private final Color PANEL_COLOR = new Color(255, 239, 213); // PapayaWhip
    private final Color HEADER_COLOR = new Color(221, 160, 221); // Plum
    private JTabbedPane tabbedPane;
    private DefaultTableModel personModel;
    private DefaultTableModel studentModel;
    private DefaultTableModel teacherModel;
    private DefaultTableModel groupModel;
    private DefaultTableModel disciplineModel;
    private DefaultTableModel departmentModel;
    private DefaultTableModel departmentLeadershipModel;
    private DefaultTableModel disciplineLoadModel;
    private DefaultTableModel teachingLoadModel;
    public App() {
        super("Нагрузка преподавателей");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1150, 700);
        setLocationRelativeTo(null);
        setUIFont(new javax.swing.plaf.FontUIResource("Arial", Font.PLAIN, 14));
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            System.out.println("Нет JDBC-драйвера! Подключите JDBC-драйвер к проекту согласно инструкции.");
            throw new RuntimeException(e);
        }
        try {
            connection = DriverManager.getConnection(DATABASE_URL, USER_NAME, DATABASE_PASS);
        } catch (SQLException e) {
            System.out.println("Нет базы данных! Проверьте имя базы, путь к базе " +
                    "или разверните локально резервную копию согласно инструкции");
            throw new RuntimeException(e);
        }
        tabbedPane = new JTabbedPane();
        tabbedPane.setBackground(BACKGROUND_COLOR);
        addPersonTab();
        addStudentTab();
        addTeacherTab();
        addGroupTab();
        addDisciplineTab();
        addDepartmentTab();
        addDepartmentLeadershipTab();
        addDisciplineLoadTab();
        addTeachingLoadTab();
        addSelectTab();
        add(tabbedPane);
    }
    private void addPersonTab() {
        JPanel personPanel = new JPanel(new BorderLayout());
        personPanel.setBackground(PANEL_COLOR);
        JLabel titleLabel = new JLabel("Люди", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setOpaque(true);
        titleLabel.setBackground(HEADER_COLOR);
        personPanel.add(titleLabel, BorderLayout.NORTH);
        JTable personTable = new JTable();
        personTable.setFont(new Font("Arial", Font.PLAIN, 14));
        personTable.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(personTable);
        personPanel.add(scrollPane, BorderLayout.CENTER);
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(PANEL_COLOR);
        JButton addButton = createButton("Добавить");
        JButton editButton = createButton("Редактировать");
        JButton deleteButton = createButton("Удалить");
        JButton refreshButton = createButton("Обновить");
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        personPanel.add(buttonPanel, BorderLayout.SOUTH);
        refreshPersonTable(personTable);
        refreshButton.addActionListener(e -> refreshPersonTable(personTable));
        addButton.addActionListener(e -> showPersonForm(null, personTable));
        editButton.addActionListener(e -> {
            int selectedRow = personTable.getSelectedRow();
            if (selectedRow >= 0) {
                showPersonForm((Integer) personTable.getValueAt(selectedRow, 0),personTable);
            } else {
                JOptionPane.showMessageDialog(this, "Выберите человека для редактирования",
                        "Ошибка", JOptionPane.WARNING_MESSAGE);
            }
        });
        deleteButton.addActionListener(e -> {
            int selectedRow = personTable.getSelectedRow();
            if (selectedRow >= 0) {
                deletePerson((Integer) personTable.getValueAt(selectedRow, 0), personTable);
            } else {
                JOptionPane.showMessageDialog(this, "Выберите человека для удаления",
                        "Ошибка", JOptionPane.WARNING_MESSAGE);
            }
        });
        tabbedPane.addTab("Люди", personPanel);
    }
    private void addStudentTab() {
        JPanel studentsPanel = new JPanel(new BorderLayout());
        studentsPanel.setBackground(PANEL_COLOR);
        JLabel titleLabel = new JLabel("Студенты", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setOpaque(true);
        titleLabel.setBackground(HEADER_COLOR);
        studentsPanel.add(titleLabel, BorderLayout.NORTH);
        JTable studentsTable = new JTable();
        studentsTable.setFont(new Font("Arial", Font.PLAIN, 14));
        studentsTable.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(studentsTable);
        studentsPanel.add(scrollPane, BorderLayout.CENTER);
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(PANEL_COLOR);
        JButton addButton = createButton("Добавить");
        JButton editButton = createButton("Редактировать");
        JButton deleteButton = createButton("Удалить");
        JButton refreshButton = createButton("Обновить");
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        studentsPanel.add(buttonPanel, BorderLayout.SOUTH);
        refreshStudentsTable(studentsTable);
        refreshButton.addActionListener(e -> refreshStudentsTable(studentsTable));
        addButton.addActionListener(e -> showStudentForm(null, studentsTable));
        editButton.addActionListener(e -> {
            int selectedRow = studentsTable.getSelectedRow();
            if (selectedRow >= 0) {
                showStudentForm((Long) studentsTable.getValueAt(selectedRow, 0), studentsTable);
            } else {
                JOptionPane.showMessageDialog(this, "Выберите студента для редактирования",
                        "Ошибка", JOptionPane.WARNING_MESSAGE);
            }
        });
        deleteButton.addActionListener(e -> {
            int selectedRow = studentsTable.getSelectedRow();
            if (selectedRow >= 0) {
                deleteStudent((Long) studentsTable.getValueAt(selectedRow, 0), studentsTable);
            } else {
                JOptionPane.showMessageDialog(this, "Выберите студента для удаления",
                        "Ошибка", JOptionPane.WARNING_MESSAGE);
            }
        });
        tabbedPane.addTab("Студенты", studentsPanel);
    }
    private void addTeacherTab() {
        JPanel teacherPanel = new JPanel(new BorderLayout());
        teacherPanel.setBackground(PANEL_COLOR);
        JLabel titleLabel = new JLabel("Преподаватели", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setOpaque(true);
        titleLabel.setBackground(HEADER_COLOR);
        teacherPanel.add(titleLabel, BorderLayout.NORTH);
        JTable teacherTable = new JTable();
        teacherTable.setFont(new Font("Arial", Font.PLAIN, 14));
        teacherTable.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(teacherTable);
        teacherPanel.add(scrollPane, BorderLayout.CENTER);
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(PANEL_COLOR);
        JButton addButton = createButton("Добавить");
        JButton editButton = createButton("Редактировать");
        JButton deleteButton = createButton("Удалить");
        JButton refreshButton = createButton("Обновить");
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        teacherPanel.add(buttonPanel, BorderLayout.SOUTH);
        refreshTeacherTable(teacherTable);
        refreshButton.addActionListener(e -> refreshTeacherTable(teacherTable));
        addButton.addActionListener(e -> showStudentForm(null, teacherTable));
        editButton.addActionListener(e -> {
            int selectedRow = teacherTable.getSelectedRow();
            if (selectedRow >= 0) {
                showTeacherForm((Long) teacherTable.getValueAt(selectedRow, 0), teacherTable);
            } else {
                JOptionPane.showMessageDialog(this, "Выберите преподавателя для редактирования",
                        "Ошибка", JOptionPane.WARNING_MESSAGE);
            }
        });
        deleteButton.addActionListener(e -> {
            int selectedRow = teacherTable.getSelectedRow();
            if (selectedRow >= 0) {
                deleteTeacher((Long) teacherTable.getValueAt(selectedRow, 0), teacherTable);
            } else {
                JOptionPane.showMessageDialog(this, "Выберите студента для удаления",
                        "Ошибка", JOptionPane.WARNING_MESSAGE);
            }
        });
        tabbedPane.addTab("Преподаватели", teacherPanel);
    }
    private void addGroupTab() {
        JPanel groupPanel = new JPanel(new BorderLayout());
        groupPanel.setBackground(PANEL_COLOR);
        JLabel titleLabel = new JLabel("Группа", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setOpaque(true);
        titleLabel.setBackground(HEADER_COLOR);
        groupPanel.add(titleLabel, BorderLayout.NORTH);
        JTable groupTable = new JTable();
        groupTable.setFont(new Font("Arial", Font.PLAIN, 14));
        groupTable.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(groupTable);
        groupPanel.add(scrollPane, BorderLayout.CENTER);
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(PANEL_COLOR);
        JButton addButton = createButton("Добавить");
        JButton editButton = createButton("Редактировать");
        JButton deleteButton = createButton("Удалить");
        JButton refreshButton = createButton("Обновить");
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        groupPanel.add(buttonPanel, BorderLayout.SOUTH);
        refreshGroupTable(groupTable);
        refreshButton.addActionListener(e -> refreshGroupTable(groupTable));
        addButton.addActionListener(e -> showGroupForm(null, groupTable));
        editButton.addActionListener(e -> {
            int selectedRow = groupTable.getSelectedRow();
            if (selectedRow >= 0) {
                showGroupForm((Integer) groupTable.getValueAt(selectedRow, 0),groupTable);
            } else {
                JOptionPane.showMessageDialog(this, "Выберите группу для редактирования",
                        "Ошибка", JOptionPane.WARNING_MESSAGE);
            }
        });
        deleteButton.addActionListener(e -> {
            int selectedRow = groupTable.getSelectedRow();
            if (selectedRow >= 0) {
                deleteGroup((Integer) groupTable.getValueAt(selectedRow, 0), groupTable);
            } else {
                JOptionPane.showMessageDialog(this, "Выберите человека для удаления",
                        "Ошибка", JOptionPane.WARNING_MESSAGE);
            }
        });
        tabbedPane.addTab("Группы", groupPanel);
    }
    private void addDisciplineTab() {
        JPanel disciplinePanel = new JPanel(new BorderLayout());
        disciplinePanel.setBackground(PANEL_COLOR);
        JLabel titleLabel = new JLabel("Дисциплины", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setOpaque(true);
        titleLabel.setBackground(HEADER_COLOR);
        disciplinePanel.add(titleLabel, BorderLayout.NORTH);
        JTable disciplineTable = new JTable();
        disciplineTable.setFont(new Font("Arial", Font.PLAIN, 14));
        disciplineTable.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(disciplineTable);
        disciplinePanel.add(scrollPane, BorderLayout.CENTER);
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(PANEL_COLOR);
        JButton addButton = createButton("Добавить");
        JButton editButton = createButton("Редактировать");
        JButton deleteButton = createButton("Удалить");
        JButton refreshButton = createButton("Обновить");
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        disciplinePanel.add(buttonPanel, BorderLayout.SOUTH);
        refreshDisciplineTable(disciplineTable);
        refreshButton.addActionListener(e -> refreshDisciplineTable(disciplineTable));
        addButton.addActionListener(e -> showDisciplineForm(null, disciplineTable));
        editButton.addActionListener(e -> {
            int selectedRow = disciplineTable.getSelectedRow();
            if (selectedRow >= 0) {
                showDisciplineForm((Integer) disciplineTable.getValueAt(selectedRow, 0),disciplineTable);
            } else {
                JOptionPane.showMessageDialog(this, "Выберите дисциплину для редактирования",
                        "Ошибка", JOptionPane.WARNING_MESSAGE);
            }
        });
        deleteButton.addActionListener(e -> {
            int selectedRow = disciplineTable.getSelectedRow();
            if (selectedRow >= 0) {
                deleteDiscipline((Integer) disciplineTable.getValueAt(selectedRow, 0), disciplineTable);
            } else {
                JOptionPane.showMessageDialog(this, "Выберите дисциплину для удаления",
                        "Ошибка", JOptionPane.WARNING_MESSAGE);
            }
        });
        tabbedPane.addTab("Дисциплины", disciplinePanel);
    }
    private void addDepartmentTab() {
        JPanel departmentPanel = new JPanel(new BorderLayout());
        departmentPanel.setBackground(PANEL_COLOR);
        JLabel titleLabel = new JLabel("Кафедры", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setOpaque(true);
        titleLabel.setBackground(HEADER_COLOR);
        departmentPanel.add(titleLabel, BorderLayout.NORTH);
        JTable departmentTable = new JTable();
        departmentTable.setFont(new Font("Arial", Font.PLAIN, 14));
        departmentTable.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(departmentTable);
        departmentPanel.add(scrollPane, BorderLayout.CENTER);
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(PANEL_COLOR);
        JButton addButton = createButton("Добавить");
        JButton editButton = createButton("Редактировать");
        JButton deleteButton = createButton("Удалить");
        JButton refreshButton = createButton("Обновить");
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        departmentPanel.add(buttonPanel, BorderLayout.SOUTH);
        refreshDepartmentTable(departmentTable);
        refreshButton.addActionListener(e -> refreshDepartmentTable(departmentTable));
        addButton.addActionListener(e -> showDepartmentForm(null, departmentTable));
        editButton.addActionListener(e -> {
            int selectedRow = departmentTable.getSelectedRow();
            if (selectedRow >= 0) {
                showDepartmentForm((Integer) departmentTable.getValueAt(selectedRow, 0),departmentTable);
            } else {
                JOptionPane.showMessageDialog(this, "Выберите кафедру для редактирования",
                        "Ошибка", JOptionPane.WARNING_MESSAGE);
            }
        });
        deleteButton.addActionListener(e -> {
            int selectedRow = departmentTable.getSelectedRow();
            if (selectedRow >= 0) {
                deleteDepartment((Integer) departmentTable.getValueAt(selectedRow, 0), departmentTable);
            } else {
                JOptionPane.showMessageDialog(this, "Выберите кафедру для удаления",
                        "Ошибка", JOptionPane.WARNING_MESSAGE);
            }
        });
        tabbedPane.addTab("Кафедры", departmentPanel);
    }
    private void addDepartmentLeadershipTab() {
        JPanel departmentLeadershipPanel = new JPanel(new BorderLayout());
        departmentLeadershipPanel.setBackground(PANEL_COLOR);
        JLabel titleLabel = new JLabel("Руководители кафедр", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setOpaque(true);
        titleLabel.setBackground(HEADER_COLOR);
        departmentLeadershipPanel.add(titleLabel, BorderLayout.NORTH);
        JTable departmentLeadershipTable = new JTable();
        departmentLeadershipTable.setFont(new Font("Arial", Font.PLAIN, 14));
        departmentLeadershipTable.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(departmentLeadershipTable);
        departmentLeadershipPanel.add(scrollPane, BorderLayout.CENTER);
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(PANEL_COLOR);
        JButton addButton = createButton("Добавить");
        JButton editButton = createButton("Редактировать");
        JButton deleteButton = createButton("Удалить");
        JButton refreshButton = createButton("Обновить");
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        departmentLeadershipPanel.add(buttonPanel, BorderLayout.SOUTH);
        refreshDepartmentLeadershipTable(departmentLeadershipTable);
        refreshButton.addActionListener(e -> refreshDepartmentLeadershipTable(departmentLeadershipTable));
        addButton.addActionListener(e -> showDepartmentLeadershipForm(null, departmentLeadershipTable));
        editButton.addActionListener(e -> {
            int selectedRow = departmentLeadershipTable.getSelectedRow();
            if (selectedRow >= 0) {
                showDepartmentLeadershipForm((Integer) departmentLeadershipTable.getValueAt(selectedRow, 0),departmentLeadershipTable);
            } else {
                JOptionPane.showMessageDialog(this, "Выберите руководителя для редактирования",
                        "Ошибка", JOptionPane.WARNING_MESSAGE);
            }
        });
        deleteButton.addActionListener(e -> {
            int selectedRow = departmentLeadershipTable.getSelectedRow();
            if (selectedRow >= 0) {
                deleteDepartmentLeadership((Integer) departmentLeadershipTable.getValueAt(selectedRow, 0), departmentLeadershipTable);
            } else {
                JOptionPane.showMessageDialog(this, "Выберите руководителя для удаления",
                        "Ошибка", JOptionPane.WARNING_MESSAGE);
            }
        });
        tabbedPane.addTab("Руководители кафедр", departmentLeadershipPanel);
    }
    private void addDisciplineLoadTab() {
        JPanel DisciplineLoadPanel = new JPanel(new BorderLayout());
        DisciplineLoadPanel.setBackground(PANEL_COLOR);
        JLabel titleLabel = new JLabel("Дисципларная нагрузка", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setOpaque(true);
        titleLabel.setBackground(HEADER_COLOR);
        DisciplineLoadPanel.add(titleLabel, BorderLayout.NORTH);
        JTable DisciplineLoadTable = new JTable();
        DisciplineLoadTable.setFont(new Font("Arial", Font.PLAIN, 14));
        DisciplineLoadTable.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(DisciplineLoadTable);
        DisciplineLoadPanel.add(scrollPane, BorderLayout.CENTER);
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(PANEL_COLOR);
        JButton addButton = createButton("Добавить");
        JButton editButton = createButton("Редактировать");
        JButton deleteButton = createButton("Удалить");
        JButton refreshButton = createButton("Обновить");
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        DisciplineLoadPanel.add(buttonPanel, BorderLayout.SOUTH);
        refreshDisciplineLoadTable(DisciplineLoadTable);
        refreshButton.addActionListener(e -> refreshDisciplineLoadTable(DisciplineLoadTable));
        addButton.addActionListener(e -> showDisciplineLoadForm(null, DisciplineLoadTable));
        editButton.addActionListener(e -> {
            int selectedRow = DisciplineLoadTable.getSelectedRow();
            if (selectedRow >= 0) {
                showDisciplineLoadForm((Integer) DisciplineLoadTable.getValueAt(selectedRow, 0),DisciplineLoadTable);
            } else {
                JOptionPane.showMessageDialog(this, "Выберите дисциплину для редактирования",
                        "Ошибка", JOptionPane.WARNING_MESSAGE);
            }
        });
        deleteButton.addActionListener(e -> {
            int selectedRow = DisciplineLoadTable.getSelectedRow();
            if (selectedRow >= 0) {
                deleteDisciplineLoad((Integer) DisciplineLoadTable.getValueAt(selectedRow, 0), DisciplineLoadTable);
            } else {
                JOptionPane.showMessageDialog(this, "Выберите дисциплину для удаления",
                        "Ошибка", JOptionPane.WARNING_MESSAGE);
            }
        });
        tabbedPane.addTab("Дисципларная нагрузка", DisciplineLoadPanel);
    }
    private void addTeachingLoadTab() {
        JPanel teachingLoadPanel = new JPanel(new BorderLayout());
        teachingLoadPanel.setBackground(PANEL_COLOR);
        JLabel titleLabel = new JLabel("Преподавательская нагрузка", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setOpaque(true);
        titleLabel.setBackground(HEADER_COLOR);
        teachingLoadPanel.add(titleLabel, BorderLayout.NORTH);
        JTable teachingLoadTable = new JTable();
        teachingLoadTable.setFont(new Font("Arial", Font.PLAIN, 14));
        teachingLoadTable.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(teachingLoadTable);
        teachingLoadPanel.add(scrollPane, BorderLayout.CENTER);
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(PANEL_COLOR);
        JButton addButton = createButton("Добавить");
        JButton editButton = createButton("Редактировать");
        JButton deleteButton = createButton("Удалить");
        JButton refreshButton = createButton("Обновить");
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        teachingLoadPanel.add(buttonPanel, BorderLayout.SOUTH);
        refreshTeachingLoadTable(teachingLoadTable);
        refreshButton.addActionListener(e -> refreshTeachingLoadTable(teachingLoadTable));
        addButton.addActionListener(e -> showTeachingLoadForm(null, teachingLoadTable));
        editButton.addActionListener(e -> {
            int selectedRow = teachingLoadTable.getSelectedRow();
            if (selectedRow >= 0) {
                showTeachingLoadForm((Integer) teachingLoadTable.getValueAt(selectedRow, 0),teachingLoadTable);
            } else {
                JOptionPane.showMessageDialog(this, "Выберите преподавательскую нагрузку для редактирования",
                        "Ошибка", JOptionPane.WARNING_MESSAGE);
            }
        });
        deleteButton.addActionListener(e -> {
            int selectedRow = teachingLoadTable.getSelectedRow();
            if (selectedRow >= 0) {
                deleteTeachingLoad((Integer) teachingLoadTable.getValueAt(selectedRow, 0), teachingLoadTable);
            } else {
                JOptionPane.showMessageDialog(this, "Выберите преподавательскую нагрузку для удаления",
                        "Ошибка", JOptionPane.WARNING_MESSAGE);
            }
        });
        tabbedPane.addTab("Преподавательская нагрузка", teachingLoadPanel);
    }
    private void showPersonForm(Integer personId, JTable table) {
        JDialog dialog = new JDialog(this, personId == null ? "Добавить человека" : "Редактировать человека", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());
        dialog.getContentPane().setBackground(PANEL_COLOR);
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBackground(PANEL_COLOR);
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JLabel lastNameLabel = new JLabel("Фамилия:");
        JTextField lastNameField = new JTextField();
        JLabel firstNameLabel = new JLabel("Имя:");
        JTextField firstNameField = new JTextField();
        JLabel middleNameLabel = new JLabel("Отчество:");
        JTextField middleNameField = new JTextField();
        JLabel phoneNumberLabel = new JLabel("Номер телефона:");
        JTextField phoneNumberField = new JTextField();
        JLabel birthDateLabel = new JLabel("Дата рождения:");
        JDateChooser birthDateField = new JDateChooser();
        JLabel emailLabel = new JLabel("e-mail:");
        JTextField emailField = new JTextField();
        formPanel.add(lastNameLabel);
        formPanel.add(lastNameField);
        formPanel.add(firstNameLabel);
        formPanel.add(firstNameField);
        formPanel.add(middleNameLabel);
        formPanel.add(middleNameField);
        formPanel.add(phoneNumberLabel);
        formPanel.add(phoneNumberField);
        formPanel.add(birthDateLabel);
        formPanel.add(birthDateField);
        formPanel.add(emailLabel);
        formPanel.add(emailField);
        if (personId != null) {
            try {
                PreparedStatement stmt = connection.prepareStatement("SELECT * FROM human WHERE id = ?");
                stmt.setInt(1, personId);
                ResultSet rs = stmt.executeQuery();
                if (rs.next()) {
                    lastNameField.setText(rs.getString("surname"));
                    firstNameField.setText(rs.getString("name"));
                    middleNameField.setText(rs.getString("patronymic"));
                    phoneNumberField.setText(rs.getString("phone_number"));
                    emailField.setText(rs.getString("e-mail"));
                    birthDateField.setDate(rs.getDate("date_of_birth"));
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Ошибка загрузки данных: " + e.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(PANEL_COLOR);
        JButton saveButton = createButton("Сохранить");
        JButton cancelButton = createButton("Отмена");
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        saveButton.addActionListener(e -> {
            try {
                if (personId == null) {
                    PreparedStatement stmt = connection.prepareStatement("INSERT INTO human (surname, name, patronymic, phone_number, \"e-mail\", date_of_birth) VALUES (?, ?, ?, ?, ?, ?);");
                    stmt.setString(1, lastNameField.getText());
                    stmt.setString(2, firstNameField.getText());
                    stmt.setString(3, middleNameField.getText());
                    stmt.setString(4, phoneNumberField.getText());
                    stmt.setString(5, emailField.getText());
                    java.util.Date utilDate = birthDateField.getDate();
                    java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
                    stmt.setDate(6, sqlDate);
                    stmt.executeUpdate();
                } else {
                    PreparedStatement stmt = connection.prepareStatement(
                            "UPDATE human SET surname=?, name=?, patronymic=?, phone_number=?, \"e-mail\"=?, date_of_birth=? WHERE id = ?;");
                    stmt.setString(1, lastNameField.getText());
                    stmt.setString(2, firstNameField.getText());
                    stmt.setString(3, middleNameField.getText());
                    stmt.setString(4, phoneNumberField.getText());
                    stmt.setString(5, emailField.getText());
                    java.util.Date utilDate = birthDateField.getDate();
                    java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
                    stmt.setDate(6, sqlDate);
                    stmt.setInt(7, personId);
                    stmt.executeUpdate();
                }
                refreshPersonTable(table);
                dialog.dispose();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Ошибка сохранения данных: " + ex.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        });
        cancelButton.addActionListener(e -> dialog.dispose());
        dialog.setVisible(true);
    }
    private void deletePerson(int personId, JTable table) {
        int confirm = JOptionPane.showConfirmDialog(this, "Вы уверены, что хотите удалить этого человека?","Подтверждение удаления", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                PreparedStatement stmt = connection.prepareStatement("DELETE FROM human WHERE id = ?");
                stmt.setInt(1, personId);
                stmt.executeUpdate();
                refreshPersonTable(table);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Ошибка удаления данных: " + e.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    private void showStudentForm(Long studentId, JTable table) {
        JDialog dialog = new JDialog(this, studentId == null ? "Добавить студента" : "Редактировать студента", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());
        dialog.getContentPane().setBackground(PANEL_COLOR);
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBackground(PANEL_COLOR);
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JLabel human_idLabel = new JLabel("id Человека:");
        JTextField human_idField = new JTextField();
        JLabel group_idLabel = new JLabel("id Учебной группы:");
        JTextField group_idField = new JTextField();
        JLabel dateLabel = new JLabel("Дата начала обучения:");
        JDateChooser dateField = new JDateChooser();
        formPanel.add(human_idLabel);
        formPanel.add(human_idField);
        formPanel.add(group_idLabel);
        formPanel.add(group_idField);
        formPanel.add(dateLabel);
        formPanel.add(dateField);
        if (studentId != null) {
            try {
                PreparedStatement stmt = connection.prepareStatement("SELECT * FROM student WHERE id = ?");
                stmt.setLong(1, studentId);
                ResultSet rs = stmt.executeQuery();
                if (rs.next()) {
                    human_idField.setText(rs.getString("human_id"));
                    group_idField.setText(rs.getString("study_group_id"));
                    dateField.setDate(rs.getDate("start_of_studing"));
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Ошибка загрузки данных: " + e.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(PANEL_COLOR);
        JButton saveButton = createButton("Сохранить");
        JButton cancelButton = createButton("Отмена");
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        saveButton.addActionListener(e -> {
            try {
                if (studentId == null) {
                    PreparedStatement stmt = connection.prepareStatement(
                            "INSERT INTO student(human_id, study_group_id, start_of_studing) VALUES (?, ?, ?);");
                    stmt.setInt(1, Integer.parseInt(human_idField.getText()));
                    stmt.setInt(2, Integer.parseInt(group_idField.getText()));
                    java.util.Date utilDate = dateField.getDate();
                    java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
                    stmt.setDate(3, sqlDate);
                    stmt.executeUpdate();
                } else {
                    PreparedStatement stmt = connection.prepareStatement(
                            "UPDATE student SET human_id=?, study_group_id=?, start_of_studing=? WHERE id = ?;");
                    stmt.setInt(1, Integer.parseInt(human_idField.getText()));
                    stmt.setInt(2, Integer.parseInt(group_idField.getText()));
                    java.util.Date utilDate = dateField.getDate();
                    java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
                    stmt.setDate(3, sqlDate);
                    stmt.setLong(4, studentId);
                    stmt.executeUpdate();
                }
                refreshStudentsTable(table);
                dialog.dispose();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Ошибка сохранения данных: " + ex.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        });
        cancelButton.addActionListener(e -> dialog.dispose());
        dialog.setVisible(true);}
    private void deleteStudent(Long studentId, JTable table) {
        int confirm = JOptionPane.showConfirmDialog(this, "Вы уверены, что хотите удалить этого студента?",
                "Подтверждение удаления", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                PreparedStatement stmt = connection.prepareStatement("DELETE FROM student WHERE id = ?");
                stmt.setLong(1, studentId);
                stmt.executeUpdate();
                refreshStudentsTable(table);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Ошибка удаления данных: " + e.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);}}}
    private void showTeacherForm(Long teacherId, JTable table) {
        JDialog dialog = new JDialog(this, teacherId == null ? "Добавить преподавателя" : "Редактировать преподавателя", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());
        dialog.getContentPane().setBackground(PANEL_COLOR);
        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));
        panel.setBackground(PANEL_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JLabel human_idLabel = new JLabel("id Человека:");
        JTextField human_idField = new JTextField();
        JLabel department_idLabel = new JLabel("id Кафедры:");
        JTextField department_idField = new JTextField();
        JLabel skill_levelLabel = new JLabel("Уровень квалификации:");
        JTextField skill_levelField = new JTextField();
        JLabel job_titleLabel = new JLabel("Должность:");
        JTextField job_titleField = new JTextField();
        JLabel max_loadLabel = new JLabel("Максимальная нагрузка (часы):");
        JTextField max_loadField = new JTextField();
        JLabel wagesLabel = new JLabel("Заработная плата:");
        JTextField wagesField = new JTextField();
        panel.add(human_idLabel);
        panel.add(human_idField);
        panel.add(department_idLabel);
        panel.add(department_idField);
        panel.add(skill_levelLabel);
        panel.add(skill_levelField);
        panel.add(job_titleLabel);
        panel.add(job_titleField);
        panel.add(max_loadLabel);
        panel.add(max_loadField);
        panel.add(wagesLabel);
        panel.add(wagesField);
        if (teacherId != null) {
            try {
                PreparedStatement stmt = connection.prepareStatement("SELECT * FROM student WHERE id = ?");
                stmt.setLong(1, teacherId);
                ResultSet rs = stmt.executeQuery();
                if (rs.next()) {
                    human_idField.setText(rs.getString("human_id"));
                    department_idField.setText(rs.getString("department_id"));
                    skill_levelField.setText(rs.getString("skill_level"));
                    job_titleField.setText(rs.getString("job_title"));
                    max_loadField.setText(rs.getString("maximum_hourly_load"));
                    wagesField.setText(rs.getString("wages"));
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Ошибка загрузки данных: " + e.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(PANEL_COLOR);
        JButton saveButton = createButton("Сохранить");
        JButton cancelButton = createButton("Отмена");
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        dialog.add(panel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        saveButton.addActionListener(e -> {
            try {
                if (teacherId == null) {
                    PreparedStatement stmt = connection.prepareStatement(
                            "INSERT INTO lecturer(human_id, department_id, skill_level, job_title, maximum_hourly_load, wages) VALUES (?, ?, ?, ?, ?, ?);");
                    stmt.setInt(1, Integer.parseInt(human_idField.getText()));
                    stmt.setInt(2, Integer.parseInt(department_idField.getText()));
                    stmt.setString(3, skill_levelField.getText());
                    stmt.setString(4, job_titleField.getText());
                    stmt.setInt(5, Integer.parseInt(max_loadField.getText()));
                    stmt.setInt(6, Integer.parseInt(wagesField.getText()));
                    stmt.executeUpdate();
                } else {
                    PreparedStatement stmt = connection.prepareStatement(
                            "UPDATE lecturer SET human_id=?, department_id=?, skill_level=?, job_title=?, maximum_hourly_load=?, wages=? WHERE personnel_number = ?;");
                    stmt.setInt(1, Integer.parseInt(human_idField.getText()));
                    stmt.setInt(2, Integer.parseInt(department_idField.getText()));
                    stmt.setString(3, skill_levelField.getText());
                    stmt.setString(4, job_titleField.getText());
                    stmt.setInt(5, Integer.parseInt(max_loadField.getText()));
                    stmt.setInt(6, Integer.parseInt(wagesField.getText()));
                    stmt.setLong(7, teacherId);
                    stmt.executeUpdate();
                }
                refreshStudentsTable(table);
                dialog.dispose();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Ошибка сохранения данных: " + ex.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        });
        cancelButton.addActionListener(e -> dialog.dispose());
        dialog.setVisible(true);
    }
    private void deleteTeacher(Long teacherId, JTable table) {
        int confirm = JOptionPane.showConfirmDialog(this, "Вы уверены, что хотите удалить этого преподавателя?", "Подтверждение удаления", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                PreparedStatement stmt = connection.prepareStatement("DELETE FROM lecturer WHERE id = ?");
                stmt.setLong(1, teacherId);
                stmt.executeUpdate();
                refreshTeacherTable(table);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Ошибка удаления данных: " + e.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);}}}
    private void showGroupForm(Integer groupId, JTable table) {
        JDialog dialog = new JDialog(this, groupId == null ? "Добавить группу" : "Редактировать группу", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());
        dialog.getContentPane().setBackground(PANEL_COLOR);
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBackground(PANEL_COLOR);
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JLabel nameLabel = new JLabel("Наименование:");
        JTextField nameField = new JTextField();
        JLabel abbreviationLabel = new JLabel("Аббревиатура:");
        JTextField abbreviationField = new JTextField();
        formPanel.add(nameLabel);
        formPanel.add(nameField);
        formPanel.add(abbreviationLabel);
        formPanel.add(abbreviationField);
        if (groupId != null) {
            try {
                PreparedStatement stmt = connection.prepareStatement("SELECT * FROM study_group WHERE id = ?");
                stmt.setInt(1, groupId);
                ResultSet rs = stmt.executeQuery();
                if (rs.next()) {
                    nameField.setText(rs.getString("name"));
                    abbreviationField.setText(rs.getString("abbreviation"));
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Ошибка загрузки данных: " + e.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(PANEL_COLOR);
        JButton saveButton = createButton("Сохранить");
        JButton cancelButton = createButton("Отмена");

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);

        // Обработчики событий
        saveButton.addActionListener(e -> {
            try {
                if (groupId == null) {
                    // Добавление новой группы
                    PreparedStatement stmt = connection.prepareStatement(
                            "INSERT INTO study_group(name, abbreviation) VALUES (?, ?);");
                    stmt.setString(1, nameField.getText());
                    stmt.setString(2, abbreviationField.getText());
                    stmt.executeUpdate();
                } else {
                    // Обновление существующего студента
                    PreparedStatement stmt = connection.prepareStatement(
                            "UPDATE study_group SET name=?, abbreviation=? WHERE id = ?;");
                    stmt.setString(1, nameField.getText());
                    stmt.setString(2, abbreviationField.getText());
                    stmt.setInt(3, groupId);
                    stmt.executeUpdate();
                }
                refreshGroupTable(table);
                dialog.dispose();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Ошибка сохранения данных: " + ex.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelButton.addActionListener(e -> dialog.dispose());

        dialog.setVisible(true);
    }

    private void deleteGroup(int groupId, JTable table) {
        int confirm = JOptionPane.showConfirmDialog(this, "Вы уверены, что хотите удалить эту группу?",
                "Подтверждение удаления", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                PreparedStatement stmt = connection.prepareStatement("DELETE FROM study_group WHERE id = ?");
                stmt.setInt(1, groupId);
                stmt.executeUpdate();
                refreshGroupTable(table);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Ошибка удаления данных: " + e.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void showDisciplineForm(Integer disciplineId, JTable table) {
        JDialog dialog = new JDialog(this, disciplineId == null ? "Добавить дисциплину" : "Редактировать дисциплину", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());
        dialog.getContentPane().setBackground(PANEL_COLOR);
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBackground(PANEL_COLOR);
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JLabel nameLabel = new JLabel("Наименование:");
        JTextField nameField = new JTextField();
        JLabel department_idLabel = new JLabel("id Кафедры:");
        JTextField department_idField = new JTextField();
        JLabel controlLabel = new JLabel("Формат контроля знаний:");
        JComboBox<String> controlCombo = new JComboBox<>(new String[]{"Экзамен", "Диф.зачет", "Зачет"});
        JLabel lectureLabel = new JLabel("Количество часов лекций:");
        JTextField lectureField = new JTextField();
        JLabel practiceLabel = new JLabel("Количество часов практических занятий:");
        JTextField practiceField = new JTextField();
        JLabel laboratoryLabel = new JLabel("Количество часов лабораторных занятий:");
        JTextField laboratoryField = new JTextField();
        formPanel.add(nameLabel);
        formPanel.add(nameField);
        formPanel.add(department_idLabel);
        formPanel.add(department_idField);
        formPanel.add(controlLabel);
        formPanel.add(controlCombo);
        formPanel.add(lectureLabel);
        formPanel.add(lectureField);
        formPanel.add(practiceLabel);
        formPanel.add(practiceField);
        formPanel.add(laboratoryLabel);
        formPanel.add(laboratoryField);
        if (disciplineId != null) {
            try {
                PreparedStatement stmt = connection.prepareStatement("SELECT * FROM discipline WHERE id = ?");
                stmt.setInt(1, disciplineId);
                ResultSet rs = stmt.executeQuery();
                if (rs.next()) {
                    department_idField.setText(rs.getString("department_id"));
                    nameField.setText(rs.getString("name"));
                    controlCombo.setSelectedItem(rs.getString("knowledge_control"));
                    lectureField.setText(rs.getString("lecture_hours"));
                    practiceField.setText(rs.getString("practice_hours"));
                    laboratoryField.setText(rs.getString("laboratory_hours"));
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Ошибка загрузки данных: " + e.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(PANEL_COLOR);
        JButton saveButton = createButton("Сохранить");
        JButton cancelButton = createButton("Отмена");
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        saveButton.addActionListener(e -> {
            try {
                if (disciplineId == null) {
                    PreparedStatement stmt = connection.prepareStatement(
                            "INSERT INTO discipline(department_id, name, knowledge_control, lecture_hours, practice_hours, laboratory_hours)VALUES (?, ?, ?, ?, ?, ?);");
                    stmt.setInt(1, Integer.parseInt(department_idField.getText()));
                    stmt.setString(2, nameField.getText());
                    stmt.setString(3, controlCombo.getSelectedItem().toString());
                    stmt.setInt(4, Integer.parseInt(lectureField.getText()));
                    stmt.setInt(5, Integer.parseInt(practiceField.getText()));
                    stmt.setInt(6, Integer.parseInt(laboratoryField.getText()));
                    stmt.executeUpdate();
                } else {
                    PreparedStatement stmt = connection.prepareStatement(
                            "UPDATE discipline SET department_id=?, name=?, knowledge_control=?, lecture_hours=?, practice_hours=?, laboratory_hours=? WHERE id = ?;");
                    stmt.setInt(1, Integer.parseInt(department_idField.getText()));
                    stmt.setString(2, nameField.getText());
                    stmt.setString(3, controlCombo.getSelectedItem().toString());
                    System.out.println(controlCombo.getSelectedItem().toString());
                    stmt.setInt(4, Integer.parseInt(lectureField.getText()));
                    stmt.setInt(5, Integer.parseInt(practiceField.getText()));
                    stmt.setInt(6, Integer.parseInt(laboratoryField.getText()));
                    stmt.setInt(7, disciplineId);
                    stmt.executeUpdate();
                }
                refreshDisciplineTable(table);
                dialog.dispose();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Ошибка сохранения данных: " + ex.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        });
        cancelButton.addActionListener(e -> dialog.dispose());
        dialog.setVisible(true);
    }
    private void deleteDiscipline(int disciplineId, JTable table) {
        int confirm = JOptionPane.showConfirmDialog(this, "Вы уверены, что хотите удалить эту дисциплину?",
                "Подтверждение удаления", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                PreparedStatement stmt = connection.prepareStatement("DELETE FROM discipline WHERE id = ?");
                stmt.setInt(1, disciplineId);
                stmt.executeUpdate();
                refreshDisciplineTable(table);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Ошибка удаления данных: " + e.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    private void showDepartmentForm(Integer departmentId, JTable table) {
        JDialog dialog = new JDialog(this, departmentId == null ? "Добавить кафедру" : "Редактировать кафедру", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());
        dialog.getContentPane().setBackground(PANEL_COLOR);
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBackground(PANEL_COLOR);
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JLabel nameLabel = new JLabel("Наименование:");
        JTextField nameField = new JTextField();
        JLabel name_instituteLabel = new JLabel("Наименование института:");
        JTextField name_instituteField = new JTextField();
        JLabel abbreviationLabel = new JLabel("Аббревиатура:");
        JTextField abbreviationField = new JTextField();
        formPanel.add(nameLabel);
        formPanel.add(nameField);
        formPanel.add(name_instituteLabel);
        formPanel.add(name_instituteField);
        formPanel.add(abbreviationLabel);
        formPanel.add(abbreviationField);
        if (departmentId != null) {
            try {
                PreparedStatement stmt = connection.prepareStatement("SELECT * FROM department WHERE id = ?");
                stmt.setInt(1, departmentId);
                ResultSet rs = stmt.executeQuery();
                if (rs.next()) {
                    nameField.setText(rs.getString("name"));
                    name_instituteField.setText(rs.getString("name_institute"));
                    abbreviationField.setText(rs.getString("abbreviation"));
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Ошибка загрузки данных: " + e.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(PANEL_COLOR);
        JButton saveButton = createButton("Сохранить");
        JButton cancelButton = createButton("Отмена");
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        saveButton.addActionListener(e -> {
            try {
                if (departmentId == null) {
                    PreparedStatement stmt = connection.prepareStatement(
                            "INSERT INTO department(name, name_institute, abbreviation) VALUES (?, ?, ?);");
                    stmt.setString(1, nameField.getText());
                    stmt.setString(2, name_instituteField.getText());
                    stmt.setString(3, abbreviationField.getText());
                    stmt.executeUpdate();
                } else {
                    PreparedStatement stmt = connection.prepareStatement(
                            "UPDATE department SET name=?, name_institute=?, abbreviation=? WHERE id = ?;");
                    stmt.setString(1, nameField.getText());
                    stmt.setString(2, name_instituteField.getText());
                    stmt.setString(3, abbreviationField.getText());
                    stmt.setInt(4, departmentId);
                    stmt.executeUpdate();
                }
                refreshDepartmentTable(table);
                dialog.dispose();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Ошибка сохранения данных: " + ex.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        });
        cancelButton.addActionListener(e -> dialog.dispose());
        dialog.setVisible(true);
    }
    private void deleteDepartment(int departmentId, JTable table) {
        int confirm = JOptionPane.showConfirmDialog(this, "Вы уверены, что хотите удалить эту кафедру?",
                "Подтверждение удаления", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                PreparedStatement stmt = connection.prepareStatement("DELETE FROM department WHERE id = ?");
                stmt.setInt(1, departmentId);
                stmt.executeUpdate();
                refreshGroupTable(table);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Ошибка удаления данных: " + e.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    private void showDepartmentLeadershipForm(Integer departmentLeadershipId, JTable table) {
        JDialog dialog = new JDialog(this, departmentLeadershipId == null ? "Добавить человека" : "Редактировать человека", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());
        dialog.getContentPane().setBackground(PANEL_COLOR);
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBackground(PANEL_COLOR);
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JLabel personnel_numberLabel = new JLabel("Табельный номер преподавателя:");
        JTextField personnel_numberField = new JTextField();
        JLabel department_idLabel = new JLabel("id кафедры:");
        JTextField department_idField = new JTextField();
        JLabel dateLabel = new JLabel("Дата начала руководства:");
        JDateChooser dateField = new JDateChooser();
        formPanel.add(personnel_numberLabel);
        formPanel.add(personnel_numberField);
        formPanel.add(department_idLabel);
        formPanel.add(department_idField);
        formPanel.add(dateLabel);
        formPanel.add(dateField);
        if (departmentLeadershipId != null) {
            try { PreparedStatement stmt = connection.prepareStatement("SELECT * FROM manual WHERE personnel_number = ?");
                stmt.setInt(1, departmentLeadershipId);
                ResultSet rs = stmt.executeQuery();
                if (rs.next()) {
                    personnel_numberField.setText(rs.getString("personnel_number"));
                    department_idField.setText(rs.getString("department_id"));
                    dateField.setDate(rs.getDate("start_of_management"));
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Ошибка загрузки данных: " + e.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(PANEL_COLOR);
        JButton saveButton = createButton("Сохранить");
        JButton cancelButton = createButton("Отмена");
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        saveButton.addActionListener(e -> {
            try {
                if (departmentLeadershipId == null) {
                    PreparedStatement stmt = connection.prepareStatement(
                            "INSERT INTO manual(personnel_number, department_id, start_of_management)VALUES (?, ?, ?);");
                    stmt.setInt(1, Integer.parseInt(personnel_numberField.getText()));
                    stmt.setInt(2, Integer.parseInt(department_idField.getText()));
                    java.util.Date utilDate = dateField.getDate();
                    java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
                    stmt.setDate(3, sqlDate);
                    stmt.executeUpdate();
                } else {
                    PreparedStatement stmt = connection.prepareStatement(
                            "UPDATE manual SET department_id=?, start_of_management=? WHERE personnel_number = ?;");
                    stmt.setInt(1, Integer.parseInt(department_idField.getText()));
                    java.util.Date utilDate = dateField.getDate();
                    java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
                    stmt.setDate(2, sqlDate);
                    stmt.setInt(3, departmentLeadershipId);
                    stmt.executeUpdate();
                }
                refreshDepartmentLeadershipTable(table);
                dialog.dispose();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Ошибка сохранения данных: " + ex.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        });
        cancelButton.addActionListener(e -> dialog.dispose());
        dialog.setVisible(true);
    }
    private void deleteDepartmentLeadership(int departmentLeadershipId, JTable table) {
        int confirm = JOptionPane.showConfirmDialog(this, "Вы уверены, что хотите удалить этого руководителя?",
                "Подтверждение удаления", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try { PreparedStatement stmt = connection.prepareStatement("DELETE FROM manual WHERE personnel_number = ?");
                stmt.setInt(1, departmentLeadershipId);
                stmt.executeUpdate();
                refreshPersonTable(table);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Ошибка удаления данных: " + e.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(BUTTON_COLOR);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(120, 30));
        return button;
    }
    private void showDisciplineLoadForm(Integer disciplineLoadId, JTable table) {
        JDialog dialog = new JDialog(this, disciplineLoadId == null ? "Добавить дисциплинарную нагрузку" : "Редактировать дисциплинарную нагрузку", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());
        dialog.getContentPane().setBackground(PANEL_COLOR);
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBackground(PANEL_COLOR);
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JLabel discipline_idLabel = new JLabel("id Дисциплины:");
        JTextField discipline_idField = new JTextField();
        JLabel group_idLabel = new JLabel("id Учебной группы:");
        JTextField group_idField = new JTextField();
        JLabel lecturerLabel = new JLabel("Ведение лекций:");
        JComboBox<String> lecturerCombo = new JComboBox<>(new String[]{"true", "false"});
        JLabel practiceLabel = new JLabel("Ведение практик:");
        JComboBox<String> practiceCombo = new JComboBox<>(new String[]{"true", "false"});
        JLabel laboratoryLabel = new JLabel("Ведение лабораторных:");
        JComboBox<String> laboratoryCombo = new JComboBox<>(new String[]{"true", "false"});
        formPanel.add(discipline_idLabel);
        formPanel.add(discipline_idField);
        formPanel.add(group_idLabel);
        formPanel.add(group_idField);
        formPanel.add(lecturerLabel);
        formPanel.add(lecturerCombo);
        formPanel.add(practiceLabel);
        formPanel.add(practiceCombo);
        formPanel.add(laboratoryLabel);
        formPanel.add(laboratoryCombo);
        if (disciplineLoadId != null) {
            try { PreparedStatement stmt = connection.prepareStatement("SELECT * FROM discipline_load WHERE id = ?");
                stmt.setInt(1, disciplineLoadId);
                ResultSet rs = stmt.executeQuery();
                if (rs.next()) {
                    discipline_idField.setText(rs.getString("discipline_id"));
                    group_idField.setText(rs.getString("study_group_id"));
                    lecturerCombo.setSelectedItem(rs.getString("giving_lectures"));
                    practiceCombo.setSelectedItem(rs.getString("giving_practice"));
                    laboratoryCombo.setSelectedItem(rs.getString("giving_laboratory"));
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Ошибка загрузки данных: " + e.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(PANEL_COLOR);
        JButton saveButton = createButton("Сохранить");
        JButton cancelButton = createButton("Отмена");
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        saveButton.addActionListener(e -> {
            try {
                if (disciplineLoadId == null) {
                    PreparedStatement stmt = connection.prepareStatement(
                            "INSERT INTO discipline_load(discipline_id, study_group_id, giving_lectures, giving_practice, giving_laboratory) VALUES (?, ?, ?, ?, ?);");
                    stmt.setInt(1, Integer.parseInt(discipline_idField.getText()));
                    stmt.setInt(2, Integer.parseInt(group_idField.getText()));
                    Boolean bool1 = Boolean.valueOf(lecturerCombo.getSelectedItem().toString());
                    stmt.setBoolean(3, bool1);
                    Boolean bool2 = Boolean.valueOf(practiceCombo.getSelectedItem().toString());
                    stmt.setBoolean(4, bool2);
                    Boolean bool3 = Boolean.valueOf(laboratoryCombo.getSelectedItem().toString());
                    stmt.setBoolean(5, bool3);
                    stmt.executeUpdate();
                } else {
                    PreparedStatement stmt = connection.prepareStatement(
                            "UPDATE discipline_load SET discipline_id=?, study_group_id=?, giving_lectures=?, giving_practice=?, giving_laboratory=? WHERE id = ?;");
                    stmt.setInt(1, Integer.parseInt(discipline_idField.getText()));
                    stmt.setInt(2, Integer.parseInt(group_idField.getText()));
                    Boolean bool1 = Boolean.valueOf(lecturerCombo.getSelectedItem().toString());
                    stmt.setBoolean(3, bool1);
                    Boolean bool2 = Boolean.valueOf(practiceCombo.getSelectedItem().toString());
                    stmt.setBoolean(4, bool2);
                    Boolean bool3 = Boolean.valueOf(laboratoryCombo.getSelectedItem().toString());
                    stmt.setBoolean(5, bool3);
                    stmt.setInt(6, disciplineLoadId);
                    stmt.executeUpdate();
                }
                refreshDisciplineLoadTable(table);
                dialog.dispose();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Ошибка сохранения данных: " + ex.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        });
        cancelButton.addActionListener(e -> dialog.dispose());
        dialog.setVisible(true);
    }
    private void deleteDisciplineLoad(int disciplineLoadId, JTable table) {
        int confirm = JOptionPane.showConfirmDialog(this, "Вы уверены, что хотите удалить эту дисциплинарную нагрузку?",
                "Подтверждение удаления", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                PreparedStatement stmt = connection.prepareStatement("DELETE FROM discipline_load WHERE id = ?");
                stmt.setInt(1, disciplineLoadId);
                stmt.executeUpdate();
                refreshDisciplineLoadTable(table);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Ошибка удаления данных: " + e.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    private void showTeachingLoadForm(Integer teachingLoadId, JTable table) {
        JDialog dialog = new JDialog(this, teachingLoadId == null ? "Добавить дисциплинарную нагрузку" : "Редактировать дисциплинарную нагрузку", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());
        dialog.getContentPane().setBackground(PANEL_COLOR);
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBackground(PANEL_COLOR);
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JLabel personnel_numberLabel = new JLabel("Табельный номер преподавателя:");
        JTextField personnel_numberField = new JTextField();
        JLabel discipline_load_idLabel = new JLabel("id Дисциплинарной нагрузки:");
        JTextField discipline_load_idField = new JTextField();
        JLabel semestorLabel = new JLabel("Семестр:");
        JTextField semestorField = new JTextField();
        formPanel.add(personnel_numberLabel);
        formPanel.add(personnel_numberField);
        formPanel.add(discipline_load_idLabel);
        formPanel.add(discipline_load_idField);
        formPanel.add(semestorLabel);
        formPanel.add(semestorField);
        if (teachingLoadId != null) {
            try {
                PreparedStatement stmt = connection.prepareStatement("SELECT * FROM lecturer_load WHERE id = ?");
                stmt.setInt(1, teachingLoadId);
                ResultSet rs = stmt.executeQuery();
                if (rs.next()) {
                    personnel_numberField.setText(rs.getString("personnel_number"));
                    discipline_load_idField.setText(rs.getString("discipline_load_id"));
                    semestorField.setText(rs.getString("semester"));
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Ошибка загрузки данных: " + e.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(PANEL_COLOR);
        JButton saveButton = createButton("Сохранить");
        JButton cancelButton = createButton("Отмена");
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        saveButton.addActionListener(e -> {
            try {
                if (teachingLoadId == null) {
                    PreparedStatement stmt = connection.prepareStatement(
                            "INSERT INTO lecturer_load(personnel_number, discipline_load_id, semester) VALUES (?, ?, ?);");
                    stmt.setInt(1, Integer.parseInt(personnel_numberField.getText()));
                    stmt.setInt(2, Integer.parseInt(discipline_load_idField.getText()));
                    stmt.setInt(3, Integer.parseInt(semestorField.getText()));
                    stmt.executeUpdate();
                } else {
                    PreparedStatement stmt = connection.prepareStatement(
                            "UPDATE lecturer_load SET personnel_number=?, discipline_load_id=?, semester=? WHERE id = ?");
                    stmt.setInt(1, Integer.parseInt(personnel_numberField.getText()));
                    stmt.setInt(2, Integer.parseInt(discipline_load_idField.getText()));
                    stmt.setInt(3, Integer.parseInt(semestorField.getText()));
                    stmt.setInt(4, teachingLoadId);
                    stmt.executeUpdate();
                }
                refreshTeachingLoadTable(table);
                dialog.dispose();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Ошибка сохранения данных: " + ex.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        });
        cancelButton.addActionListener(e -> dialog.dispose());
        dialog.setVisible(true);
    }
    private void deleteTeachingLoad(Integer teachingLoadId, JTable table) {
        int confirm = JOptionPane.showConfirmDialog(this, "Вы уверены, что хотите удалить эту преподавательскую нагрузку?",
                "Подтверждение удаления", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                PreparedStatement stmt = connection.prepareStatement("DELETE FROM lecturer_load WHERE id = ?");
                stmt.setInt(1, teachingLoadId);
                stmt.executeUpdate();
                refreshTeachingLoadTable(table);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Ошибка удаления данных: " + e.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    private void addSelectTab() {
        JPanel selectPanel = new JPanel(new BorderLayout());
        selectPanel.setBackground(PANEL_COLOR);
        JLabel titleLabel = new JLabel("SELECT-запросы", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setOpaque(true);
        titleLabel.setBackground(HEADER_COLOR);
        selectPanel.add(titleLabel, BorderLayout.NORTH);
        JPanel buttonPanel = new JPanel(new GridLayout(5, 1, 10, 10));
        buttonPanel.setBackground(PANEL_COLOR);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JButton btn1 = createButton("1. Студенты по группе");
        btn1.addActionListener(e -> {
            String groupName = JOptionPane.showInputDialog(this, "Введите название группы:", "УВП-211");
            if (groupName != null && !groupName.trim().isEmpty()) {
                executeParameterizedQuery(
                        "SELECT human.surname, human.name, human.patronymic, study_group.abbreviation\n" +
                                "FROM human\n" +
                                "JOIN student ON human.id = student.human_id\n" +
                                "JOIN study_group ON student.study_group_id = study_group.id\n" +
                                "WHERE study_group.abbreviation = ?\n;",
                        new Object[]{groupName.trim()},
                        "Студенты группы '" + groupName + "'"
                );
            }
        });
        JButton btn2 = createButton("2. Дисциплины для группы по экзамену");
        btn2.addActionListener(e -> {
            String groupName = JOptionPane.showInputDialog(this, "Введите название группы:", "УВП-211");
            if (groupName != null && !groupName.trim().isEmpty()) {
                executeParameterizedQuery(
                        "SELECT DISTINCT discipline.name, discipline.knowledge_control, study_group.abbreviation\n" +
                                "FROM study_group\n" +
                                "JOIN discipline_load ON study_group.id = discipline_load.study_group_id\n" +
                                "JOIN discipline ON discipline_load.discipline_id = discipline.id\n" +
                                "WHERE study_group.abbreviation = ? AND discipline.knowledge_control = 'Экзамен';\n",
                        new Object[]{groupName.trim()},
                        "Экзамены для группы '" + groupName + "'"
                );
            }
        });
        JButton btn3 = createButton("3. Дисциплины на кафедре");
        btn3.addActionListener(e -> {
            String name_department = JOptionPane.showInputDialog(this, "Введите наименование кафедры:", "Институт управления и цифровых технологий");
            if (name_department != null && !name_department.trim().isEmpty()) {
                executeParameterizedQuery(
                        "SELECT discipline.name, department.name_institute\n" +
                                "FROM department\n" +
                                "JOIN discipline\n" +
                                "ON department.id = discipline.department_id\n" +
                                "WHERE department.name_institute = ?\n",
                        new Object[]{name_department.trim()},
                        "Дисциплины на кафедре '" + name_department + "'"
                );
            }
        });
        JButton btn4 = createButton("4. Преподаватели старше");
        btn4.addActionListener(e -> {
            String minAge = JOptionPane.showInputDialog(this, "Введите возраст преподавателя:", "50");
            if (minAge != null && !minAge.trim().isEmpty()) {
                try {
                    int age = Integer.parseInt(minAge.trim());
                    executeParameterizedQuery(
                            "SELECT human.surname, human.name, human.patronymic, date_part('year', age(human.date_of_birth)) AS age\n" +
                                    "FROM human\n" +
                                    "JOIN lecturer ON human.id = lecturer.human_id\n" +
                                    "WHERE date_part('year', age(human.date_of_birth)) > ? ;\n",
                            new Object[]{age},
                            "Преподаватели старше " + age + " лет"
                    );
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Введите корректный возраст", "Ошибка", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        JButton btn5 = createButton("5. Нагрузка преподавателя");
        btn5.addActionListener(e -> {
            String personnel_number = JOptionPane.showInputDialog(this, "Введите табельный номер преподавания:", "20742");
            if (personnel_number != null && !personnel_number.trim().isEmpty()) {
                try {
                    int person_number = Integer.parseInt(personnel_number.trim());
                    executeParameterizedQuery(
                            "SELECT lecturer_load.personnel_number, discipline.name, study_group.abbreviation, discipline.knowledge_control\n" +
                                    "FROM lecturer_load\n" +
                                    "JOIN discipline_load ON lecturer_load.discipline_load_id = discipline_load.id\n" +
                                    "JOIN study_group ON discipline_load.study_group_id = study_group.id\n" +
                                    "JOIN discipline ON discipline_load.discipline_id = discipline.id\n" +
                                    "WHERE lecturer_load.personnel_number = ?;\n",
                            new Object[]{person_number},
                            "Нагрузка преподавателя с табельным номером '" + person_number + "'"
                    );
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Введите корректный табельный номер", "Ошибка", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        buttonPanel.add(btn1);
        buttonPanel.add(btn2);
        buttonPanel.add(btn3);
        buttonPanel.add(btn4);
        buttonPanel.add(btn5);
        selectPanel.add(buttonPanel, BorderLayout.CENTER);
        tabbedPane.addTab("SELECT", selectPanel);
    }
    private void executeParameterizedQuery(String query, Object[] parameters, String title) {
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            for (int i = 0; i < parameters.length; i++) {
                stmt.setObject(i + 1, parameters[i]);
            }
            ResultSet rs = stmt.executeQuery();
            showResultsInDialog(rs, title);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Ошибка выполнения запроса:\n" + e.getMessage(),
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }
    private void showResultsInDialog(ResultSet rs, String title) throws SQLException {
        DefaultTableModel model = new DefaultTableModel();
        ResultSetMetaData metaData = rs.getMetaData();
        int columnCount = metaData.getColumnCount();
        for (int i = 1; i <= columnCount; i++) {
            model.addColumn(metaData.getColumnName(i));
        }
        while (rs.next()) {
            Object[] row = new Object[columnCount];
            for (int i = 1; i <= columnCount; i++) {
                row[i - 1] = rs.getObject(i);
            }
            model.addRow(row);
        }
        JDialog resultDialog = new JDialog(this, title, false);
        resultDialog.setSize(900, 600);
        resultDialog.setLocationRelativeTo(this);
        resultDialog.setLayout(new BorderLayout());
        JTable resultTable = new JTable(model);
        resultTable.setFont(new Font("Arial", Font.PLAIN, 14));
        resultTable.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(resultTable);
        resultDialog.add(scrollPane, BorderLayout.CENTER);
        JButton closeButton = createButton("Закрыть");
        closeButton.addActionListener(e -> resultDialog.dispose());
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(closeButton);
        resultDialog.add(buttonPanel, BorderLayout.SOUTH);
        resultDialog.setVisible(true);
    }
    private static void setUIFont(javax.swing.plaf.FontUIResource f) {
        java.util.Enumeration<Object> keys = UIManager.getDefaults().keys();
        while (keys.hasMoreElements()) {
            Object key = keys.nextElement();
            Object value = UIManager.get(key);
            if (value instanceof javax.swing.plaf.FontUIResource) {
                UIManager.put(key, f); }}}
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Main app = new Main();
            app.setVisible(true);}); }}
