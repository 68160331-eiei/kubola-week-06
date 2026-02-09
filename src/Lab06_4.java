import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Lab06_4 {

    public static void main(String[] args) {

        // สร้างหน้าต่างหลัก
        JFrame f = new JFrame("Main Window - Click the Image");
        f.setSize(300, 250);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);

        // 1. โหลดรูปภาพต้นฉบับไว้สำหรับหน้าต่างใหม่
        ImageIcon pic1 = new ImageIcon("C:/BallWork/ความเจ็บปวด.jpg");

        // 2. ปรับขนาดรูปภาพสำหรับแสดงบนปุ่ม (Thumbnail)
        Image img = pic1.getImage();
        Image scaledImg = img.getScaledInstance(120, 120, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImg);

        // สร้างปุ่มพร้อมรูปภาพขนาดเล็ก
        JButton b1 = new JButton(scaledIcon);
        b1.setPreferredSize(new Dimension(150, 150));

        // เหตุการณ์เมื่อคลิกปุ่ม
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // --- สร้างหน้าต่างใหม่สำหรับแสดงรูปใหญ่ ---
                JFrame viewFrame = new JFrame("Image Viewer");
                viewFrame.setSize(600, 600); // กำหนดขนาดหน้าต่างรูปใหญ่
                viewFrame.setLocationRelativeTo(f); // ให้แสดงตรงกลางทับหน้าต่างหลัก

                // ใช้ JLabel แสดงรูปภาพต้นฉบับ (pic1)
                JLabel imageLabel = new JLabel(pic1);

                // ใส่ JScrollPane เผื่อในกรณีที่รูปต้นฉบับใหญ่กว่าหน้าต่าง 600x600
                JScrollPane scrollPane = new JScrollPane(imageLabel);

                viewFrame.add(scrollPane);
                viewFrame.setVisible(true);
            }
        });

        // จัด layout และเพิ่มปุ่ม
        f.setLayout(new FlowLayout());
        f.add(b1);

        // แสดงหน้าต่างหลัก
        f.setVisible(true);
    }
}