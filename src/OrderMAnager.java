


import java.util.*;

public class OrderMAnager {

    private PriorityQueue<Order> orderQueue;

    public OrderMAnager() {
        orderQueue = new PriorityQueue<>(
                (o1, o2) -> {
                    if (o1.getPriority() != o2.getPriority()) {
                        return o1.getPriority() - o2.getPriority();
                    }
                    return o1.getTimestamp().compareTo(o2.getTimestamp());
                }
        );
    }

    public void addOrder(Order order) {
        orderQueue.offer(order);
    }

    public Order processOrder() {
        return orderQueue.poll();
    }

    public List<Order> getAllOrders() {
        return new ArrayList<>(orderQueue);
    }
}