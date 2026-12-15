import java.util.*;
public class SortArray_By_Parity_II {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            System.out.print("Enter the elements:");
            arr[i]=sc.nextInt();
        }
        int i=0;
        int j=1;
        while ((i<arr.length && j<arr.length)) {
            if(arr[i]%2==0){
                i+=2;
            }
            else if(arr[j]%2!=0){
                j+=2;
            }
            else{
                int temp = arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
        }
        for(int k=0;k<n;k++){
            System.out.print(arr[k]);
        }
        sc.close();
    }
}
