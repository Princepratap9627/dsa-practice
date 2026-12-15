import java.util.Scanner;
public class Bubble {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of array:");
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.print("enter elements:");
        for (int k=0;k<size;k++){
            arr[k]=sc.nextInt();
        }
        for(int l=0;l<size;l++){
            System.out.print(arr[l]);
        }
        System.out.println();
        for(int i=0;i<size-1;i++){
            for(int j=0;j<size-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int tamp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=tamp;
                }
            }
        }
        for(int p=0;p<size;p++){
            System.out.print(arr[p]);
        }
        sc.close();
    }
}