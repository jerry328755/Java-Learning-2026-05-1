public class StringDemo1 {
    public static void main(String[] args) {
        // 创建两个字符串对象
        String s1=new String("abc");
        String s2="Abc";
        System.out.println(s1==s2);
        // 运用方法
        boolean result1=s1.equals(s2);
        System.out.println(result1);
        boolean result2=s1.equalsIgnoreCase(s2);
        System.out.println(result2);
    }
}
