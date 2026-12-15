import java.util.*;
public class Array_reverse {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer>al=new ArrayList<>();
        System.out.print("enter Size");
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            System.out.print("enter velues:");
            int x=sc.nextInt();
            al.add(x);
        }
        System.out.println(al);
        int num=al.size()-1;
        for (int i=num;i>=0;i--){
            System.out.print(al.get(i));
        }
        //sc.close();
    }
}
