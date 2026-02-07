
package Exercise1;

import java.util.Scanner;

// Lớp TextBook kế thừa Book
public class TextBook extends Book {

 
    private String status;

    public TextBook() {}

    
    @Override
    public void addBook() {
        super.addBook(); // gọi hàm của Book

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter status: ");
        status = sc.nextLine();
    }

    // Sửa TextBook
    @Override
    public void updateBook(String id) {
        if (getBookId().equals(id)) {
            super.updateBook(id);

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter new status: ");
            status = sc.nextLine();
        }
    }

    
    @Override
    public void displayBook() {
        super.displayBook();
        System.out.println("Status: " + status);
    }
}

