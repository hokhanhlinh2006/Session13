import java.util.ArrayList;
import java.util.List;

public class PatientMatcher {
    public static <T> List<T> findCommonPatients(List<T> listA, List<T> listB) {

        List<T> ketQua = new ArrayList<>();

        for (T item : listA) {
            if (listB.contains(item) && !ketQua.contains(item)) {
                ketQua.add(item);
            }
        }

        return ketQua;
    }

    public static void main(String[] args) {

        List<Integer> danhSachNoi = new ArrayList<>();
        danhSachNoi.add(101);
        danhSachNoi.add(102);
        danhSachNoi.add(105);

        List<Integer> danhSachNgoai = new ArrayList<>();
        danhSachNgoai.add(102);
        danhSachNgoai.add(105);
        danhSachNgoai.add(108);

        List<Integer> ketQua1 = findCommonPatients(danhSachNoi, danhSachNgoai);

        System.out.println("Test Case 1 Output: " + ketQua1);

        List<String> danhSachA = new ArrayList<>();
        danhSachA.add("DN01");
        danhSachA.add("DN02");
        danhSachA.add("DN03");

        List<String> danhSachB = new ArrayList<>();
        danhSachB.add("DN02");
        danhSachB.add("DN04");

        List<String> ketQua2 = findCommonPatients(danhSachA, danhSachB);

        System.out.println("Test Case 2 Output: " + ketQua2);
    }
}