package Chapter4.p54;

public class Main {
    public static void main(String[] args){
        //Boxing
        Integer a = new Integer(100);
        Integer b = new Integer("200");
        Integer c = Integer.valueOf("300");

        //Unboxing
        int value1 = a.intValue();
        int value2 = b.intValue();
        int value3 = c.intValue();

        System.out.println(value1);
        System.out.println(value2);
        System.out.println(value3);
    }
}
