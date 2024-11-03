package vn.axonactive.onlineexaminationapplication.utils;

import java.util.Random;

public class IDGeneratorUtils {

    // Hàm generateId tạo ID với tiền tố và 6 chữ số ngẫu nhiên
    public static String generateId(String prefix) {
        return prefix + generateRandomNumber(6);
    }

    // Hàm phụ trợ để tạo số ngẫu nhiên với số chữ số cố định
    private static String generateRandomNumber(int length) {
        Random random = new Random();
        StringBuilder number = new StringBuilder();

        for (int i = 0; i < length; i++) {
            number.append(random.nextInt(10)); // Thêm chữ số ngẫu nhiên từ 0 đến 9
        }

        return number.toString();
    }
}
