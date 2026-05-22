import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();
        for (int i = 1; i <= 50; i++) {
            list.addFromBack(new Node(i));
        }
        System.out.println(list);
        list.clear();
        System.out.println(list);

    }
}
