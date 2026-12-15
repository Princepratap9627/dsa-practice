import java.util.*;

public class ArrList {
    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>(); 
//        System.out.println(al.size());  //arraylist ka size(by al.size)
        al.add(1);   //add 
        al.add(2);
        al.add(7);
        al.add(4);
        al.add(5);
//        System.out.println(al.size());
//        System.out.println(al.get(2));  //print 1 element
//        System.out.println(al.set(2,77));   //update
//        al.remove(2);          //remove
//        System.out.println(al);
//        System.out.println(al.contains(5));      //check element
//        System.out.println(al.indexOf(7));     //gives the index of element
//        System.out.println(al.isEmpty());        //check is arraylist Empty
//        al.clear();          //to clear the arraylist(empty)
//        System.out.println(al);
        for (int i = 0; i < al.size(); i++) {   //print all element by loop
//            System.out.println(al.get(i));
        }
        ArrayList<Integer>al2 = new ArrayList<>();  //create a new arraylist named al2 
        al2.add(11);   //add elements in al2
        al2.add(3);
        al2.add(65);
        al2.add(78);
        al2.add(7);
        for (int i = 0; i < al2.size(); i++) {   //print all element by loop of al2
//            System.out.println(al2.get(i));
        }
        al.addAll(al2);
//        System.out.println(al);
        Object[] arr=al.toArray();   //to convert arraylist to array
        System.out.println(arr[2]);
    }
}