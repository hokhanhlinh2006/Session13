import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MedicineManager {
    public static void main(String[] args) {

        List<String> danhSach = new ArrayList<>();

        danhSach.add("Paracetamol");
        danhSach.add("Ibuprofen");
        danhSach.add("Panadol");
        danhSach.add("Paracetamol");
        danhSach.add("Aspirin");
        danhSach.add("Ibuprofen");

        System.out.println("Danh sach ban dau la: " + danhSach);

        List<String> danhSachMoi = new ArrayList<>();

        for (String thuoc : danhSach) {
            if (!danhSachMoi.contains(thuoc)) {
                danhSachMoi.add(thuoc);
            }
        }

        Collections.sort(danhSachMoi);

        System.out.println("Danh sach sau khi loai trung va sap xep la: " + danhSachMoi);
    }
}