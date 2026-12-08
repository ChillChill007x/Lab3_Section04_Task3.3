public class FizzBuzz {

    public static String convert(int number) {
        // ตรวจสอบว่าตัวเลขหาร 3 และ 5 ลงตัวหรือไม่
        if (number % 3 == 0 && number % 5 == 0) {
            return "FizzBuzz";
        }
        // ตรวจสอบว่าตัวเลขหาร 3 ลงตัวหรือไม่
        if (number % 3 == 0) {
            return "Fizz";
        }
        // ตรวจสอบว่าตัวเลขหาร 5 ลงตัวหรือไม่
        if (number % 5 == 0) {
            return "Buzz";
        }
        
        return String.valueOf(number);
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            System.out.println(convert(i));
        }
    }
} 