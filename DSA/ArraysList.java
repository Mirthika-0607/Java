
import java.util.ArrayList;

public class ArraysList{
    public static void main(String argv[]){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println(list.get(0));
        System.out.println(String.valueOf(list.contains(20)));
        list.set(1,30);
        list.remove(2);
        System.out.println(list);
        
    }
}