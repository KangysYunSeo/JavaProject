package Chapter5.p51;

import java.util.NavigableSet;
import java.util.TreeSet;

public class HashTableExample {
    public static void main(String[] args) {
        TreeSet<String> treeSet = new TreeSet<String>();
        treeSet.add("apple");
        treeSet.add("i don't know");
        treeSet.add("who");
        treeSet.add("you");
        treeSet.add("are");
        treeSet.add("but");
        treeSet.add("i will find");
        treeSet.add("you1");
        treeSet.add("and");
        treeSet.add("i will kill you");

        System.out.println("[d-p 사이의 단어 검색]");
        NavigableSet<String> rangSet = treeSet.subSet("d", true, "p", true);
        for (String word : rangSet){
            System.out.println(word);
        }
    }
}
