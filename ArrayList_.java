import java.util.ArrayList;
public class ArrayList_{
    public static void main(String[] args) {
        ArrayList<String> list =new ArrayList<String>();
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
        list.clear();
        System.out.println(list);
    
    }
}