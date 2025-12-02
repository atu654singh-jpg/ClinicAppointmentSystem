import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
public class ClinicAppointmentSystem extends JFrame {
    private JTextField nameField, ageField;
    private JComboBox doctorBox, timeBox;
    private JList appointmentList;
    private DefaultListModel appointmentModel;
    private JSpinner dateSpinner;
public ClinicAppointmentSystem(){
    setTitle("Clinic Appointment System");
    setSize(600, 500);
    setLayout(null);
    getContentPane().setBackground(new Color(245, 255, 250));
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    JLabel heading = new JLabel("Book a Doctor's Appointment");
    heading.setFont(new Font("Verdana",Font.BOLD, 20));
    heading.setBounds(120, 20, 400, 30);
    add(heading);
    JLabel nameLabel = new JLabel("Patient Name:");
    nameLabel.setBounds(50, 80, 120, 25);
    add(nameLabel);
    nameField = new JTextField();
    nameField.setBounds(180, 80, 200, 25);
    add(nameField);
    JLabel ageLabel = new JLabel("Age:");
    ageLabel.setBounds(50, 120, 100, 50);
    add(ageLabel);
    ageField = new JTextField();
    ageField.setBounds(180, 120, 50, 25);
    add(ageField);
    JLabel doctorLabel = new JLabel("Doctor:");
    doctorLabel.setBounds(50, 160, 100, 25);
    add(doctorLabel);
    String[] doctors = {"Dr. Atul - Dentist", "Dr. Pooja - Cardiologist", "Dr. Rathore - Pediatrician"};
    doctorBox = new JComboBox(doctors);
    doctorBox.setBounds(180, 160, 200, 25);
    add(doctorBox);
    JLabel dateLabel = new JLabel("Date");
    dateLabel.setBounds(50, 200, 100, 25);
    add(dateLabel);
    dateSpinner = new JSpinner(new SpinnerDateModel());
    dateSpinner.setEditor(new JSpinner.DateEditor(dateSpinner, "dd/MM/yyyy"));
    dateSpinner.setBounds(180, 200, 120, 25);
    add(dateSpinner);
    JLabel timeLabel = new JLabel("Time:");
    timeLabel.setBounds(50, 240, 100, 25);
    add(timeLabel);
    String[] times = {"10:00 AM", "11:30 AM", "2:00 PM", "4:00 PM"};
    timeBox = new JComboBox(times);
    timeBox.setBounds(180, 240, 120, 25);
    add(timeBox);
    JButton bookBtn = new JButton(" Book Appointment");
    bookBtn.setBounds(180, 290, 200, 35);
    bookBtn.setForeground(Color.BLACK);
    add(bookBtn);
    appointmentModel = new DefaultListModel();
    appointmentList = new JList(appointmentModel);
    JScrollPane scrollPane = new JScrollPane(appointmentList);
    scrollPane.setBounds(50, 340, 480, 100);
    add(scrollPane);
    bookBtn.addActionListener(e ->{
     String patient = nameField.getText();
     String age = ageField.getText();
     String doctor = doctorBox.getSelectedItem().toString();
     Date date = (Date) dateSpinner.getValue();
     String time = timeBox.getSelectedItem().toString();
     if (patient.isEmpty() || age.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill in all fields!");
        return;
     };
     String appointment = " " + patient + " ("+ age +" yrs) with" + doctor + "on" + new java.text.SimpleDateFormat("dd/MM/yyyy").format(date) + " at " + time;
     appointmentModel.addElement(appointment);
     JOptionPane.showMessageDialog(this, "Appointment Booked Successfully!");
     nameField.setText("");
     ageField.setText("");
    });
    setVisible(true);
}
public static void main(String[]args) {
    new ClinicAppointmentSystem();
}
}