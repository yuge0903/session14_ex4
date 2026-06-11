class InvalidPhoneNumber extends Exception {

    public InvalidPhoneNumber(String message) {
        super(message);
    }

    public static void validatePhoneNumber(String phone)
            throws InvalidPhoneNumber {

        // Kiểm tra khoảng trắng
        if (phone.contains(" ")) {
            throw new InvalidPhoneNumber(
                    "Chứa khoảng trắng");
        }

        // Kiểm tra chỉ chứa chữ số
        if (!phone.matches("\\d+")) {
            throw new InvalidPhoneNumber(
                    "Chứa ký tự không hợp lệ");
        }

        // Kiểm tra độ dài
        if (phone.length() != 10) {
            throw new InvalidPhoneNumber(
                    "Độ dài không đúng 10 chữ số");
        }
    }
}