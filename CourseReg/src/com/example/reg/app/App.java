package com.example.reg.app;

import com.example.reg.repository.InMemoryCourseRepository;
import com.example.reg.repository.InMemoryStudentRepository;
import com.example.reg.repository.InMemoryUserRepository;
import com.example.reg.service.AuthService;
import com.example.reg.service.RegistrationService;
import com.example.reg.ui.MainFrame;

import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args) {
        
        try { com.formdev.flatlaf.FlatLightLaf.setup(); } catch (Exception ignored) {}
        javax.swing.UIManager.put("Component.arc", 16);
        javax.swing.UIManager.put("Button.arc", 16);
        javax.swing.UIManager.put("TextComponent.arc", 16);

        SwingUtilities.invokeLater(() -> {
            
var courseRepo  = new InMemoryCourseRepository();
var studentRepo = new InMemoryStudentRepository();
var userRepo    = new InMemoryUserRepository();
var auth        = new AuthService(userRepo);

var login = new com.example.reg.ui.modern.ModernLoginDialog(null, auth, studentRepo);
login.setVisible(true);
if (!login.isSucceeded()) System.exit(0);

var service = new RegistrationService(courseRepo, studentRepo);
new MainFrame(service).setVisible(true);

        });
    }
}

