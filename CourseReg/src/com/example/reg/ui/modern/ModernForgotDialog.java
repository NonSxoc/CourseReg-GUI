package com.example.reg.ui.modern;

import com.example.reg.service.AuthService;
import javax.swing.*;
import java.awt.*;

public class ModernForgotDialog extends JDialog {
    private final AuthService auth;

    private final JTextField tfUser = new JTextField(16);
    private final JPasswordField pfNew  = new JPasswordField(16);
    private final JPasswordField pfConf = new JPasswordField(16);

    public ModernForgotDialog(Window owner, AuthService auth) {
        super(owner, "Forgot password?", ModalityType.APPLICATION_MODAL);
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

        gc.gridx=0; gc.gridy=r; p.add(new JLabel("New password"), gc);
        gc.gridx=1; p.add(pfNew, gc); r++;

        gc.gridx=0; gc.gridy=r; p.add(new JLabel("Confirm password"), gc);
        gc.gridx=1; p.add(pfConf, gc); r++;

        JButton reset = new JButton("Reset password");
        reset.addActionListener(e -> onReset());
        getRootPane().setDefaultButton(reset);

        gc.gridx=0; gc.gridy=r; gc.gridwidth=2; gc.anchor = GridBagConstraints.EAST;
        p.add(reset, gc);

        setContentPane(p);
    }

    private void onReset() {
        String u  = tfUser.getText().trim();
        String pw = new String(pfNew.getPassword());
        String cf = new String(pfConf.getPassword());

        if (u.isEmpty() || pw.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields"); return;
        }
        if (!pw.equals(cf)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match"); return;
        }
        try {
            auth.resetPassword(u, pw);
            JOptionPane.showMessageDialog(this, "Password updated. Please login.");
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                "Cannot reset password", JOptionPane.ERROR_MESSAGE);
        }
    }
}
