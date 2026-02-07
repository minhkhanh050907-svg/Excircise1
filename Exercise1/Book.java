
package Exercise1;


import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
import java.text.ParseException;

// Lớp cha Book
public abstract class Book implements IBook {

    // Thuộc tính chung của sách
    private String bookId;
    private String publisher;
    private Date entryDate;
    private double unitPrice;
    private double quantity;

    public Book() {}

    // Getter Setter
    public String getBookId() {
        return bookId;
    }

    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public Date getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(Date entryDate) {
        this.entryDate = entryDate;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    // Hàm nhập thông tin sách
    @Override
    public void addBook() {
        try {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter book ID: ");
            bookId = sc.nextLine();

            System.out.print("Enter publisher: ");
            publisher = sc.nextLine();

            System.out.print("Enter unit price: ");
            unitPrice = sc.nextDouble();

            System.out.print("Enter quantity: ");
            quantity = sc.nextDouble();
            sc.nextLine(); // bỏ enter

            // nhập ngày theo dạng dd/MM/yyyy
            System.out.print("Enter entry date (dd/MM/yyyy): ");
            String dateStr = sc.nextLine();
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            entryDate = sdf.parse(dateStr);

        } catch (ParseException e) {
            System.out.println("Sai định dạng ngày!");
        }
    }

    // Hàm sửa sách theo id
    @Override
    public void updateBook(String id) {
        if (bookId.equals(id)) {
            try {
                Scanner sc = new Scanner(System.in);

                System.out.print("Enter new publisher: ");
                publisher = sc.nextLine();

                System.out.print("Enter new unit price: ");
                unitPrice = sc.nextDouble();

                System.out.print("Enter new quantity: ");
                quantity = sc.nextDouble();
                sc.nextLine();

                System.out.print("Enter new entry date (dd/MM/yyyy): ");
                String dateStr = sc.nextLine();
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                entryDate = sdf.parse(dateStr);

            } catch (ParseException e) {
                System.out.println("Sai định dạng ngày!");
            }
        }
    }

    // Hàm in thông tin sách
    @Override
    public void displayBook() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("ID: " + bookId
                + ", Publisher: " + publisher
                + ", Date: " + sdf.format(entryDate)
                + ", Price: " + unitPrice
                + ", Quantity: " + quantity);
    }
}


