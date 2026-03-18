package org.example;

//E: Element    collection
//T: Type       most popular
//K: Key
//V: Value
public class SinglyLinkedList<E>{
    private int size;       // initially = 0
    private Node start;

    public SinglyLinkedList() {
        this.size = 0;
        this.start = null;
    }

    public void add(E value) {
        Node node = new Node(value);
        if(size++ == 0) {
            start = node;
        } else {
            Node temp = start;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = node;
        }
    }

    public void add(int idx, E value) {
        if(idx < 0 || idx > size) {
            throw new IndexOutOfBoundsException();
        }

        Node node = new Node(value);
        if (size == 0) {
            add(value);
        } else {
            if (idx == 0) {
                node.next = start;
                start=node;

            }else if (idx == size) {
                add(value);
            } else {
                Node temp =start;
                for( int i = 0; i < idx - 1; i++) {
                    temp = temp.next;
                }
                node.next = temp.next;
                temp.next = node;

            }
        }
    }

    public E get(int idx) {
        if (idx < 0 || idx >= size) {
            throw new IndexOutOfBoundsException(idx);
        }
        Node temp = start;
        for(int i = 0; i < idx; i++) {
            temp = temp.next;
        }
        return temp.value;
    }

    public E set(int idx, E value) {
        if (idx < 0 || idx > size) {
            throw new IndexOutOfBoundsException();
        }
        Node temp = start;
        for(int i = 0; i < idx; i++) {
            temp=temp.next;
        }
        E oriValue = temp.value;
        temp.value = value;
        return oriValue;
    }

    public E remove(int idx) {
        if (idx < 0 || idx >= size) {
            throw new IndexOutOfBoundsException();
        }
        E oriValue;
        if(size -- == 1) {
            oriValue = start.value;
            start = null;
        }else {
            if (idx == 0) {
                oriValue = start.value;
                start = start.next;
            }else if (idx == size -1) {
                Node temp = start;
                for(int i = 0; i < idx - 1; i++) {
                    temp = temp.next;
                }
                oriValue = temp.next.value;
                temp.next = null;
            }else {
                Node temp = start;
                for (int i = 0; i < idx - 1; i++) {
                    temp = temp.next;
                }
                oriValue = temp.next.value;
                temp.next = temp.next.next;

            }

        }
        return oriValue;
    }

    public void remove(E value) {
        if(start.value.equals(value)) {
            if(size--  == 1) {
                start = null;
            } else {
                start= start.next  ;
            }
        }
        Node temp = start;

        for ( int i = 0; i < size; i++) {
            if(temp.next.value.equals(value)){
                temp.next = temp.next.next;
                return;
            }
        }
    }

    @Override
    public String toString() {
        // if the size = 0
        if (size == 0) {
            return "[]";
        } else {
            //iterate through the list
            String str = "[";
            Node temp = start;
            for(int i = 0; i < size; i++) {
                str += temp.value;
                str += (i < size -1) ? "," : "]";
                temp = temp.next;
            }
            return str;
        }

    }

    //basic unit for list
    private class Node {
        private E value;
        private Node next;

        public Node(E value) {
            this.value = value;
        }

    }

}
