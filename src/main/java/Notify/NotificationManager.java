package Notify;

import java.util.*;



public class NotificationManager<T extends Notification> {
    private final List<T> AllNotification = new ArrayList<>();
    private final Map<Priority, List<T>> notificationPriority = new HashMap<>();

    public void add(T notification) {
//        for (T n : AllNotification) {
//            if (n.getId() == notification.getId()) {
//                throw new RuntimeException();
//            }
//        }
//        AllNotification.add(notification);
//
//    }
        AllNotification.stream().filter(n -> n.getId() == notification.getId()).findAny().ifPresent(n -> {
            throw new DuplicateExeption(notification.getId());
        });


        AllNotification.add(notification);

        Priority priority = notification.getPriority();
        notificationPriority.computeIfAbsent(priority, k -> new ArrayList<>()).add(notification);

        }


        public Optional<T> find(int id) {
            return AllNotification.stream().filter(n ->n.getId() == id).findFirst();
        }


        public List<T> get(Priority priority){
            List<T> getPrioritylist = notificationPriority.get(priority);
            if (getPrioritylist == null) {
                return Collections.emptyList();
            }
        else {
            return new ArrayList<>(getPrioritylist);
            }
        }


        public void SendALl(){
            Sendable.sendAll(AllNotification);
        }
}