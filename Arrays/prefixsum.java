import java.util.Scanner;

public class prefixsum {
    
        public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of array:");
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.print("enter elements:");
        for (int k=0;k<size;k++){
            arr[k]=sc.nextInt();
        }
        int c=arr[0];
        for(int i=1;i<size;i++){
            c=c+arr[i];
        }
        System.out.println(c);
        sc.close();
    }
}
