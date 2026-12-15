import java.util.*;

class preorder {
    static void pre(int a[], int i) {
        if(i >= a.length || a[i] == -1)
            return;

        System.out.print(a[i] + " ");
        pre(a, 2*i+1);
        pre(a, 2*i+2);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter elements:");
        for(int i=0; i<n; i++)
            a[i] = sc.nextInt();

        System.out.print("Preorder: ");
        pre(a, 0);
    }
}