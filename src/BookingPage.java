import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class BookingPage {

    // เมธอดหลักสำหรับแสดงหน้าจอการจอง
    public static void showBooking(String username) {

        // สร้างออบเจ็กต์ Booking เพื่อเก็บตั๋วที่จอง
        Booking booking = new Booking();

        // สร้างรายการหนัง
        ArrayList<Movie> movies = new ArrayList<>();
        movies.add(new Movie("Avatar"));
        movies.add(new Movie("Frozen"));
        movies.add(new Movie("Avengers"));

        // กำหนดเวลาและวันฉาย
        String[] times = {"10:00", "13:00", "16:00", "19:00"};
        String[] dates = {"10", "11", "12", "13", "14"};

        // สร้าง JFrame หลัก
        JFrame frame = new JFrame("Cinema Booking");
        frame.setSize(750, 700);
        frame.setLayout(null);

        // แสดงชื่อผู้ใช้
        JLabel userLabel = new JLabel("User: " + username);
        userLabel.setBounds(600, 20, 150, 30);
        frame.add(userLabel);

        // ================= Labels =================
        JLabel movieLabel = new JLabel("Movie:");
        movieLabel.setBounds(20, 0, 80, 20);
        frame.add(movieLabel);

        JLabel timeLabel = new JLabel("Time:");
        timeLabel.setBounds(200, 0, 80, 20);
        frame.add(timeLabel);

        JLabel audioLabel = new JLabel("Audio:");
        audioLabel.setBounds(20, 60, 80, 20);
        frame.add(audioLabel);

        JLabel subtitleLabel = new JLabel("Subtitle:");
        subtitleLabel.setBounds(200, 60, 80, 20);
        frame.add(subtitleLabel);

        JLabel dateLabel = new JLabel("Date:");
        dateLabel.setBounds(400, 60, 80, 20);
        frame.add(dateLabel);

        // ================= ComboBox =================
        JComboBox<String> movieBox = new JComboBox<>();
        for (Movie m : movies) {
            movieBox.addItem(m.getName()); // เพิ่มชื่อหนังลง ComboBox
        }
        movieBox.setBounds(20, 20, 150, 30);
        frame.add(movieBox);

        JComboBox<String> timeBox = new JComboBox<>(times); // เวลา
        timeBox.setBounds(200, 20, 120, 30);
        frame.add(timeBox);

        JComboBox<String> audioBox = new JComboBox<>(new String[]{"Thai dubbed", "Original"}); // ภาษา
        audioBox.setBounds(20, 80, 150, 30);
        frame.add(audioBox);

        JComboBox<String> subtitleBox = new JComboBox<>(new String[]{"Thai subtitles", "No sub"}); // ซับไตเติ้ล
        subtitleBox.setBounds(200, 80, 150, 30);
        frame.add(subtitleBox);

        JComboBox<String> dateBox = new JComboBox<>(dates); // วันฉาย
        dateBox.setBounds(400, 80, 80, 30);
        frame.add(dateBox);

        // ================= Seat Type =================
        JRadioButton regular = new JRadioButton("Regular 200");
        JRadioButton vip = new JRadioButton("VIP 350");
        ButtonGroup group = new ButtonGroup();// รวมปุ่มเลือกประเภทเลือกได้อันเดียว
        group.add(regular);
        group.add(vip);

        regular.setBounds(450, 20, 120, 20);
        vip.setBounds(450, 45, 120, 20);
        frame.add(regular);//เพิ่มปุ่มทั้งสองลงไปใน หน้าจอ JFrame
        frame.add(vip);

        // แสดงข้อมูลที่นั่งที่เลือกและราคาทั้งหมด
        JLabel seatInfoLabel = new JLabel("Seats selected: 0 | Total: 0 THB");
        seatInfoLabel.setBounds(100, 120, 400, 30);
        frame.add(seatInfoLabel);

        // ================= Total Price =================
        JLabel totalPriceLabel = new JLabel("Total Price: 0 THB"); // แสดงราคารวมตั๋วทั้งหมด
        totalPriceLabel.setBounds(900, 140, 400, 30);// x 100
        frame.add(totalPriceLabel);

        // ================= Seat Buttons =================
        JPanel seatPanel = new JPanel(new GridLayout(4, 5, 10, 10)); // 4 แถว5 คอลัมน์ 10,10ช่องว่างแนวนอนและแนวตั้ง
        seatPanel.setBounds(100, 160, 480, 200);
        frame.add(seatPanel);

        String[] rows = {"A", "B", "C", "D"}; // แถวของที่นั่ง
        JButton[][] seatButtons = new JButton[rows.length][5]; // เก็บปุ่มแต่ละที่นั่ง
        boolean[][] selected = new boolean[rows.length][5]; // สถานะเลือกที่นั่ง
        // สร้างปุ่มที่นั่ง
        for (int r = 0; r < rows.length; r++) {
            for (int c = 0; c < 5; c++) {
                String seat = rows[r] + (c + 1);//สร้าง A1 A2 ...
                JButton btn = new JButton(seat);
                seatButtons[r][c] = btn;
                seatPanel.add(btn);

                int rr = r; // ต้องใช้ตัวแปร final สำหรับ ActionListener เพราะถูกกำหนดค่าแค่ครั้งเดียว
                int cc = c;

                btn.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        // ดึงค่าชื่อหนังที่ผู้ใช้เลือกจาก JComboBox movieBox
                        String movieName = (String) movieBox.getSelectedItem();
                        String time = (String) timeBox.getSelectedItem(); // ดึงค่าเวลาที่ผู้ใช้เลือกจาก JComboBox timeBox
                        String date = (String) dateBox.getSelectedItem();// ดึงค่าวันที่ที่ผู้ใช้เลือกจาก JComboBox dateBox
                        Movie mv = movies.get(movieBox.getSelectedIndex());// ใช้ดัชนีที่เลือกจาก movieBox(Avatar = 0) เพื่อดึงออบเจ็กต์ Movie ที่ตรงจาก ArrayList movies

                        // ตรวจสอบว่าที่นั่งนี้จองแล้วหรือไม่
                        if (!selected[rr][cc] && booking.checkSeat(seat, time, mv, date)) {
                            JOptionPane.showMessageDialog(frame, "Seat already booked!");
                            return;
                        }
                        // สลับสถานะที่นั่งเวลาคลิก
                        selected[rr][cc] = !selected[rr][cc];
                        if (selected[rr][cc]) {
                            btn.setBackground(Color.BLUE);   // สีพื้นหลังเมื่อเลือก
                            btn.setForeground(Color.WHITE);  // สีตัวอักษรเมื่อเลือก
                        } else {
                            btn.setBackground(null);         // คืนค่าเป็น default
                            btn.setForeground(Color.BLACK);  // สีตัวอักษรปกติ
                        }
                        // อัปเดตจำนวนที่นั่งและราคา
                        updateSeatInfo(seatInfoLabel, selected, regular, vip);
                    }
                });
            }
        }

        // ================= Table =================
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Movie", "Date", "Time", "Seat", "Type", "Price", "Audio", "Subtitle"}, 0);
        JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(100, 380, 550, 150);
        frame.add(scroll);

        // ================= Confirm Booking =================
        JButton bookBtn = new JButton("Confirm Booking");
        bookBtn.setBounds(200, 550, 180, 35);
        frame.add(bookBtn);

        bookBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // เก็บที่นั่งที่เลือก ตรวจสอบทุกที่นั่ง และ เก็บชื่อที่นั่งที่ผู้ใช้เลือก
                ArrayList<String> chosenSeats = new ArrayList<>();//สร้างใว้เก็บที่นั่งที่จอง
                for (int r = 0; r < rows.length; r++) {
                    for (int c = 0; c < 5; c++) {
                        if (selected[r][c]) {
                            chosenSeats.add(rows[r] + (c + 1));//เอาที่นั่งเข้า
                        }
                    }
                }
                // ถ้าไม่ได้เลือกที่นั่ง
                if (chosenSeats.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Select seats!");
                    return;
                }
                //เก็บค่าที่ผู้ใช้เลือก ใว้ในตัวเเปร movieName,...
                String movieName = (String) movieBox.getSelectedItem();
                String time = (String) timeBox.getSelectedItem();
                String date = (String) dateBox.getSelectedItem();
                String audio = (String) audioBox.getSelectedItem();
                String subtitle = (String) subtitleBox.getSelectedItem();

                // เพิ่มตั๋วใหม่และแสดงในตาราง
                for (String seat : chosenSeats) {//วนลูปทุกที่นั่งที่เลือก แต่ละที่นั่งสร้าง Ticket แล้วเก็บในระบบจอง(booking) แสดงข้อมูลในตารางJTableให้เห็น
                    if (vip.isSelected()) {
                        booking.addTicket(new VIPTicket(
                                movies.get(movieBox.getSelectedIndex()),
                                seat, time, audio, subtitle, date));
                        model.addRow(new Object[]{movieName, date, time, seat, "VIP", 350, audio, subtitle});
                    } else {
                        booking.addTicket(new Ticket(
                                movies.get(movieBox.getSelectedIndex()),
                                200, seat, time, audio, subtitle, date));
                        model.addRow(new Object[]{movieName, date, time, seat, "Regular", 200, audio, subtitle});
                    }
                }

                // แสดง Dialog ตั๋วทั้งหมด
                booking.showTicketsDialog();

                Pay bookingPay = new Booking();
                int totalPrice = bookingPay.pay();

                // อัปเดตราคารวมของทุกตั๋ว
                totalPriceLabel.setText("Total Price: " + totalPrice + " THB");

                // รีเซ็ตสีและสถานะที่นั่งหลังจองเสร็จ
                for (int r = 0; r < rows.length; r++) {
                    for (int c = 0; c < 5; c++) {
                        selected[r][c] = false;
                        seatButtons[r][c].setBackground(null);   // คืนสีปุ่ม
                        seatButtons[r][c].setForeground(Color.BLACK); // คืนสีตัวอักษร
                    }
                }
                updateSeatInfo(seatInfoLabel, selected, regular, vip);
            }
        });

        // ================= Reset Button =================
        JButton resetBtn = new JButton("Reset");
        resetBtn.setBounds(400, 550, 180, 35);
        frame.add(resetBtn);

        resetBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // ล้างข้อมูลตารางและตั๋ว
                model.setRowCount(0);//รีตาราง
                booking.clearAll();//รีตั๋ว

                // รีเซ็ตสีและสถานะที่นั่งทั้งหมด
                for (int r = 0; r < rows.length; r++) {
                    for (int c = 0; c < 5; c++) {
                        selected[r][c] = false;
                    }
                }

                // อัปเดตข้อมูลป้าย
                updateSeatInfo(seatInfoLabel, selected, regular, vip);

                // รีเซ็ตราคารวม
                totalPriceLabel.setText("Total Price: 0 THB");
            }
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//กด x โปรเเกรมหยุดทำงาน
        frame.setVisible(true);//แสดงบนหน้าจอ
    }

    // เมธอดอัปเดตจำนวนที่นั่งและราคาทั้งหมด
    private static void updateSeatInfo(JLabel label, boolean[][] selected, JRadioButton regular, JRadioButton vip) {
        // นับจำนวนที่นั่งที่ถูกเลือก
        int count = 0;
        for (int r = 0; r < selected.length; r++) {
            for (int c = 0; c < selected[r].length; c++) {
                if (selected[r][c] == true) {
                    count++;
                }
            }
        }
        // กำหนดราคาตามประเภทที่นั่ง
        int price;
        if (regular.isSelected() == true) {
            price = 200;
        } else {
            if (vip.isSelected() == true) {
                price = 350;
            } else {
                price = 0;
            }
        }
        // แสดงข้อความใน JLabel
        label.setText("Seats selected: " + count + " | Total: " + (count * price) + " THB");
    }
}