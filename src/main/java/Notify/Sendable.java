package Notify;

import java.util.List;

public interface Sendable {

    void send();

    static void sendAll(List<? extends Sendable> sendables) {
        for (Sendable sendable : sendables) {
            sendable.send();
        }
    }
    default void sendWithLogging(){
        System.out.println("****Start sending****");
        send();
        System.out.println("****End sending****");

    }


}
