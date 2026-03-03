import java.util.LinkedList;
import java.util.Collections;
public class LinkedList_{
    public static void main(String[] args) {
        LinkedList<String> list =new LinkedList<String>();
        list.add("csk");
        list.add("mi");
        list.add("rcb");
        list.add("kkr");
        System.out.println(list);   
        list.remove(2);
        System.out.println(list);
        System.out.println(list.get(1));
        System.out.println(list.size());
        list.set(1,"srh");
        System.out.println(list);
        System.out.println(list.contains("csk"));
        System.out.println(list.getFirst());
        System.out.println(list.getLast());
        System.out.println(list.peek());
        System.out.println(list.peekFirst());
        System.out.println(list.peekLast());
        System.out.println(Collections.frequency(list,"csk"));
        Collections.sort(list);
        System.out.println(list);
        System.out.println(list.poll());
        System.out.println(list);
        System.out.println(list.pollFirst());
        System.out.println(list);
        System.out.println(list.pollLast());
        System.out.println(list);
    
    
    

    }
}