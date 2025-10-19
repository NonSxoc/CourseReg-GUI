package com.example.reg.ui.modern;

import com.example.reg.service.AuthService;

import javax.swing.*;
import java.awt.*;

public class ModernSignUpDialog extends JDialog {
    private final AuthService auth;

    private final JTextField tfUser = new JTextField(16);
    private final JTextField tfFull = new JTextField(16);
    private final JTextField tfSid  = new JTextField(16);
    private final JPasswordField pfPass = new JPasswordField(16);
    private final JPasswordField pfConf = new JPasswordField(16);

    public ModernSignUpDialog(Window owner, AuthService auth) {
        super(owner, "Create account", ModalityType.APPLICATION_MODAL);
        this.auth = auth;

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        buildUI();
        pack();
        setLocationRelativeTo(owner);
        setResizable(false);
    }

    private void buildUI() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBorder(BorderFactory.createEmptyBorder(16,18,16,18));
        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(6,8,6,8);
        gc.anchor = GridBagConstraints.WEST;

        int r = 0;
        gc.gridx=0; gc.gridy=r; p.add(new JLabel("Username"), gc);
        gc.gridx=1; p.add(tfUser, gc); r++;

        gc.gridx=0; gc.gridy=r; p.add(new JLabel("Full name"), gc);
        gc.gridx=1; p.add(tfFull, gc); r++;

        gc.gridx=0; gc.gridy=r; p.add(new JLabel("Student ID"), gc);
        gc.gridx=1; p.add(tfSid, gc); r++;

        gc.gridx=0; gc.gridy=r; p.add(new JLabel("Password"), gc);
        gc.gridx=1; p.add(pfPass, gc); r++;

        gc.gridx=0; gc.gridy=r; p.add(new JLabel("Confirm Password"), gc);
        gc.gridx=1; p.add(pfConf, gc); r++;

        JButton btn = new JButton("Register");
        btn.addActionListener(e -> onRegister());
        getRootPane().setDefaultButton(btn); // Enter = กดสมัคร

        gc.gridx=0; gc.gridy=r; gc.gridwidth=2; gc.anchor = GridBagConstraints.EAST;
        p.add(btn, gc);

        setContentPane(p);
    }

    private void onRegister() {
        String u   = tfUser.getText().trim();
        String fn  = tfFull.getText().trim();
        String sid = tfSid.getText().trim();
        String pw  = new String(pfPass.getPassword());
        String cf  = new String(pfConf.getPassword());

        if (u.isEmpty() || fn.isEmpty() || sid.isEmpty() || pw.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields"); return;
        }
        if (!pw.equals(cf)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match"); return;
        }
        try {
            auth.register(u, pw, fn, sid);
            JOptionPane.showMessageDialog(this, "Account created. Please login.");
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Cannot register", JOptionPane.ERROR_MESSAGE);
        }
    }
}
