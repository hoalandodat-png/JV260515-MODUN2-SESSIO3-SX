package session03;
import java.util.Scanner;
public class NumberToWords {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Nhập vào một số
        System.out.print("Nhập vào một số nguyên (100 - 999): ");
        int number = Integer.parseInt(scanner.nextLine());

        // 2. Kiểm tra tính hợp lệ
        if (number < 100 || number > 999) {
            System.out.println("Số nhập vào không hợp lệ");
        } else {
            // 3. Tách số thành hàng trăm, hàng chục, hàng đơn vị
            int hundreds = number / 100;
            int tens = (number / 10) % 10;
            int units = number % 10;

            String result = "";

            // 4. Xử lý Hàng trăm
            switch (hundreds) {
                case 1: result += "Một trăm "; break;
                case 2: result += "Hai trăm "; break;
                case 3: result += "Ba trăm "; break;
                case 4: result += "Bốn trăm "; break;
                case 5: result += "Năm trăm "; break;
                case 6: result += "Sáu trăm "; break;
                case 7: result += "Bảy trăm "; break;
                case 8: result += "Tám trăm "; break;
                case 9: result += "Chín trăm "; break;
            }

            // 5. Xử lý Hàng chục
            switch (tens) {
                case 0:
                    // Nếu hàng chục là 0 và hàng đơn vị khác 0 thì đọc là "lẻ"
                    if (units != 0) {
                        result += "lẻ ";
                    }
                    break;
                case 1:
                    result += "mười ";
                    break;
                case 2: result += "hai mươi "; break;
                case 3: result += "ba mươi "; break;
                case 4: result += "bốn mươi "; break;
                case 5: result += "năm mươi "; break;
                case 6: result += "sáu mươi "; break;
                case 7: result += "bảy mươi "; break;
                case 8: result += "tám mươi "; break;
                case 9: result += "chín mươi "; break;
            }

            // 6. Xử lý Hàng đơn vị
            switch (units) {
                case 1:
                    // Nếu hàng chục từ 2 trở lên, 1 đọc là "mốt" (vd: hai mươi mốt)
                    if (tens > 1) {
                        result += "mốt";
                    } else {
                        result += "một";
                    }
                    break;
                case 2: result += "hai"; break;
                case 3: result += "ba"; break;
                case 4:
                    // Nếu hàng chục từ 2 trở lên, 4 có thể đọc là "tư" (vd: hai mươi tư)
                    if (tens > 1) {
                        result += "tư";
                    } else {
                        result += "bốn";
                    }
                    break;
                case 5:
                    // Nếu hàng chục là 0, đọc là "năm" (lẻ năm). Nếu khác 0, đọc là "lăm" (mười lăm, hai mươi lăm)
                    if (tens == 0) {
                        result += "năm";
                    } else {
                        result += "lăm";
                    }
                    break;
                case 6: result += "sáu"; break;
                case 7: result += "bảy"; break;
                case 8: result += "tám"; break;
                case 9: result += "chín"; break;
                case 0:
                    // Không nối thêm gì nếu hàng đơn vị là 0
                    break;
            }

            // In ra kết quả (Dùng hàm trim() để xóa dấu cách thừa ở cuối câu nếu có)
            System.out.println(result.trim());
        }
    }
}
