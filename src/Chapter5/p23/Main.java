package Chapter5.p23;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args){
        List<String> list1 = Arrays.asList("서울시", "남부", "지방", "경찰서");
        for (String name : list1){
            System.out.println(name + " ");
        }
        System.out.println();
//        list1.add(2, "남부"); //Exception

         List<Integer> list2 = Arrays.asList(4,3,8,1,9,12);
         for (int value : list2){
             System.out.println(value+ " ");
         }
         System.out.println();
    }
}
