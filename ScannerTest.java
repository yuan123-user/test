import java.util.Scanner;
class ScannerTest{
    Scanner sc=new Scanner(System.in);
    int a;
    double b;
    String s1;
    String s2;
    String s3;
    public void setA(){
        this.a=sc.nextInt();
    }
    public void setB(){
        this.b=sc.nextDouble();
    }
    public void setS1(){
        this.s1=sc.next();
    }
    public void setS2(){
        this.s2=sc.next();
    }
    public void setS3(){
        sc.nextLine();
        this.s3=sc.nextLine();
    }
}
public class Test{
    public static void main(String[] args){
        ScannerTest st=new ScannerTest();
        Scanner sc=new Scanner(System.in);
        st.setA();
        st.setB();
        st.setS1();
        st.setS2();
        st.setS3();
        System.out.println(st.a);
        System.out.println(st.b);
        System.out.println(st.s1);
        System.out.println(st.s2);
        System.out.print(st.s3);
    }
}