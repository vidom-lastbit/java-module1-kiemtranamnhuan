import java.util.Scanner;

public class LeapYearCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập năm");
        int year = scanner.nextInt();
        if (year > 0) {
            if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
                System.out.println("Đây là năm nhuận");
            } else {
                System.out.println("Đây không phải năm nhuận");
            }
        } else {
            System.out.println("Năm không hợp lệ!");
        }

    }
}
