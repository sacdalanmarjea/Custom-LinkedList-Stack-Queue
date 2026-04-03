/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author eisse
 */
import java.util.Scanner;
public class LinkyListString {
    NodeString head;
    
    public void add(String newData) {
        NodeString newNode = new NodeString(newData);
        newNode.next = head;
        head = newNode;
    }

    public void printNormal() {
        NodeString currentNode = head;
        System.out.print("Normal Print ");
        while (currentNode != null) {
            System.out.print(currentNode.data + "->");
            currentNode = currentNode.next;
        }
        System.out.print("Null");
    }

    public void printReverse(NodeString nodestring) {
        if (nodestring == null) {
            return;
        }
        printReverse(nodestring.next);
        System.out.print(nodestring.data + "->");
    }

    public void addFirst(String newData) {
        NodeString newNode = new NodeString(newData);
        newNode.next = head;
        head = newNode;
    }

    public void addLast(String newData) {
        NodeString newNode = new NodeString(newData);
        if (head == null) {
            head = newNode;
            return;
        }
        NodeString last = head;
        while (last.next != null) {
            last = last.next;
        }
        last.next = newNode;
    }

    public void insertAt(int index, String newData) {
        if (index < 0) {
            System.out.println("Invalid index");
            return;
        }
        if (index == 0) {
            addFirst(newData);
            return;
        }
        NodeString newNode = new NodeString(newData);
        NodeString current = head;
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
        NodeString current = head;
        while (current.next.next != null) {
            current = current.next;
        }
        current.next = null;
    }

    public void removeValue(String valueToRemove) {
        if (head == null) {
            System.out.println("The list is Empty. Nothing to remove");
            return;
        }
        if (head.data.equals(valueToRemove)) {
            head = head.next;
            return;
        }
        NodeString current = head;
        while (current.next != null && !current.next.data.equals(valueToRemove)) {
            current = current.next;
        }
        if (current.next != null) {
            current.next = current.next.next;
        } else {
            System.out.println("Value not found in the list");
        }
    }

    public void getFirst() {
        NodeString first = head;

        while (first != null) {
            System.out.print("Get First: " + first.data);
            return;
        }
    }

    public void getLast() {
        if (head == null) {
            System.out.println("List  is empty");
        }
        NodeString current = head;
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

        NodeString current = head;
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

    public void push(String newData) {
        NodeString newNode = new NodeString(newData);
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

    public void offer(String newData) {
        NodeString newNode = new NodeString(newData);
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
        LinkyListString list = new LinkyListString();
        Scanner scan = new Scanner(System.in);

        System.out.println("---- INPUT 3 NAMES ----");
        System.out.print("Enter a 1st name: ");
        String n1 = scan.nextLine();
        list.add(n1);
        System.out.print("Enter a 2nd name: ");
        String n2 = scan.nextLine();
        list.add(n2);
        System.out.print("Enter a 3rd name: ");
        String n3 = scan.nextLine();
        list.add(n3);
        list.printNormal();

        System.out.println();
        System.out.println();
        System.out.println("---- ADD FIRST ----");
        System.out.print("Enter a 1st name: ");
        String addFirst = scan.nextLine();
        list.addFirst(addFirst);
        list.printNormal();

        System.out.println();
        System.out.println();
        System.out.println("---- ADD LAST ----");
        System.out.print("Enter a last name: ");
        String addLast = scan.nextLine();
        list.addLast(addLast);
        list.printNormal();

        System.out.println();
        System.out.println();
        System.out.println("---- INSERT AT ----");
        System.out.print("Insert a name:: ");
        String insertVal = scan.nextLine();
        System.out.print("Select a index: ");
        int index = scan.nextInt();
        scan.nextLine();
        list.insertAt(index, insertVal);
        list.printNormal();
        System.out.println();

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
        String removeVal = scan.nextLine();
        list.removeValue(removeVal);
        list.printNormal();
        System.out.println();
        
        System.out.println(); // clear
        System.out.println("---- THIS IS THE CLEAR METHOD----");
        list.clear();
        list.printNormal();
        System.out.println();
        
        
        System.out.println("---- INPUT 3 NAMES ----");
        System.out.print("Enter a 1st name: ");
        String nm1 = scan.nextLine();
        list.add(nm1);
        System.out.print("Enter a 2nd name: ");
        String nm2 = scan.nextLine();
        list.add(nm2);
        System.out.print("Enter a 3rd name: ");
        String nm3 = scan.nextLine();
        list.add(nm3);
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
        System.out.println();
        System.out.print("Choose what index do you want: ");
        int getVal = scan.nextInt();
        scan.nextLine();
        list.get(getVal);

        
        System.out.println();
        System.out.println();
        System.out.println("---- PUSH STACK ----");
        System.out.print("Input a name: ");
        String push = scan.nextLine();
        list.push(push);
        list.printNormal();

        System.out.println();
        System.out.println(); // pop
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
        System.out.print("Input a name: ");
        String queue = scan.nextLine();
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
