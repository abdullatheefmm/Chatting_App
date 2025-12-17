package Whatsapp;

import java.util.*;

class base_Message {
    String messageId;
    String messageFrom;
    String messageTo;
    String actualMessage;
    long timeStamp;
    boolean delivered;
}

class MessageService {

    static MessageRepository repo = new MessageRepository();

    public void sendMessage(Message msg) {
        msg.delivered = true;
        repo.save(msg);
    }

    public List<Message> receiveMessage(String receiverId) {

        List<Message> inbox = new ArrayList<>();

        for (Message m : repo.getAllMessages()) {
            if (m.messageTo.equals(receiverId)) {
                inbox.add(m);
            }
        }
        return inbox;
    }
}

class MessageRepository {

    static List<Message> messageDB = new ArrayList<>();

    public void save(Message msg) {
        messageDB.add(msg);
    }

    public List<Message> getAllMessages() {
        return messageDB;
    }
}

public class Message extends base_Message {

    public Message(String from, String to, String text) {
        this.messageId = UUID.randomUUID().toString();
        this.messageFrom = from;
        this.messageTo = to;
        this.actualMessage = text;
        this.timeStamp = System.currentTimeMillis();
        this.delivered = false;
    }
}
