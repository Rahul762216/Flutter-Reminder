package reminderapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalTime;
import java.util.Timer;
import java.util.TimerTask;

public class ReminderApp extends JFrame {
    private JComboBox<String> dayCombo;
    private JComboBox<String> activityCombo;
    private JSpinner timeSpinner;
    private JTextArea reminderLog;

    public ReminderApp() {
        setTitle("Daily Reminder App");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Days Dropdown
        String[] days = {"Monday","Tuesday","Wednesday","Thursday","Friday","Saturday","Sunday"};
        dayCombo = new JComboBox<>(days);

        // Activities Dropdown
        String[] activities = {
                "Wake up",
                "Go to gym",
                "Breakfast",
                "Meetings",
                "Lunch",
                "Quick nap",
                "Go to library",
                "Dinner",
                "Go to sleep"
        };
        activityCombo = new JComboBox<>(activities);

        // Time Selector
        SpinnerDateModel model = new SpinnerDateModel();
        timeSpinner = new JSpinner(model);
        JSpinner.DateEditor editor = new JSpinner.DateEditor(timeSpinner, "HH:mm");
        timeSpinner.setEditor(editor);

        JButton addButton = new JButton("Add Reminder");
        reminderLog = new JTextArea(10, 40);
        reminderLog.setEditable(false);

        add(new JLabel("Select Day:"));
        add(dayCombo);
        add(new JLabel("Select Time:"));
        add(timeSpinner);
        add(new JLabel("Select Activity:"));
        add(activityCombo);
        add(addButton);
        add(new JScrollPane(reminderLog));

        // Timer for checking reminders
        Timer timer = new Timer(true);

        addButton.addActionListener(e -> {
            String day = (String) dayCombo.getSelectedItem();
            String activity = (String) activityCombo.getSelectedItem();
            String time = editor.getFormat().format(timeSpinner.getValue());

            reminderLog.append("⏰ Reminder set: " + day + " " + time + " - " + activity + "\n");

            // Schedule the reminder
            timer.schedule(new TimerTask() {
                @Override
                public void run() {
                    LocalTime now = LocalTime.now();
                    String current = now.getHour() + ":" + (now.getMinute()<10?"0":"") + now.getMinute();
                    if (current.equals(time)) {
                        Toolkit.getDefaultToolkit().beep(); // Play sound
                        JOptionPane.showMessageDialog(null,
                                "Reminder: " + activity,
                                "Reminder Alert",
                                JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            }, 0, 60000); // Check every 1 min
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ReminderApp().setVisible(true);
        });
    }
}
