import java.util.Scanner;
public class merge2shortedArray {
    //public static void ma(String[] args) {}
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the size of first array:");
        int n1=sc.nextInt();
        System.out.print("enter the size of second array:");
        int n2=sc.nextInt();
        int []nums1=new int[n1];
        int []nums2=new int[n2];

        for(int i=0;i<n1;i++){
            System.out.print("Enter the elements of"+i+"index");
            nums1[i]=sc.nextInt();
        }
        for(int i=0;i<n2;i++){
            System.out.print("Enter the elements:"+i+"index");
            nums2[i]=sc.nextInt();
        }
        int i=0;
        int j=0;
        int idx=0;
        int [] temp=new int[n1+n2];
        while (i < n1 && j < n2) {
            if (nums1[i] <= nums2[j]) {
                temp[idx++] = nums1[i++];
            } else {
                temp[idx++] = nums2[j++];
            }
        }
        while (i < n1) {
            temp[idx++] = nums1[i++];
        }
        while (j < n2) {
            temp[idx++] = nums2[j++];
        }

        for (int k = 0; k < temp.length; k++) {
            System.out.print(temp[k] + " ");
        }
        System.out.println();

        sc.close();
    }
}
