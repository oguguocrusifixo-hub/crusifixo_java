
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.print.*;
import java.io.*;
import java.util.*;
import java.nio.charset.StandardCharsets;
import java.text.MessageFormat;

public class BUAdvancedTimetable extends JFrame {

    private DefaultTableModel model;
    private JTable table;
    private JTextField searchField;

    private JLabel totalLabel;
    private JLabel courseLabel;
    private JLabel lecturerLabel;
    private JLabel venueLabel;

    private final String DATA_FILE = "bu_timetable_data.dat";

    private final String[] columns = {
        "Day", "Course Code", "Course Title",
        "Group", "Lecturer", "Venue",
        "Start Time", "End Time"
    };

    private Color darkBlue = new Color(20, 40, 75);
    private Color lightBlue = new Color(40, 110, 190);
    private Color background = new Color(242, 246, 252);

    public BUAdvancedTimetable() {

        setTitle("BU Advanced Timetable Management System");
        setSize(1250, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(32);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setSelectionBackground(new Color(190, 215, 245));
        table.setGridColor(new Color(220, 225, 235));
        table.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        table.setAutoCreateRowSorter(true);

        loadData();

        if (model.getRowCount() == 0) {
            loadBUData();
            saveData();
        }

        createInterface();
        updateStatistics();
    }

    private void createInterface() {

        setLayout(new BorderLayout());

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(darkBlue);
        header.setBorder(
            BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        JLabel title = new JLabel(
            "BU TIMETABLE MANAGEMENT SYSTEM"
        );

        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        JLabel subtitle = new JLabel(
            "Course - Venue - Lecturer Scheduling"
        );

        subtitle.setForeground(Color.LIGHT_GRAY);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));

        JPanel heading = new JPanel(new GridLayout(2, 1));
        heading.setOpaque(false);
        heading.add(title);
        heading.add(subtitle);

        header.add(heading, BorderLayout.WEST);

        JLabel date = new JLabel("300 LEVEL");
        date.setForeground(Color.WHITE);
        date.setFont(new Font("Arial", Font.BOLD, 15));

        header.add(date, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();

        tabs.addTab("Dashboard", createDashboard());
        tabs.addTab("Timetable", createTimetable());
        tabs.addTab("Management", createManagement());

        add(tabs, BorderLayout.CENTER);

        JLabel footer = new JLabel(
            "BU Timetable System | Java Desktop Application"
        );

        footer.setHorizontalAlignment(SwingConstants.CENTER);
        footer.setBorder(
            BorderFactory.createEmptyBorder(10, 5, 10, 5)
        );

        add(footer, BorderLayout.SOUTH);
    }

    private JPanel createDashboard() {

        JPanel panel = new JPanel(new BorderLayout(15, 20));
        panel.setBackground(background);
        panel.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        JLabel welcome = new JLabel(
            "Welcome to the Timetable Dashboard"
        );

        welcome.setFont(new Font("Arial", Font.BOLD, 23));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.add(welcome, BorderLayout.NORTH);

        JLabel description = new JLabel(
            "Manage courses, lecturers, venues and weekly schedules."
        );

        description.setBorder(
            BorderFactory.createEmptyBorder(8, 0, 0, 0)
        );

        top.add(description, BorderLayout.CENTER);
        panel.add(top, BorderLayout.NORTH);

        JPanel cards = new JPanel(new GridLayout(1, 4, 15, 15));
        cards.setOpaque(false);

        totalLabel = new JLabel("0");
        courseLabel = new JLabel("0");
        lecturerLabel = new JLabel("0");
        venueLabel = new JLabel("0");

        cards.add(createCard("TOTAL SCHEDULES", totalLabel));
        cards.add(createCard("COURSES", courseLabel));
        cards.add(createCard("LECTURERS", lecturerLabel));
        cards.add(createCard("VENUES", venueLabel));

        panel.add(cards, BorderLayout.CENTER);

        JButton openButton = new JButton("Open Timetable");
        styleButton(openButton);

        openButton.addActionListener(e ->
            JOptionPane.showMessageDialog(
                this,
                "Select the Timetable tab to view all schedules."
            )
        );

        JPanel bottom = new JPanel();
        bottom.setOpaque(false);
        bottom.add(openButton);

        panel.add(bottom, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createCard(String name, JLabel number) {

        JPanel card = new JPanel(new GridLayout(2, 1, 5, 5));
        card.setBackground(Color.WHITE);

        card.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(220, 225, 235)
                ),
                BorderFactory.createEmptyBorder(20, 15, 20, 15)
            )
        );

        JLabel label = new JLabel(name);
        label.setFont(new Font("Arial", Font.BOLD, 12));
        label.setForeground(Color.GRAY);

        number.setFont(new Font("Arial", Font.BOLD, 30));
        number.setForeground(lightBlue);

        card.add(label);
        card.add(number);

        return card;
    }

