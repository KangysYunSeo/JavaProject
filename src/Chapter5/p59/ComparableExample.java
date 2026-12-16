package Chapter5.p59;

import java.util.Iterator;
import java.util.TreeSet;

public class ComparableExample {
    public static void main(String[] args){
        TreeSet<Person> treeSet = new TreeSet<Person>();

        treeSet.add(new Person("Mako", 25));
        treeSet.add(new Person("Momone", 19));
        treeSet.add(new Person("Hina", 26));

        Iterator<Person> iterator = treeSet.iterator();
        while (iterator.hasNext()){
            Person person = iterator.next();
            System.out.println(person.name+":"+person.age);
        }
    }
}
