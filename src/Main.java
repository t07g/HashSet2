import java.util.*;
public class Main {
    public static void main(String[] args){
        HashSet<Integer> set = new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(4);
        set.add(5);

        System.out.println(set);
        System.out.println("size of the set :"+set.size());
        Iterator it = set.iterator();

        while(it.hasNext()){
            System.out.print(it.next()+" ");
        }
    }
}