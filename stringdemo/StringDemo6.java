import java.util.Scanner;

public class StringDemo6 {
    public static void main(String[] args) {
        // 键盘输入字符串
        Scanner sc=new Scanner(System.in);
        System.out.print("请输入一个字符串：");
        String str=sc.next();
        // 调用方法
        String result=reversString(str);
        System.out.println("反转后的字符串是："+result);
        sc.close();
    }
    // 定义一个方法
    public static String reversString(String str){
        String result="";
        for (int i = str.length()-1; i >= 0; i--) {
            char c=str.charAt(i);
            result=result+c;
        }
        return result;
    }
}
