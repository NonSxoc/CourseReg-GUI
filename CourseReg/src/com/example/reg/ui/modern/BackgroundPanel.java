package com.example.reg.ui.modern;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.net.URL;

public class BackgroundPanel extends JPanel {
    private final Image bg;

    public BackgroundPanel() {
        
        URL url = getClass().getResource("/images/bg.jpg");
        bg = (url != null) ? new ImageIcon(url).getImage() : null;

        setOpaque(false);
        setLayout(new GridBagLayout());
        setBorder(new EmptyBorder(16,16,16,16));
    }

    @Override protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (bg != null) g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
    }
}

