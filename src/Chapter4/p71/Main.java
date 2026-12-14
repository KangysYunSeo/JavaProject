package Chapter4.p71;

import java.util.Date;
import java.text.SimpleDateFormat;

public class Main {
    public static void main(String[] args) {
        Date now = new Date();

        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
        System.out.println(df.format(now));

        df = new SimpleDateFormat("yyyy년 MM월 dd일");
        System.out.println(df.format(now));

        df = new SimpleDateFormat("yyyy.MM.dd a HH:mm:ss");
        System.out.println(df.format(now));

        df = new SimpleDateFormat("오늘은 E요일");
        System.out.println(df.format(now));

        df = new SimpleDateFormat("올해의 D번째 날");
        System.out.println(df.format(now));

        df = new SimpleDateFormat("이달의 d번째 날");
        System.out.println(df.format(now));
    }
}

