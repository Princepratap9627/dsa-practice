import java.util.*;

class postorder {
    static void post(int a[], int i) {
        if(i >= a.length || a[i] == -1)
            return;

        post(a, 2*i+1);
        post(a, 2*i+2);
        System.out.print(a[i] + " ");
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter elements:");
        for(int i=0; i<n; i++)
            a[i] = sc.nextInt();

        System.out.print("Postorder: ");
        post(a, 0);
    }
}