import java.util.*;
public class sum_arrlist {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer> al=new ArrayList<>();
        System.out.print("enter the size:");
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            System.out.print("enter velues:");
            int x=sc.nextInt();
            al.add(x);
        }
        // al.add(1);
        // al.add(2);
        // al.add(3);
        // al.add(4);
        // al.add(5);
        System.out.println(al);
        int sum=0;
        for (int i=0;i<al.size();i++){
            sum+=al.get(i);
        }
        System.out.println(sum);
        sc.close();
    }
}
