package DSA;

public class Largest {
    public static void main(String[] args) {
        int a=12345;
        int largest=0;

        for(int i=0;i<=a;i++){
             int digit = a % 10;
            if(digit>largest){
                largest=digit;
            }
            a=a/10;
        }
        System.out.println("Largest:"+largest);
    }
    
}
