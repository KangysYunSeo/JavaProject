package Chapter5.p43;

import java.util.HashMap;
import java.util.Map;

public class HashMapExample {
    public static void main(String[] args){
        Map<Student, Integer> map = new HashMap<Student, Integer>();

        map.put(new Student(1, "Kang"), 95);
        map.put(new Student(1, "Kang"), 95);

        System.out.println("total Entry : " + map.size());
    }
}
