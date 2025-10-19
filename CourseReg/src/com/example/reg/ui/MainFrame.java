package com.example.reg.ui;

import com.example.reg.service.RegistrationService;
import com.example.reg.ui.panel.CatalogPanel;
import com.example.reg.ui.panel.MyCoursesPanel;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    public MainFrame(RegistrationService service) {
        super("Basic Course Registration");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        MyCoursesPanel myPanel = new MyCoursesPanel(service);
        CatalogPanel catalogPanel = new CatalogPanel(service, myPanel::refreshData);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Catalog", catalogPanel);
        tabs.addTab("My Courses", myPanel);

        add(tabs, BorderLayout.CENTER);
        setSize(900, 520);
        setLocationRelativeTo(null);
    }
}