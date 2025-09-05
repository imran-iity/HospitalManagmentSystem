import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class HospitalGUI extends JFrame {
    private HospitalManager manager;
    private JTable table;
    private DefaultTableModel model;
    private JComboBox<String> entityBox;

    public HospitalGUI() {
        manager = new HospitalManager();
        setTitle("Hospital Management System");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top Panel
        JPanel top = new JPanel();
        entityBox = new JComboBox<>(new String[]{"Patients", "Doctors", "Appointments"});
        JButton loadBtn = new JButton("Load");
        top.add(new JLabel("Select Entity: "));
        top.add(entityBox);
        top.add(loadBtn);
        add(top, BorderLayout.NORTH);

        // Table
        model = new DefaultTableModel();
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Buttons
        JPanel bottom = new JPanel();
        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");
        bottom.add(addBtn);
        bottom.add(updateBtn);
        bottom.add(deleteBtn);
        add(bottom, BorderLayout.SOUTH);

        // Event Listeners
        loadBtn.addActionListener(e -> loadData());
        addBtn.addActionListener(e -> addRecord());
        updateBtn.addActionListener(e -> updateRecord());
        deleteBtn.addActionListener(e -> deleteRecord());

        setVisible(true);
    }

    private void loadData() {
        model.setRowCount(0);
        model.setColumnCount(0);
        String choice = (String) entityBox.getSelectedItem();
        if ("Patients".equals(choice)) {
            model.setColumnIdentifiers(new String[]{"ID", "Name", "Age"});
            for (Patient p : manager.getPatients())
                model.addRow(new Object[]{p.getId(), p.getName(), p.getAge()});
        } else if ("Doctors".equals(choice)) {
            model.setColumnIdentifiers(new String[]{"ID", "Name", "Specialization"});
            for (Doctor d : manager.getDoctors())
                model.addRow(new Object[]{d.getId(), d.getName(), d.getSpecialization()});
        } else {
            model.setColumnIdentifiers(new String[]{"ID", "Patient", "Doctor", "Date"});
            for (Appointment a : manager.getAppointments())
                model.addRow(new Object[]{a.getId(), a.getPatient().getName(), a.getDoctor().getName(), a.getDate()});
        }
    }

    private void addRecord() {
        String choice = (String) entityBox.getSelectedItem();
        if ("Patients".equals(choice)) {
            String name = JOptionPane.showInputDialog("Enter Patient Name:");
            int age = Integer.parseInt(JOptionPane.showInputDialog("Enter Age:"));
            int id = manager.getPatients().size() + 1;
            manager.addPatient(new Patient(id, name, age));
        } else if ("Doctors".equals(choice)) {
            String name = JOptionPane.showInputDialog("Enter Doctor Name:");
            String spec = JOptionPane.showInputDialog("Enter Specialization:");
            int id = manager.getDoctors().size() + 1;
            manager.addDoctor(new Doctor(id, name, spec));
        } else {
            if (manager.getPatients().isEmpty() || manager.getDoctors().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Add at least 1 Patient & 1 Doctor first!");
                return;
            }
            String date = JOptionPane.showInputDialog("Enter Appointment Date:");
            int id = manager.getAppointments().size() + 1;
            Patient p = manager.getPatients().get(0); // pick first for simplicity
            Doctor d = manager.getDoctors().get(0);
            manager.addAppointment(new Appointment(id, p, d, date));
        }
        loadData();
    }

    private void updateRecord() {
        int row = table.getSelectedRow();
        if (row == -1) return;
        String choice = (String) entityBox.getSelectedItem();
        if ("Patients".equals(choice)) {
            int id = (int) model.getValueAt(row, 0);
            String name = JOptionPane.showInputDialog("New Name:");
            int age = Integer.parseInt(JOptionPane.showInputDialog("New Age:"));
            manager.updatePatient(id, name, age);
        } else if ("Doctors".equals(choice)) {
            int id = (int) model.getValueAt(row, 0);
            String name = JOptionPane.showInputDialog("New Name:");
            String spec = JOptionPane.showInputDialog("New Specialization:");
            manager.updateDoctor(id, name, spec);
        } else {
            int id = (int) model.getValueAt(row, 0);
            String date = JOptionPane.showInputDialog("New Date:");
            manager.updateAppointment(id, date);
        }
        loadData();
    }

    private void deleteRecord() {
        int row = table.getSelectedRow();
        if (row == -1) return;
        String choice = (String) entityBox.getSelectedItem();
        int id = (int) model.getValueAt(row, 0);
        if ("Patients".equals(choice)) manager.deletePatient(id);
        else if ("Doctors".equals(choice)) manager.deleteDoctor(id);
        else manager.deleteAppointment(id);
        loadData();
    }

    public static void main(String[] args) {
        new HospitalGUI();
    }
}
