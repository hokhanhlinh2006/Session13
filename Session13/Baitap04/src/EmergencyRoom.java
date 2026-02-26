import java.util.LinkedList;

class EmergencyRoom {

    private LinkedList<String> danhSach = new LinkedList<>();

    public void patientCheckIn(String name) {
        danhSach.addLast(name);
    }

    public void emergencyCheckIn(String name) {
        danhSach.addFirst(name);
    }

    public void treatPatient() {
        if (!danhSach.isEmpty()) {
            String ten = danhSach.removeFirst();

            // Neu la ca cap cuu
            if (ten.equals("C")) {
                System.out.println("Dang cap cuu: " + ten);
            } else {
                System.out.println("Dang kham: " + ten);
            }

        } else {
            System.out.println("Khong con benh nhan nao.");
        }
    }
}

public class EmergencyRoomTest {
    public static void main(String[] args) {

        EmergencyRoom phongCapCuu = new EmergencyRoom();

        phongCapCuu.patientCheckIn("A");
        phongCapCuu.patientCheckIn("B");
        phongCapCuu.emergencyCheckIn("C");

        phongCapCuu.treatPatient();
        phongCapCuu.treatPatient();
        phongCapCuu.treatPatient();
    }
}