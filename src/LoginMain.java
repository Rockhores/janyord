import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class LoginMain {
    public static void main(String[] args) {

        // สร้างหน้าต่างหลัก JFrame
        JFrame frame = new JFrame("Login / Register");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // ปิดโปรแกรมเมื่อกด X
        frame.setLayout(null);

        // ------------------- สร้าง Label -------------------
        JLabel nameLabel = new JLabel("Full Name :");
        nameLabel.setBounds(50, 30, 120, 25);
        frame.add(nameLabel);

        JLabel emailLabel = new JLabel("Email :");
        emailLabel.setBounds(50, 70, 120, 25);
        frame.add(emailLabel);

        JLabel userLabel = new JLabel("UserName :");
        userLabel.setBounds(50, 110, 120, 25);
        frame.add(userLabel);

        JLabel passLabel = new JLabel("Password :");
        passLabel.setBounds(50, 150, 120, 25);
        frame.add(passLabel);

        JLabel confirmLabel = new JLabel("Confirm Password :");
        confirmLabel.setBounds(50, 190, 150, 25);
        frame.add(confirmLabel);

        JButton loginBtn = new JButton("Enter");
        loginBtn.setBounds(200, 240, 100, 30);
        frame.add(loginBtn);
        // ------------------- สร้าง TextField / PasswordField -------------------
        JTextField nameField = new JTextField();
        nameField.setBounds(200, 30, 200, 25); // ตำแหน่งและขนาด
        frame.add(nameField);

        JTextField emailField = new JTextField();
        emailField.setBounds(200, 70, 200, 25);
        frame.add(emailField);

        JTextField userField = new JTextField();
        userField.setBounds(200, 110, 200, 25);
        frame.add(userField);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(200, 150, 200, 25);
        frame.add(passField);

        JPasswordField confirmField = new JPasswordField();
        confirmField.setBounds(200, 190, 200, 25);
        frame.add(confirmField);

        // ------------------- เพิ่ม ActionListener ให้ปุ่ม -------------------
        loginBtn.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                // อ่านค่าจาก TextField / PasswordField
                String fullName = nameField.getText();
                String email = new String(emailField.getText());
                String username = userField.getText();
                String password = new String(passField.getPassword()).trim();
                String confirm  = new String(confirmField.getPassword()).trim();

                // ------------------- ตรวจสอบข้อมูล -------------------
                if (fullName.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please input your full name");
                    return;
                }
                if (email.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please input your email");
                    return;
                }
                if (username.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please input your username");
                    return;
                }
                if (password.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please input your password");
                    return;
                }
                if (confirm.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please confirm your password");
                    return;
                }
                // ตรวจสอบว่ารหัสผ่านตรงกันหรือไม่
                if (!password.equals(confirm)) {
                    JOptionPane.showMessageDialog(frame, "Password not match!");
                    return;
                }
                if (password.length() < 4) {
                    JOptionPane.showMessageDialog(frame, "Password must be at least 4 characters!");
                    return;
                }
                if (email.equals("@")){
                    JOptionPane.showMessageDialog(frame, "Email Must have @");
                    return;
                }
                // ถ้าผ่านทุกอย่าง → แสดงข้อความยืนยัน
                JOptionPane.showMessageDialog(
                        frame, "Login Success\nWelcome, " + fullName
                );
                // ปิดหน้าต่าง Login
                frame.dispose();
                // เรียกหน้าจอ BookingPage ต่อ
                BookingPage.showBooking(username);
            }
        });
        frame.setVisible(true);
    }
}