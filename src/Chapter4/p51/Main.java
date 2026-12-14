package Chapter4.p51;

import java.util.Arrays;
public class Main {
    public static void main(String[] args){
        int[] a = {99,98,67,87,96};

        Arrays.sort(a);
        for(int i=0;i<a.length;i++){
            System.out.println("scores ["+i+"]="+a[i]);
        }
        int index = Arrays.binarySearch(a, 99);
        System.out.println("index : "+index);
    }
}
