package Chapter5.p14;

public class BoxExample {
    public static void main(String[] args){
        Box box = new Box();
        box.set("전우치");
        String name = (String) box.get();
        System.out.println(name);

        box.set(new Apple());
        Apple apple = (Apple) box.get();
    }
}
