package FinalProject.controller;

import javax.swing.*;
import java.awt.*;

public class LoginController extends JFrame {
    public LoginController() {
        setTitle("영화 예매 시스템");
        setLayout(new GridLayout(1, 2, 20, 20));
        JButton btnUser = new JButton("이용자 모드");
        JButton btnAdmin = new JButton("관리자 모드");
        btnUser.addActionListener(e -> { new MovieController(false); dispose(); });
        btnAdmin.addActionListener(e -> {
            String pw = JOptionPane.showInputDialog("관리자 암호(1234)");
            if("1234".equals(pw)) { new MovieController(true); dispose(); }
            else JOptionPane.showMessageDialog(null, "암호 오류");
        });
        add(btnUser); add(btnAdmin);
        setSize(400, 200);
        setVisible(true);
    }
    public static void main(String[] args) { new LoginController(); }
}