package org.example;


import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> nums = new LinkedList<>();      //Doubly linkedlist
        //ArrayList good at get and set, bad at add and remove
        //LinkedList bad at get and set, good at add and remove
        //This class isn't on the final exam
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(4,0 );

        list.remove(2);

        System.out.println(list);

    }
}