import java.util.*;

public class Finding_Ele {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer>al =new ArrayList<>();
        System.out.print("enter size:");
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            System.out.print("enter velues:");
            int x=sc.nextInt();
            al.add(x);
        }
        System.out.println(al);
        int T=sc.nextInt();
        boolean target = false;
        for(int i=0;i<al.size();i++){
            if(al.get(i)==T){
                target = true;
                break;
            }
        }
        if(target){
            System.out.println("yes");
        }
        else{
            System.out.println("no");
        }
        sc.close();
    }
}
