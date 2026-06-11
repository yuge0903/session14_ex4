import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class InvalidPhoneNumberLengthException extends Exception {

    public InvalidPhoneNumberLengthException(String message) {
        super(message);
    }

    public static void validatePhoneNumber(String phone)
            throws InvalidPhoneNumberLengthException {

        if (phone.contains(" ")) {
            throw new InvalidPhoneNumberLengthException(
                    "Chứa khoảng trắng");
        }

        if (!phone.matches("\\d+")) {
            throw new InvalidPhoneNumberLengthException(
                    "Chứa ký tự không hợp lệ");
        }

        if (phone.length() != 10) {
            throw new InvalidPhoneNumberLengthException(
                    "Độ dài không đúng 10 chữ số");
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<String> validPhones = new ArrayList<>();
        List<String> invalidPhones = new ArrayList<>();

        System.out.println("Nhập danh sách số điện thoại:");
        System.out.print("Ví dụ: 0987654321,12345,09abc12345,0123456789\n");
        String input = sc.nextLine();

        String[] phones = input.split(",");

        for (String phone : phones) {

            phone = phone.trim();

            try {
                InvalidPhoneNumberLengthException
                        .validatePhoneNumber(phone);

                validPhones.add(phone);

            } catch (InvalidPhoneNumberLengthException e) {

                invalidPhones.add(
                        phone + " -> " + e.getMessage());
            }
        }

        System.out.println("\n===== KẾT QUẢ =====");

        System.out.println("\nDanh sách số điện thoại hợp lệ:");
        if (validPhones.isEmpty()) {
            System.out.println("Không có số hợp lệ.");
        } else {
            for (String phone : validPhones) {
                System.out.println(phone);
            }
        }

        System.out.println("\nDanh sách số điện thoại không hợp lệ:");
        if (invalidPhones.isEmpty()) {
            System.out.println("Không có số không hợp lệ.");
        } else {
            for (String phone : invalidPhones) {
                System.out.println(phone);
            }
        }

        sc.close();
    }
}