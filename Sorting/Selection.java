import java.util.Scanner;

public class Selection {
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
        for (int i = 0; i < size - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < size; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
        for (int p = 0; p < size; p++) {
            System.out.print(arr[p] + " ");
        }
        System.out.println();
        sc.close();
    }
}