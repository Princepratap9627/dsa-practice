import java.util.Arrays;
import java.util.Scanner;

public class ele_greater_then_itself {
        public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of array:");
        int c=0;
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.print("enter elements:");
        for (int k=0;k<size;k++){
            arr[k]=sc.nextInt();
        }
        Arrays.sort(arr);
       
        for(int i=0;i<size;i++){
            if(arr[i]<arr[size-1]){
               c=c+1;
            }
        }
        System.out.println("totel num of element:"+c);
        sc.close();
    }
}
