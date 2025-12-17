package Whatsapp;

class Base_Sender{
    String senderId;
    String senderName;
}

public class Sender extends Base_Sender {

    public Sender(String id, String name) {
        this.senderId = id;
        this.senderName = name;
    }
}
