import java.util.*;
public class Greater_then_previous {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the size:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            System.out.print("Enter the elements:");
            arr[i]=sc.nextInt();
        }
        for(int i=1;i<arr.length;i++){
            if (arr[i-1]<arr[i]){
                    System.out.println("Greater then previous are:"+arr[i]);
            }
        }
        sc.close();
    }
}
