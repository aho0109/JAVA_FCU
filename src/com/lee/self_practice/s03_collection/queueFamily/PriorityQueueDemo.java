package com.lee.self_practice.s03_collection.queueFamily;

import java.util.AbstractQueue;
import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueDemo {
    public static void main(String[] args) {
        Queue<Integer> queue = new PriorityQueue<>();
        AbstractQueue<String> abstractQueue = new PriorityQueue<>();
        PriorityQueue<String> priorityQueue = new PriorityQueue<>();

//        priorityQueue.hashCode();
//        priorityQueue.remove();

        queue.add(99);
        queue.add(98);
        queue.add(97);
        queue.add(96);
        queue.add(95);
        queue.add(94);
        queue.add(1);
        queue.add(5);

        System.out.println();
        System.out.println(queue.toString());

        System.out.print("[");
        while (queue.poll() != null) {
            System.out.print(queue.poll() + ", ");
        }
        System.out.print("]");








    }
}
