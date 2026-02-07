
package Exercise1;

import java.util.Scanner;

// Lớp ReferenceBook kế thừa Book
public class ReferenceBook extends Book {

   
    private double tax;

    public ReferenceBook() {}

    
    @Override
    public void addBook() {
        super.addBook();

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter tax: ");
        tax = sc.nextDouble();
    }

    // Sửa ReferenceBook
    @Override
    public void updateBook(String id) {
        if (getBookId().equals(id)) {
            super.updateBook(id);

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter new tax: ");
            tax = sc.nextDouble();
        }
    }

    // In ReferenceBook
    @Override
    public void displayBook() {
        super.displayBook();
        System.out.println("Tax: " + tax);
    }
}

