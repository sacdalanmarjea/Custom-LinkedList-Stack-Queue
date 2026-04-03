/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author eisse
 */
import java.util.Scanner;
public class LinkyList {

    Node head;

    public void addAtBeginning(int newData) {
        Node newNode = new Node(newData);
        newNode.next = head;
        head = newNode;
    }

    public void printNormal() {
        Node currentNode = head;
        System.out.print("Normal Print ");
        while (currentNode != null) {
            System.out.print(currentNode.data + "->");
            currentNode = currentNode.next;
        }
        System.out.print("Null");
    }

    public void printReverse(Node node) {
        if (node == null) {
            return;
        }
        printReverse(node.next);
        System.out.print(node.data + "->");
    }

    public void addFirst(int newData) {
        Node newNode = new Node(newData);
        newNode.next = head;
        head = newNode;
    }

    public void addLast(int newData) {
        Node newNode = new Node(newData);
        if (head == null) {
            head = newNode;
            return;
        }
        Node last = head;
        while (last.next != null) {
            last = last.next;
        }
        last.next = newNode;
    }

    public void insertAt(int index, int newData) {
        if (index < 0) {
            System.out.println("Invalid index");
            return;
        }
        if (index == 0) {
            addFirst(newData);
            return;
        }
        Node newNode = new Node(newData);
        Node current = head;
        int currentIndex = 0;
        while (current != null && currentIndex < index - 1) {
            current = current.next;
            currentIndex++;
        }

        if (current == null) {
            System.out.println("Invalid index");
            return;
        }
        newNode.next = current.next;
        current.next = newNode;
    }

    public void removeFirst() {
        if (head == null) {
            System.out.println("The list is Empty. Nothing to remove");
            return;
        }
        head = head.next;
    }

    public void removeLast() {
        if (head == null) {
            System.out.println("The list is Empty. Nothing to remove");
            return;
        }
        if (head.next == null) {
            head = null;
            return;
        }
        Node current = head;
        while (current.next.next != null) {
            current = current.next;
        }
        current.next = null;
    }

    public void removeValue(int valueToRemove) {
        if (head == null) {
            System.out.println("The list is Empty. Nothing to remove");
            return;
        }
        if (head.data == valueToRemove) {
            head = head.next;
            return;
        }

        Node current = head;
        while (current.next != null && current.next.data != valueToRemove) {
            current = current.next;
        }
        if (current.next != null) {
            current.next = current.next.next;
        } else {
            System.out.println("Value not found in the list");
        }
    }

    public void getFirst() {
        Node first = head;

        while (first != null) {
            System.out.print("Get First: " + first.data);
            return;
        }
    }

