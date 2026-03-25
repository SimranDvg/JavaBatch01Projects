package CollectionFramwork.Queue;

import java.util.PriorityQueue;

public class PriorityQueueDemo
{
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.offer(10);
        pq.offer(50);
        pq.offer(20);
        pq.offer(40);
        pq.offer(30);

        //PriorityQueue
        // Priority of element will be decided as natural ordering which is
        // small element will be highest priority and highest priority element will be deleted first
        //heap datastructure (Advance topic of datastructure)
        System.out.println("Priority Queue" +pq);
        System.out.println("Priority Queue" +pq.peek());
        System.out.println("Priority Queue" +pq.poll());
        System.out.println("Priority Queue" +pq);
    }
}
