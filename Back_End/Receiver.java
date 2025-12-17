package Whatsapp;

class Base_Receiver {
    String receiverId;
    String receiverName;
}

public class Receiver extends Base_Receiver {

    public Receiver(String id, String name) {
        this.receiverId = id;
        this.receiverName = name;
    }
}

