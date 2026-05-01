import java.util.Scanner;

public class StringDemo5 {
    public static void main(String[] args) {
        // 1.键盘录入字符串
        Scanner sc=new Scanner(System.in);
        System.out.print("请输入一个字符串：");
        String str=sc.next();
        // 2.统计
        int bigCount=0;
        int smallCount=0;
        int numCount=0;
        int otherCount=0;
        for (int i = 0; i < str.length(); i++) {
            char c=str.charAt(i);
            if(c>='a'&&c<='z'){
                smallCount++;
            }else if(c>='A'&&c<='Z'){
                bigCount++;
            }else if(c>='0'&&c<='9'){
                numCount++;
            }else{
                otherCount++;
            }
        }
        // 3.输出打印
        System.out.println("小写字母有"+smallCount+"个");
        System.out.println("大写字母有"+bigCount+"个");
        System.out.println("数字字符有"+numCount+"个");
        System.out.println("其他字符有"+otherCount+"个");

        sc.close();
    }
}
