import java.util.Scanner;

public class StringDemo3 {
    public static void main(String[] args) {
        // 定义两个变量用来记录正确的用户名和密码。
        String rightUserName="Jerry";
        String rightPassWord="123456";
        // 2.模拟用户登录
        Scanner sc=new Scanner(System.in);
        int count=3;
        for (int i = 0; i < 3; i++) {
            System.out.print("请输入用户名：");
            String username=sc.next();
            System.out.print("请输入用密码：");
            String userpasswor=sc.next();
        // 3.比较
            if(username.equals(rightUserName)&&userpasswor.equals(rightPassWord)){
                System.out.println("用户登录成功！");
            }else{
                System.out.println("用户登录失败，用户名或密码错误！");
                System.out.println("你还有"+(count-1)+"次机会。");
            }
            count--;
        }
        sc.close();
    }
}
