package Chapter5.p63;

import java.util.LinkedList;
import java.util.Queue;

public class QueueExample {
    public static void main(String[] args){
        Queue<Message> messageQueue = new LinkedList<Message>();

        messageQueue.offer(new Message("sendMail", "はやと"));
        messageQueue.offer(new Message("sendSMS", "ももね"));
        messageQueue.offer(new Message("sendLine", "まこ"));

        while (!messageQueue.isEmpty()){
            Message message = messageQueue.poll();
            switch (message.command){
                case "sendMail":
                    System.out.println(message.to+"님에게 메일을 보냅니다.");
                    break;
                case "sendSMS":
                    System.out.println(message.to+"님에게 SMS를 보냅니다.");
                    break;
                case "sendLine":
                    System.out.println(message.to+"님에게 라인을 보냅니다.");
                    break;
            }
        }
    }
}
