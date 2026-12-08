package DSA;

public class reverse {
    public static void main(String[] args) {
        int a=12345654;
        int reverse=0;

        while(a>0){
            int d=a%10;
            reverse=reverse*10+d;
            a=a/10;
        }
        System.out.println("Reverse number:"+reverse);
    }
    
}