    private JPanel createTimetable() {

        JPanel panel = new JPanel(new BorderLayout(10, 15));
        panel.setBackground(background);
        panel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JPanel searchPanel = new JPanel(new BorderLayout(10, 5));
        searchPanel.setOpaque(false);

        searchField = new JTextField();
        searchField.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton searchButton = new JButton("Search");
        JButton resetButton = new JButton("Show All");

        styleButton(searchButton);
        styleButton(resetButton);

        JPanel searchButtons = new JPanel(new FlowLayout());
        searchButtons.setOpaque(false);
        searchButtons.add(searchButton);
        searchButtons.add(resetButton);

        searchPanel.add(
            new JLabel("Search by course, lecturer, venue or day:"),
            BorderLayout.WEST
        );

        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(searchButtons, BorderLayout.EAST);

        searchButton.addActionListener(e -> search());
        resetButton.addActionListener(e -> resetSearch());
        searchField.addActionListener(e -> search());

        panel.add(searchPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttons.setOpaque(false);

        JButton add = new JButton("Add Schedule");
        JButton edit = new JButton("Edit Schedule");
        JButton delete = new JButton("Delete Schedule");
        JButton excel = new JButton("Export Excel");
        JButton pdf = new JButton("Print / PDF");

        styleButton(add);
        styleButton(edit);
        styleButton(delete);
        styleButton(excel);
        styleButton(pdf);

        buttons.add(add);
        buttons.add(edit);
        buttons.add(delete);
        buttons.add(excel);
        buttons.add(pdf);

        add.addActionListener(e -> addSchedule());
        edit.addActionListener(e -> editSchedule());
        delete.addActionListener(e -> deleteSchedule());
        excel.addActionListener(e -> exportExcel());
        pdf.addActionListener(e -> printPDF());

        panel.add(buttons, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createManagement() {

        JPanel panel = new JPanel(new GridLayout(2, 2, 20, 20));
        panel.setBackground(background);
        panel.setBorder(
            BorderFactory.createEmptyBorder(35, 35, 35, 35)
        );

        JButton courses = new JButton("VIEW COURSES");
        JButton lecturers = new JButton("VIEW LECTURERS");
        JButton venues = new JButton("VIEW VENUES");
        JButton days = new JButton("VIEW WEEKLY SCHEDULE");

        styleButton(courses);
        styleButton(lecturers);
        styleButton(venues);
        styleButton(days);

        courses.addActionListener(e ->
            showUniqueValues(1, "Courses")
        );

        lecturers.addActionListener(e ->
            showUniqueValues(4, "Lecturers")
        );

        venues.addActionListener(e ->
            showUniqueValues(5, "Venues")
        );

        days.addActionListener(e ->
            showUniqueValues(0, "Scheduled Days")
        );

        panel.add(courses);
        panel.add(lecturers);
        panel.add(venues);
        panel.add(days);

        return panel;
    }

    private void styleButton(JButton button) {

        button.setBackground(lightBlue);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 12));

        button.setBorder(
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        );

        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void loadBUData() {

        addRow("Monday", "IFT307",
            "Ethics Issues / Professional Issues in IT",
            "IT Group A", "FALUYI Boluwatife",
            "New Horizon ICT Centre RM1", "16:00", "18:00");

        addRow("Tuesday", "IFT307",
            "Ethics Issues / Professional Issues in IT",
            "IT Group B", "FALUYI Boluwatife",
            "New Horizon ICT Centre RM1", "16:00", "18:00");

        addRow("Wednesday", "CSC309",
            "Artificial Intelligence",
            "IT Group A", "ATANSUYI Nathaniel",
            "New Horizon RM4", "14:00", "16:00");

        addRow("Thursday", "BU-GST317",
            "Fundamentals of Christian Faith",
            "IT Group A", "Oyinloye Muyiwa",
            "Not specified", "10:00", "11:00");

        addRow("Monday", "ITGY315/BU-IFT315",
            "Penetration Testing and Ethical Hacking",
            "IT Group A", "OGU Emmanuel",
            "New Horizon ICT Centre RM2", "14:00", "16:00");

        addRow("Tuesday", "ITGY315/BU-IFT315",
            "Penetration Testing and Ethical Hacking",
            "IT Group A", "OGU Emmanuel",
            "New Horizon ICT Centre RM2", "14:00", "15:00");

        addRow("Wednesday", "CSC309",
            "Artificial Intelligence",
            "IT Group B", "ATANSUYI Nathaniel",
            "New Horizon RM4", "16:00", "18:00");

        addRow("Thursday", "BU-GST317",
            "Fundamentals of Christian Faith",
            "IT Group B", "Adeoti Fatai",
            "Not specified", "16:00", "18:00");

        addRow("Tuesday", "ITGY315/BU-IFT315",
            "Penetration Testing and Ethical Hacking",
            "IT Group B", "OGU Emmanuel",
            "New Horizon ICT Centre RM2", "09:00", "10:00");

        addRow("Wednesday", "IFT301",
            "Web Application Development",
            "IT Group A", "IDOWU Samuel",
            "New Horizon ICT Centre RM2", "07:00", "09:00");

        addRow("Thursday", "ITGY321/IFT321",
            "Mobile Application Development",
            "IT Group A", "IDOWU Samuel",
            "New Horizon ICT Centre RM3", "07:00", "09:00");

        addRow("Monday", "ITGY315/BU-IFT315",
            "Penetration Testing and Ethical Hacking",
            "IT Group B", "OGU Emmanuel",
            "New Horizon ICT Centre RM2", "14:00", "16:00");

        addRow("Tuesday", "BU-IFT324/ITGY323",
            "Database Design and Programming",
            "IT Group A & B", "IZANG Aaron",
            "CIT", "11:00", "13:00");

        addRow("Wednesday", "IFT301",
            "Web Application Development",
            "IT Group B", "IDOWU Samuel",
            "New Horizon ICT Centre RM2", "14:00", "16:00");

        addRow("Thursday", "ITGY321/IFT321",
            "Mobile Application Development",
            "IT Group B", "IDOWU Samuel",
            "New Horizon ICT Centre RM3", "09:00", "11:00");

        addRow("Monday", "BU-GST317",
            "Fundamentals of Christian Faith",
            "IT Group A", "Oyinloye Muyiwa",
            "Not specified", "11:00", "13:00");

        addRow("Tuesday", "BU-GST317",
            "Fundamentals of Christian Faith",
            "IT Group B", "Adeoti Fatai",
            "Not specified", "10:00", "11:00");

        addRow("Wednesday", "MACHINE LEARNING",
            "Machine Learning",
            "Group B", "Not specified",
            "Any Studio", "11:00", "13:00");

        addRow("Thursday", "ICT305",
            "Data Communication",
            "IT Group A", "Ajaegbu Chigozie / Adediran Seyi",
            "New Horizon ICT Centre RM3", "11:00", "13:00");

        addRow("Tuesday", "MACHINE LEARNING",
            "Machine Learning",
            "Group A", "Not specified",
            "New Horizon Any Studio", "16:00", "18:00");

        addRow("Thursday", "ICT305",
            "Data Communication",
            "IT Group B", "Ajaegbu Chigozie / Adediran Seyi",
            "New Horizon ICT Centre RM3", "14:00", "16:00");
    }

    private void addRow(String day, String code, String title,
                        String group, String lecturer, String venue,
                        String start, String end) {

        model.addRow(new Object[] {
            day, code, title, group,
            lecturer, venue, start, end
        });
    }

    private void addSchedule() {

        JTextField[] fields = new JTextField[8];

        String[] labels = {
            "Day (Monday-Friday)",
            "Course Code",
            "Course Title",
            "Group",
            "Lecturer",
            "Venue",
            "Start Time (24-hour, e.g. 09:00)",
            "End Time (24-hour, e.g. 11:00)"
        };

        JPanel form = new JPanel(new GridLayout(8, 2, 8, 8));

        for (int i = 0; i < 8; i++) {
            fields[i] = new JTextField();
            form.add(new JLabel(labels[i]));
            form.add(fields[i]);
        }

        int result = JOptionPane.showConfirmDialog(
            this, form, "Add New Timetable Entry",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) return;

        String[] values = new String[8];

        for (int i = 0; i < 8; i++) {
            values[i] = fields[i].getText().trim();

            if (values[i].isEmpty()) {
                JOptionPane.showMessageDialog(
                    this, "Please complete every field."
                );
                return;
            }
        }

        if (!validDay(values[0])) {
            JOptionPane.showMessageDialog(
                this, "Enter a valid weekday."
            );
            return;
        }

        if (!validTime(values[6], values[7])) {
            JOptionPane.showMessageDialog(
                this, "Enter valid 24-hour times."
            );
            return;
        }

        if (hasConflict(values, -1)) {
            JOptionPane.showMessageDialog(
                this,
                "CONFLICT DETECTED!\n"
                + "The lecturer, venue or course is already scheduled "
                + "at that time."
            );
            return;
        }

        model.addRow(values);
        saveData();
        updateStatistics();

        JOptionPane.showMessageDialog(
            this, "Schedule added successfully!"
        );
    }

    private void editSchedule() {

        int selected = table.getSelectedRow();

        if (selected == -1) {
            JOptionPane.showMessageDialog(
                this, "Select a timetable entry first."
            );
            return;
        }

        int row = table.convertRowIndexToModel(selected);

        JTextField[] fields = new JTextField[8];

        JPanel form = new JPanel(new GridLayout(8, 2, 8, 8));

        for (int i = 0; i < 8; i++) {

            fields[i] = new JTextField(
                model.getValueAt(row, i).toString()
            );

            form.add(new JLabel(columns[i]));
            form.add(fields[i]);
        }

        int result = JOptionPane.showConfirmDialog(
            this, form, "Edit Timetable Entry",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) return;

        String[] values = new String[8];

        for (int i = 0; i < 8; i++) {
            values[i] = fields[i].getText().trim();

            if (values[i].isEmpty()) {
                JOptionPane.showMessageDialog(
                    this, "All fields are required."
                );
                return;
            }
        }

        if (!validDay(values[0]) ||
            !validTime(values[6], values[7])) {

            JOptionPane.showMessageDialog(
                this, "Check the day and time format."
            );
            return;
        }

        if (hasConflict(values, row)) {
            JOptionPane.showMessageDialog(
                this, "This edit creates a timetable conflict."
            );
            return;
        }

        for (int i = 0; i < 8; i++) {
            model.setValueAt(values[i], row, i);
        }

        saveData();
        updateStatistics();

        JOptionPane.showMessageDialog(
            this, "Timetable updated successfully!"
        );
    }

    private void deleteSchedule() {

        int selected = table.getSelectedRow();

        if (selected == -1) {
            JOptionPane.showMessageDialog(
                this, "Select an entry to delete."
            );
            return;
        }

        int row = table.convertRowIndexToModel(selected);

        int answer = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this entry?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (answer == JOptionPane.YES_OPTION) {
            model.removeRow(row);
            saveData();
            updateStatistics();
        }
    }

    private boolean hasConflict(String[] values, int ignoredRow) {

        String day = values[0];
        String code = values[1];
        String group = values[3];
        String lecturer = values[4];
        String venue = values[5];

        int start = toMinutes(values[6]);
        int end = toMinutes(values[7]);

        for (int i = 0; i < model.getRowCount(); i++) {

            if (i == ignoredRow) continue;

            String oldDay = model.getValueAt(i, 0).toString();
            String oldCode = model.getValueAt(i, 1).toString();
            String oldGroup = model.getValueAt(i, 3).toString();
            String oldLecturer = model.getValueAt(i, 4).toString();
            String oldVenue = model.getValueAt(i, 5).toString();

            int oldStart = toMinutes(
                model.getValueAt(i, 6).toString()
            );

            int oldEnd = toMinutes(
                model.getValueAt(i, 7).toString()
            );

            boolean sameDay = day.equalsIgnoreCase(oldDay);
            boolean overlap = start < oldEnd && end > oldStart;

            if (sameDay && overlap) {

                if (lecturer.equalsIgnoreCase(oldLecturer)
                    && !lecturer.equalsIgnoreCase("Not specified")) {
                    return true;
                }

                if (venue.equalsIgnoreCase(oldVenue)
                    && !venue.equalsIgnoreCase("Not specified")) {
                    return true;
                }

                if (code.equalsIgnoreCase(oldCode)
                    && group.equalsIgnoreCase(oldGroup)) {
                    return true;
                }
            }
        }

        return false;
    }

    private int toMinutes(String time) {

        String[] parts = time.split(":");

        return Integer.parseInt(parts[0]) * 60
             + Integer.parseInt(parts[1]);
    }

    private boolean validTime(String start, String end) {

        try {

            if (!start.matches("\\d{2}:\\d{2}") ||
                !end.matches("\\d{2}:\\d{2}")) {
                return false;
            }

            int s = toMinutes(start);
            int e = toMinutes(end);

            return s >= 0 && s < 1440
                && e > s && e <= 1440;

        } catch (Exception ex) {
            return false;
        }
    }

    private boolean validDay(String day) {

        String[] days = {
            "Monday", "Tuesday", "Wednesday",
            "Thursday", "Friday"
        };

        for (String d : days) {
            if (d.equalsIgnoreCase(day)) return true;
        }

        return false;
    }

    private void search() {

        String keyword = searchField.getText()
            .trim().toLowerCase();

        TableRowSorter<DefaultTableModel> sorter =
            new TableRowSorter<>(model);

        table.setRowSorter(sorter);

        if (keyword.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(
                RowFilter.regexFilter(
                    "(?i)" + java.util.regex.Pattern.quote(keyword)
                )
            );
        }
    }

    private void resetSearch() {

        searchField.setText("");

        TableRowSorter<DefaultTableModel> sorter =
            new TableRowSorter<>(model);

        table.setRowSorter(sorter);
    }

    private void showUniqueValues(int column, String title) {

        Set<String> values = new TreeSet<>(
            String.CASE_INSENSITIVE_ORDER
        );

        for (int i = 0; i < model.getRowCount(); i++) {
            values.add(model.getValueAt(i, column).toString());
        }

        StringBuilder result = new StringBuilder();

        for (String value : values) {
            result.append("• ").append(value).append("\n");
        }

        JTextArea area = new JTextArea(result.toString());
        area.setEditable(false);
        area.setFont(new Font("Arial", Font.PLAIN, 14));

        JOptionPane.showMessageDialog(
            this,
            new JScrollPane(area),
            title,
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void updateStatistics() {

        Set<String> courses = new HashSet<>();
        Set<String> lecturers = new HashSet<>();
        Set<String> venues = new HashSet<>();

        for (int i = 0; i < model.getRowCount(); i++) {

            courses.add(model.getValueAt(i, 1).toString());
            lecturers.add(model.getValueAt(i, 4).toString());
            venues.add(model.getValueAt(i, 5).toString());
        }

        lecturers.remove("Not specified");

        totalLabel.setText(
            String.valueOf(model.getRowCount())
        );

        courseLabel.setText(
            String.valueOf(courses.size())
        );

        lecturerLabel.setText(
            String.valueOf(lecturers.size())
        );

        venueLabel.setText(
            String.valueOf(venues.size())
        );
    }

    private void saveData() {

        try (BufferedWriter writer = new BufferedWriter(
            new FileWriter(DATA_FILE))) {

            for (int r = 0; r < model.getRowCount(); r++) {

                for (int c = 0; c < 8; c++) {

                    String value =
                        model.getValueAt(r, c).toString();

                    String encoded =
                        Base64.getEncoder().encodeToString(
                            value.getBytes(StandardCharsets.UTF_8)
                        );

                    writer.write(encoded);

                    if (c < 7) writer.write(",");
                }

                writer.newLine();
            }

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                this, "Could not save data: " + e.getMessage()
            );
        }
    }

    private void loadData() {

        File file = new File(DATA_FILE);

        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(
            new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",", -1);

                if (parts.length != 8) continue;

                String[] values = new String[8];

                for (int i = 0; i < 8; i++) {

                    values[i] = new String(
                        Base64.getDecoder().decode(parts[i]),
                        StandardCharsets.UTF_8
                    );
                }

                model.addRow(values);
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this, "Could not load saved timetable data."
            );
        }
    }

    private void exportExcel() {

        JFileChooser chooser = new JFileChooser();

        chooser.setSelectedFile(
            new File("BU_Timetable_Export.csv")
        );

        if (chooser.showSaveDialog(this) !=
            JFileChooser.APPROVE_OPTION) return;

        File file = chooser.getSelectedFile();

        if (!file.getName().toLowerCase().endsWith(".csv")) {
            file = new File(file.getAbsolutePath() + ".csv");
        }

        try (PrintWriter writer = new PrintWriter(
            new OutputStreamWriter(
                new FileOutputStream(file),
                StandardCharsets.UTF_8
            ))) {

            writer.write('\uFEFF');

            for (int c = 0; c < 8; c++) {
                writer.print(csvValue(columns[c]));
                if (c < 7) writer.print(",");
            }

            writer.println();

            for (int r = 0; r < model.getRowCount(); r++) {

                for (int c = 0; c < 8; c++) {

                    writer.print(csvValue(
                        model.getValueAt(r, c).toString()
                    ));

                    if (c < 7) writer.print(",");
                }

                writer.println();
            }

            JOptionPane.showMessageDialog(
                this,
                "Excel-compatible CSV exported successfully!"
            );

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                this, "Export failed: " + e.getMessage()
            );
        }
    }

    private String csvValue(String value) {

        return "\"" + value.replace("\"", "\"\"") + "\"";
    }

    private void printPDF() {

        try {

            boolean complete = table.print(
                JTable.PrintMode.FIT_WIDTH,
                new MessageFormat("BU TIMETABLE SCHEDULE"),
                new MessageFormat("Page {0}")
            );

            if (complete) {
                JOptionPane.showMessageDialog(
                    this, "Printing completed."
                );
            }

        } catch (PrinterException e) {

            JOptionPane.showMessageDialog(
                this, "Printing failed: " + e.getMessage()
            );
        }
    }

    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(
                UIManager.getSystemLookAndFeelClassName()
            );
        } catch (Exception e) {
            System.out.println("Default appearance loaded.");
        }

        SwingUtilities.invokeLater(() -> {

            BUAdvancedTimetable app =
                new BUAdvancedTimetable();

            app.setVisible(true);
        });
    }
}
