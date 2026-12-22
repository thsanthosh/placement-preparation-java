
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        next = null;
    }
}

class P01 {
    Node head;

    void insertAtBegin(int value) {
        Node newNode = new Node(value);
        newNode.next = head;
        head = newNode;
    }

    void insertAtEnd(int value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;

    }

    void insertAtPosition(int pos, int value) {
        Node temp1 = head;
        int count = 0;
        while (temp1 != null) {
            temp1 = temp1.next;
            count++;
        }
        if (pos < 0 || count < pos) {
            System.out.println("Invalid Position");
            return;
        }
        Node temp = head;
        Node newNode = new Node(value);
        if (pos == 0) {
            newNode.next = head;
            head = newNode;
            return;
        }

        for (int i = 1; i < pos; i++) {
            temp = temp.next;
        }
        newNode.next = temp.next;
        temp.next = newNode;

    }

    void insertbeforevalue(int pos, int value) {
        Node temp1 = head;
        int count = 0;
        boolean flag = false;
        while (temp1 != null) {
            if (pos == temp1.data) {
                flag = true;
                break;
            }
            temp1 = temp1.next;
            count++;
        }
        if (flag == false) {
            System.out.println("Invaild Value");
            return;
        }
        Node temp = head;
        Node newNode = new Node(value);
        if (head.data == pos) {
            newNode.next = head;
            head = newNode;
            return;
        }
        for (int i = 1; i < count; i++) {
            temp = temp.next;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }

    void deleteAtBegin() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        head = head.next;
    }
    // delete the element at last

    void deleteAtEnd() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
    }

    void deleteAtposition(int pos) {
        Node temp1 = head;
        int count = 0;
        while (temp1 != null) {
            temp1 = temp1.next;
            count++;
        }
        if (pos < 0 || count <= pos) {
            System.out.println("Invaild Position");
            return;
        }
        Node temp = head;
        if (pos == 0) {
            head = head.next;
            return;
        }

        for (int i = 1; i < pos; i++) {
            temp = temp.next;
        }
        temp.next = temp.next.next;

    }

    void display() {
        if (head == null) {
            System.out.println("List is Empty");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        P01 list = new P01();

        // Insert at Beginning
        list.insertAtBegin(10);
        list.display();

        list.insertAtBegin(20);
        list.insertAtBegin(21);

        // Insert at End
        list.insertAtEnd(30);

        // Insert at Position
        list.insertAtPosition(4, 15);

        // Display
        System.out.println("After Insertion:");
        list.display();

        // Insert Before Given Value
        list.insertbeforevalue(30, 25);

        System.out.println("After Insert Before 30:");
        list.display();

        // Delete at Beginning
        list.deleteAtBegin();

        System.out.println("After Delete at Beginning:");
        list.display();

        // Delete at End
        list.deleteAtEnd();

        System.out.println("After Delete at End:");
        list.display();

        // Delete at Position
        list.deleteAtposition(1);

        System.out.println("After Delete at Position 1:");
        list.display();
    }
}