import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Lab06_8 {

    public static void main(String[] args) {

        JFrame frame = new JFrame("แกลเลอรีรูปภาพพร้อม Scroll Bar");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        // 1. สร้าง Panel สำหรับวางปุ่มรูปภาพ
        // ใช้ FlowLayout และกำหนดขนาดที่อาจจะกว้างกว่าหน้าจอเพื่อทดสอบ Scroll
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));

        // สมมติว่ามีรูปภาพจำนวนมาก (ใช้รูปเดิมซ้ำเพื่อทดสอบการ Scroll)
        String[] images = {
                "C:/BallWork/สามหมี.jpg",
                "C:/BallWork/หมีสาม2.jpg",
                "C:/BallWork/หมีสาม4.jpg",
        };

        for (String path : images) {
            ImageIcon icon = new ImageIcon(path);
            Image img = icon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
            JButton button = new JButton(new ImageIcon(img));

            button.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
            button.setContentAreaFilled(false);
            button.setCursor(new Cursor(Cursor.HAND_CURSOR)); // เปลี่ยนรูปเมาส์เมื่อชี้

            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    showLargeImage(path);
                }
            });

            panel.add(button);
        }

        // 2. *** ส่วนสำคัญ: นำ panel ไปใส่ใน JScrollPane ***
        JScrollPane mainScrollPane = new JScrollPane(panel);

        // ตั้งค่าให้แสดง Scroll Bar เสมอหรือตามความจำเป็น
        mainScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        mainScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

        // ปรับความเร็วในการหมุนลูกกลิ้งเมาส์ (Mouse Wheel)
        mainScrollPane.getVerticalScrollBar().setUnitIncrement(16);

        // 3. เพิ่ม ScrollPane ลงใน Frame
        frame.add(mainScrollPane);
        frame.setVisible(true);
    }

    private static void showLargeImage(String path) {
        JFrame imgFrame = new JFrame("รูปขนาดใหญ่");
        imgFrame.setSize(500, 500);
        imgFrame.setLocationRelativeTo(null);

        ImageIcon icon = new ImageIcon(path);
        JLabel label = new JLabel(icon);

        // ใส่ ScrollPane ให้กับรูปขนาดใหญ่ด้วย เผื่อรูปใหญ่เกินหน้าต่าง 500x500
        JScrollPane scroll = new JScrollPane(label);
        imgFrame.add(scroll);

        imgFrame.setVisible(true);
    }
}