    public void getLast() {
        if (head == null) {
            System.out.println("List  is empty");
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        System.out.print("Get Last: " + current.data);
        return;

    }

    public void get(int getValue) {
        if (head == null) {
            System.out.println("List  is empty");
        }

        Node current = head;
        int count = 0;

        while (current != null && count < getValue) {
            current = current.next;
            count++;
        }

        System.out.println("The value that you select: " + current.data);
    }

    public void clear() {
        this.head = null;
    }

    public void isEmpty() {
        if (head == null) {
            System.out.println("True");
            return;
        } else {
            System.out.println("False");
        }
    }

    public void push(int newData) {
        Node newNode = new Node(newData);
        newNode.next = head;
        head = newNode;
    }

    public void pop() {
        if (head == null) {
            System.out.println("The list is Empty. Nothing to remove");
            return;
        }
        head = head.next;
    }

    public void offer(int newData) {
        Node newNode = new Node(newData);
        newNode.next = head;
        head = newNode;
    }

    public void Poll() {
        if (head == null) {
            System.out.println("The list is Empty. Nothing to remove");
            return;
        }
        head = head.next;
    }

    public static void main(String[] args) {
        LinkyList list = new LinkyList();
        Scanner scan = new Scanner(System.in);

        System.out.println("---- INPUT 3 NUMBERS ----");
        System.out.print("Enter a 1st number: ");
        int num1 = scan.nextInt();
        list.addAtBeginning(num1);
        System.out.print("Enter a 2nd number: ");
        int num2 = scan.nextInt();
        list.addAtBeginning(num2);
        System.out.print("Enter a 3rd number: ");
        int num3 = scan.nextInt();
        list.addAtBeginning(num3);
        list.printNormal();

        System.out.println();
        System.out.println();
        System.out.println("---- ADD FIRST ----");
        System.out.print("Enter a 1st number: ");
        int addFirst = scan.nextInt();
        list.addFirst(addFirst);
        list.printNormal();

        System.out.println();
        System.out.println();
        System.out.println("---- ADD LAST ----");
        System.out.print("Enter a 1st number: ");
        int addLast = scan.nextInt();
        list.addLast(addLast);
        list.printNormal();

        System.out.println();
        System.out.println();
        System.out.println("---- INSERT AT ----");
        System.out.print("Insert a value: ");
        int insertVal = scan.nextInt();
        System.out.print("Select a index: ");
        int index = scan.nextInt();
        list.insertAt(index, insertVal);
        list.printNormal();

        System.out.println();
        System.out.println("THIS IS THE TEST TO REMOVE FIRST and LAST METHOD");
        System.out.println();
        System.out.println("---- REMOVE FIRST ----");
        list.removeFirst();
        list.printNormal();

        System.out.println();
        System.out.println();
        System.out.println("---- REMOVE LAST ----");
        list.removeLast();
        list.printNormal();

        System.out.println();
        System.out.println();
        System.out.println("---- REMOVE VALUE ----");
        System.out.print("Remove a value: ");
        int removeVal = scan.nextInt();
        list.removeValue(removeVal);
        list.printNormal();
        
        System.out.println();
        System.out.println();
        System.out.println("---- THIS IS THE METHOD OF CLEAR ----");
        list.clear();
        list.printNormal();
        System.out.println();

        
        System.out.println("---- INPUT 3 NUMBERS ----");
        System.out.print("Enter a 1st number: ");
        int n1 = scan.nextInt();
        list.addAtBeginning(n1);
        System.out.print("Enter a 2nd number: ");
        int n2 = scan.nextInt();
        list.addAtBeginning(n2);
        System.out.print("Enter a 3rd number: ");
        int n3 = scan.nextInt();
        list.addAtBeginning(n3);
        list.printNormal();

        System.out.println();
        System.out.println("THIS IS THE TEST TO GET FIRST and LAST METHOD");
        System.out.println();
        System.out.println("---- GET FIRST ----");
        list.getFirst();

        System.out.println();
        System.out.println();
        System.out.println("---- GET LAST ----");
        list.getLast();

        System.out.println();
        System.out.println();
        System.out.println("---- GET VALUE ----");
        list.printNormal();
        System.out.print("Choose what index do you want: ");
        int getVal = scan.nextInt();
        list.get(getVal);


        System.out.println();
        System.out.println();
        System.out.println("---- PUSH STACK ----");
        System.out.print("Input a number: ");
        int push = scan.nextInt();
        list.push(push);
        list.printNormal();

        System.out.println();
        System.out.println();
        System.out.println("THIS IS THE TEST TO PRINT THE POP STACK");
        System.out.println();
        System.out.println("---- POP STACK ----");
        list.pop();
        list.printNormal();
        
        System.out.println();
        System.out.println("THIS IS THE TEST TO KNOW IF IT'S EMPTY OR NOT");
        System.out.println();
        System.out.println("---- IS EMPTY ----");
        System.out.print("Is your list are empty?: ");
        list.isEmpty();

        System.out.println();
        System.out.println();
        System.out.println("---- OFFER QUEUE ----");
        System.out.print("Input a number: ");
        int queue = scan.nextInt();
        list.offer(queue);
        list.printNormal();

        System.out.println();
        System.out.println();
        System.out.println("THIS IS THE TEST TO PRINT THE POLL QUEUE");
        System.out.println();
        System.out.println("---- POLL QUEUE ----");
        list.Poll();
        list.printNormal();
        System.out.println();
        

        System.out.println();
        System.out.println();
        System.out.println("---- PRINT REVERSE ----");
        list.printReverse(list.head);

    }
}
