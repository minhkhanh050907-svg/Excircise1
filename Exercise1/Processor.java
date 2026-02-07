package Exercise1;

import java.util.Scanner;

// Class chạy chương trình
public class Processor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookList bl = new BookList();

        while (true) {
            // menu
            System.out.println("\n1. Add book");
            System.out.println("2. Update book");
            System.out.println("3. Delete book");
            System.out.println("4. Find book");
            System.out.println("5. Display all");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("1. TextBook");
                    System.out.println("2. ReferenceBook");
                    System.out.print("Choose type: ");
                    int type = sc.nextInt();
                    sc.nextLine();

                    if (type == 1) {
                        TextBook tb = new TextBook();
                        bl.addBook(tb);
                    } else if (type == 2) {
                        ReferenceBook rb = new ReferenceBook();
                        bl.addBook(rb);
                    }
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    String upId = sc.nextLine();
                    bl.updateBook(upId);
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    String delId = sc.nextLine();
                    bl.deleteBookById(delId);
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    String findId = sc.nextLine();
                    Book b = bl.findBookById(findId);
                    if (b != null) {
                        b.displayBook();
                    } else {
                        System.out.println("Not found!");
                    }
                    break;

                case 5:
                    bl.displayAllBooks();
                    break;

                case 0:
                    System.out.println("Exit!");
                    return;

                default:
                    System.out.println("Wrong!");
            }
        }
    }
}

