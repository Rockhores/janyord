import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

// คลาส Booking ทำหน้าที่เก็บและจัดการตั๋วทั้งหมด
public class Booking implements Pay {

    // เก็บรายการตั๋วทั้งหมด
    private ArrayList<Ticket> tickets = new ArrayList<>(); //Composition เพราะ ตั๋วเก็บใว้ใน booking

    // เพิ่มตั๋วใหม่เข้า list
    public void addTicket(Ticket t) {
        tickets.add(t);
    }

    // ตรวจสอบว่าที่นั่งนี้ถูกจองไปแล้วหรือยัง
    public boolean checkSeat(String seat, String time, Movie movie, String date) {

        // loop เช็คทุก ticket
        for (int i = 0; i < tickets.size(); i++) {
            Ticket t = tickets.get(i);

            // ถ้าข้อมูลตรงกันหมด แปลว่าจองไปแล้ว
            if (t.getSeatnumber().equalsIgnoreCase(seat) &&
                    t.getTimeMovie().equals(time) &&
                    t.getMovie().getName().equalsIgnoreCase(movie.getName()) &&
                    t.getDate().equals(date)) {
                return true; // เจอแล้ว = ที่นั่งซ้ำ
            }
        }
        return false; // ไม่เจอ = ยังว่าง
    }
    // getter คืนค่า list ของ tickets
    public ArrayList<Ticket> getTickets() {
        return tickets;
    }

    // setter ใช้กำหนด list ใหม่
    public void setTickets(ArrayList<Ticket> tickets) {
        this.tickets = tickets;
    }

    // ลบตั๋วทั้งหมด (reset ระบบ)
    public void clearAll() {
        tickets.clear();
    }

    // แสดงตั๋วในรูปแบบ GUI (popup dialog)
    public void showTicketsDialog() {
        String result = "";
        // สร้างข้อความรวมของตั๋วทั้งหมด
        for (int i = 0; i < tickets.size(); i++) {
            Ticket t = tickets.get(i);

            result += "Movie: " + t.getMovie().getName() + "\n";
            result += "Date: " + t.getDate() + "\n";
            result += "Time: " + t.getTimeMovie() + "\n";
            result += "Seat: " + t.getSeatnumber() + "\n";
            if (t instanceof VIPTicket) {//instanceof เป็นตัวเช็คประเภทของอ็อบเจ็กต์
                result += "Type: VIP\n";
            } else {
                result += "Type: Regular\n";
            }
            result += "Price: " + t.getPrice() + "\n";
            result += "Audio: " + t.getAudio() + "\n";
            result += "Subtitle: " + t.getSubtitle() + "\n";
            result += "---------------------\n";
        }
        // สร้าง TextArea เพื่อแสดงข้อความ
        JTextArea textArea = new JTextArea(result);
        textArea.setEditable(false);        // แก้ไขไม่ได้
        textArea.setCaretPosition(0);       // เลื่อนขึ้นบนสุด

        // ใส่ scroll
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(400, 300));

        // แสดง dialog
        JOptionPane.showMessageDialog(
                null,
                scrollPane, "Your Tickets", JOptionPane.INFORMATION_MESSAGE);
    }
    @Override
    public int pay() {
        int total = 0;
        // รวมราคาของทุก ticket
        for (int i = 0; i < tickets.size(); i++) {
            Ticket t = tickets.get(i);
            total += t.calculatePrice(); // เรียก method ของ Ticket
        }
        return total; // คืนค่าราคารวม
    }
}