package Chapter5.p9;

public class BeepTask implements Runnable{
    @Override
    public void run() {
        // TODO Auto-generated method stub
        for (int i=0;i<5;i++){
            System.out.println("やは");
            try {
                Thread.sleep(450);
            } catch (Exception e){
            }
        }
    }
}
