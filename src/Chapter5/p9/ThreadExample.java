package Chapter5.p9;

public class ThreadExample {
    public static void main(String[] args) {
        // TODO Auto-generated method stub
        Runnable beepTask = new BeepTask();
        Thread thread = new Thread(beepTask);
        thread.start();

        for (int i = 0; i < 5; i++) {
            System.out.println("オホ");
            try {
                Thread.sleep(450);
            } catch (Exception e) {
            }
        }
    }
}
