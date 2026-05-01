import java.util.Scanner;

public class StringDemo2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入一个字符串：");// new 出来的
        String s1 = sc.next();
        String s2 = "abc";
        // ==比较
        System.out.println(s1 == s2);
        // 结论：要想比较字符串的内容，就要用String里的方法
        sc.close();
    }
}
