package DSA;

public class Main4 {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int key=3;
        int found=0;

        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==key){
                System.out.println("Element found at index:"+i);
                found=0;
                break;
            }
            
        }
        if(found==0){
            System.out.println("Element not found");
        }
    }
    
}
