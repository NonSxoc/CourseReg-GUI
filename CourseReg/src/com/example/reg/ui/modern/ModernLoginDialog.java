package com.example.reg.ui.modern;

import com.example.reg.model.User;
import com.example.reg.repository.StudentRepository;
import com.example.reg.service.AuthService;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URL;
import java.util.Optional;

public class ModernLoginDialog extends JDialog {

    private final AuthService auth;
    private final StudentRepository studentRepo;
    private boolean ok = false;

    static class BackgroundPanel extends JPanel {
        private final Image img;
        BackgroundPanel(String resourcePath) {
            URL url = getClass().getResource(resourcePath);
            this.img = (url != null) ? new ImageIcon(url).getImage() : null;
        }
        @Override protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (img != null) g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
        }
    }

    public ModernLoginDialog(Window owner, AuthService auth, StudentRepository studentRepo) {
        super(owner, "LOGIN", ModalityType.APPLICATION_MODAL);
        this.auth = auth;
        this.studentRepo = studentRepo;

        JTextField u = new JTextField(20);
        JPasswordField pw = new JPasswordField(20);
        JCheckBox remember = new JCheckBox("Remember Me");
        JButton login = new JButton("Login");
        JButton register = new JButton("Register now");
        JLabel forgot = new JLabel("Forgot your password?");
        forgot.setForeground(new Color(0x1a73e8));
        forgot.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        form.setBorder(new EmptyBorder(16, 20, 16, 20));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 12, 8, 12);
        g.anchor = GridBagConstraints.WEST;

        g.gridx = 0; g.gridy = 0; g.gridwidth = 1;
        g.fill = GridBagConstraints.NONE; g.weightx = 0;
        form.add(new JLabel("Username"), g);

        g.gridx = 1; g.fill = GridBagConstraints.HORIZONTAL; g.weightx = 1.0;
        form.add(u, g);

        g.gridx = 0; g.gridy++; g.fill = GridBagConstraints.NONE; g.weightx = 0;
        form.add(new JLabel("Password"), g);

        g.gridx = 1; g.fill = GridBagConstraints.HORIZONTAL; g.weightx = 1.0;
        form.add(pw, g);

        g.gridy++; g.gridx = 0; g.fill = GridBagConstraints.NONE; g.anchor = GridBagConstraints.WEST; g.weightx = 0;
        form.add(remember, g);

        g.gridx = 1; g.anchor = GridBagConstraints.EAST;
        form.add(forgot, g);

        g.gridy++; g.gridx = 0; g.gridwidth = 2; g.anchor = GridBagConstraints.CENTER;
        g.fill = GridBagConstraints.NONE; g.weightx = 0;
        form.add(login, g);

        g.gridy++; g.gridwidth = 2; g.fill = GridBagConstraints.HORIZONTAL; g.weightx = 1.0;
        form.add(new JSeparator(), g);

        JPanel bottom = new JPanel(new GridBagLayout());
        bottom.setOpaque(false);
        GridBagConstraints b = new GridBagConstraints();
        b.insets = new Insets(0, 0, 0, 8);
        bottom.add(new JLabel("Don't have an account?"), b);
        b.insets = new Insets(0, 0, 0, 0);
        bottom.add(register, b);

        g.gridy++; g.gridwidth = 2; g.fill = GridBagConstraints.NONE; g.anchor = GridBagConstraints.CENTER;
        form.add(bottom, g);

        JPanel card = new JPanel(new GridBagLayout());
        card.setOpaque(true);
        card.setBackground(new Color(255, 255, 255, 210));
        card.add(form);
        card.setOpaque(false);
        
        setContentPane(card);
        pack();
        setLocationRelativeTo(owner);

        BackgroundPanel bg = new BackgroundPanel("/images/schooll.jpg");
        bg.setLayout(new GridBagLayout());
        bg.add(card);
        setContentPane(bg);
        pack();
        setLocationRelativeTo(owner);


        getRootPane().registerKeyboardAction(e -> dispose(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW);

       login.addActionListener(e -> {
    var hit = auth.login(u.getText().trim(), new String(pw.getPassword()));
    if (hit.isPresent()) {
        var uu = hit.get();
        studentRepo.switchCurrentStudent(uu.getStudentId(), uu.getFullName());
       
        ok = true;
        dispose();
    } else {
        JOptionPane.showMessageDialog(this, "Invalid credentials");
    }
   });
        register.addActionListener(e -> new ModernSignUpDialog(this, auth).setVisible(true));
        forgot.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                new ModernForgotDialog(ModernLoginDialog.this, auth).setVisible(true);
            }
        });
    }

    public boolean isSucceeded() { return ok; }
}



        


