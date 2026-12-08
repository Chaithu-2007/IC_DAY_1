package DSA;

public class Count {
    public static void main(String[] args) {
        int arr[]={1,2,323,42,234};
        int a=65;
        int count=0;

        for(int i=0;i<arr.length;i++){
            if(arr[i]>a){
                count++;
            }
        }
        System.out.println("Greater Count:"+count);
    }
    
}
