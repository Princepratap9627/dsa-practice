import java.util.*;

public class Move_Zero {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the size:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int count= 0;
        for(int i = 0;i<n; i++){
            if (arr[i]==0){
                count++;
            }
        }
        for (int i=0;i<n;i++){
            if(arr[i]!=0){
                System.out.print(arr[i] +",");
            }
        }
        int j=0;
        for (int i=0;i<count-1;i++){
            System.out.print(j+",");
        }
        System.out.print(j);
        sc.close();
    }
}
