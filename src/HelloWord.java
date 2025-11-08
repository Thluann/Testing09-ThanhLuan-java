import java.util.Locale;
import java.util.Scanner;

public class HelloWord {
    public static void main(String[] args) {
// println ( print and line): in ra ngoài màn hình và xuống dòng
        System.out.println("Hello Word");

        System.out.println("Hello " + "Testing 09");

//        1. Khai báo biến
//        -Số( số nguyên, số thực)
//        -Chuỗi( String)
//        cách khai báo biến:
//        <Kiểu dữ liệu> < tên biến> = < dữ liệu>
        int number1 = 10;
        int number2 = 20;

        float number3 = 3.5f;
        double number4 = 7.5f;

        String string1 = " Hello Word";
        String string2 = " Testing 09";

        boolean bool1 = true;
        boolean bool2 = false;

        System.out.println(number3);
//        chuỗi + số => println sẽ tự động convert tự số => chuỗi
//        vd: 10 => "10"
        System.out.println(string1 + number1);

//        Nhập giá trị từ bàn phím
//        => Scanner
//        Khai báo đối tượng Scanner
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

//        System.out.println("Please enter a number:");
//        int number6 = scanner.nextInt();
//        System.out.println("Số ban nhập là " + number6);
//
//        System.out.println("Mời bạn nhập số thực: ");
//        float number7 = scanner.nextFloat();
//        System.out.println("Số thực bạn nhập là " + number7);

//        System.out.println("Mời bạn nhập chuỗi: ");
//        String string9 = scanner.nextLine();
//        System.out.println("Chuỗi bạn nhập là " + string9);

//        Phép tính +, -, *, / ( chia lấy nguyen), % (chia lấy dư)
//        đi chung với biến ( variable)
//         phép +
         int number8 = 10;
         int number9 = 20;
         int result = number8 + number9 + 50 + 40;
         System.out.println("Kêt quả cộng 2 số là " + result);

//          phép -
        int number10 = 50;
        int number11 = 20;
        int result1 = number10 - number11;
        System.out.println("Kêt quả trừ của hai số là " + result1);


//           phép *
        int number12 = 25;
        int number13 = 42;
        int result2 = number12 * number13;
        System.out.println("Kêt quả nhân của hai số là " + result2);

//          phép /
        int number14 = 80;
        int number15 = 7;
        int result3 = number14 / number15;
        System.out.println("Kêt quả chia lấy nguyên là " + result3);

//        Chia lấy dư (%)
        int result4 = number14 % number15;
        System.out.println("Kết quả chia lấy phần dư là " + result4);;
    }

}
