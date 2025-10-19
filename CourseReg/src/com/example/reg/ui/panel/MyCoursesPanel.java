package com.example.reg.ui.panel;

import com.example.reg.model.Course;
import com.example.reg.service.RegistrationService;
import com.example.reg.ui.tm.MyCoursesTableModel;

import javax.swing.*;
import java.awt.*;

public class MyCoursesPanel extends JPanel {
    private final RegistrationService service;
    private final MyCoursesTableModel model = new MyCoursesTableModel();
    private final JTable table = new JTable(model);
    private final JLabel totalCredits = new JLabel("Total: 0 credits");

    public MyCoursesPanel(RegistrationService service) {
        this.service = service;
        initUI();
        refreshData();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout());
        JButton removeBtn = new JButton("Remove Selected");
        removeBtn.addActionListener(e -> onRemove());
        bottom.add(totalCredits, BorderLayout.WEST);
        bottom.add(removeBtn, BorderLayout.EAST);
        add(bottom, BorderLayout.SOUTH);
    }

    private void onRemove() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a course.");
            return;
        }
        int modelRow = table.convertRowIndexToModel(row);
        Course c = model.getAt(modelRow);
        service.dropCourse(c.getCode());
        refreshData();
    }

    public void refreshData() {
        model.setData(service.getMyCourses());
        totalCredits.setText("Total: " + service.getMyTotalCredits() + " credits");
    }
}
