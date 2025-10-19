package com.example.reg.ui.panel;

import com.example.reg.model.Course;
import com.example.reg.service.RegistrationService;
import com.example.reg.ui.tm.CourseTableModel;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.regex.Pattern;

public class CatalogPanel extends JPanel {
    private final RegistrationService service;
    private final Runnable onCourseAdded; // callback to refresh other views

    private final CourseTableModel model = new CourseTableModel();
    private final JTable table = new JTable(model);
    private final JTextField searchField = new JTextField();

    public CatalogPanel(RegistrationService service, Runnable onCourseAdded) {
        this.service = service;
        this.onCourseAdded = onCourseAdded;
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));

        // top: search
        JPanel top = new JPanel(new BorderLayout(5, 5));
        top.add(new JLabel("Search (Code/Title):"), BorderLayout.WEST);
        top.add(searchField, BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);

        // center: table
        model.setData(service.getCatalog());
        JScrollPane sp = new JScrollPane(table);
        add(sp, BorderLayout.CENTER);

        // filter with TableRowSorter
        TableRowSorter<CourseTableModel> sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);
        searchField.getDocument().addDocumentListener(new DocumentListener() {
            private void filter() {
                String txt = searchField.getText().trim();
                if (txt.isEmpty()) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(txt)));
                }
            }
            @Override
            public void insertUpdate(DocumentEvent e) { filter(); }
            @Override
            public void removeUpdate(DocumentEvent e) { filter(); }
            @Override
            public void changedUpdate(DocumentEvent e) { filter(); }
        });

        // bottom: add button
        JButton addBtn = new JButton("Add Selected Course");
        addBtn.addActionListener(e -> onAdd());
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.add(addBtn);
        add(bottom, BorderLayout.SOUTH);
    }

    private void onAdd() {
        int viewRow = table.getSelectedRow();
        if (viewRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select a course.", "No selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int modelRow = table.convertRowIndexToModel(viewRow);
        Course c = model.getAt(modelRow);
        try {
            service.addCourse(c.getCode());
            JOptionPane.showMessageDialog(this, "Added: " + c.getCode());
            if (onCourseAdded != null) onCourseAdded.run();
        } catch (HeadlessException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Cannot add", JOptionPane.ERROR_MESSAGE);
        }
    }
}
        