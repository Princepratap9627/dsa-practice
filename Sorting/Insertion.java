import java.util.Scanner;

public class Insertion {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of array:");
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.print("Enter Elements:");
        for(int k=0;k<size;k++){
            arr[k]=sc.nextInt();
        }
        for(int l=0;l<size;l++){
            System.out.print(arr[l]);
        }
        System.out.println();
        for(int i=1;i<size;i++){
            int temp=arr[i];
            int j;
            for(j=i-1;j>=0 && arr[j]>temp;j--){
                arr[j+1]=arr[j];
            }
            arr[j+1]=temp;
        }
        for(int p=0;p<size;p++){
            System.out.print(arr[p]);
        }
        sc.close();
    }
}
