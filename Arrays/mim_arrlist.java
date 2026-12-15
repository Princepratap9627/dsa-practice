import java.util.*;

public class mim_arrlist {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> al = new ArrayList<>();
        System.out.print("Enter size:");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter velues:");
            int x = sc.nextInt();
            al.add(x);
        }
        System.out.println(al);
        int min=al.get(0);
        for (int i=0;i<n;i++){
            if(min>al.get(i)){
                min=al.get(i);}
        }
        System.out.print(min);
        sc.close();
    }
}
