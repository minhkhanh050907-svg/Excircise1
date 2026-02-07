package Exercise1;

import java.util.ArrayList;

// Lớp quản lý danh sách sách
public class BookList {

    private ArrayList<Book> list = new ArrayList<>();

    // Thêm sách
    public void addBook(Book b) {
        b.addBook();     // nhập sách
        list.add(b);    // thêm vào list
        System.out.println("Added!");
    }

    // Sửa sách
    public void updateBook(String id) {
        for (Book b : list) {
            if (b.getBookId().equals(id)) {
                b.updateBook(id);
                System.out.println("Updated!");
                return;
            }
        }
        System.out.println("Not found!");
    }

    // Xóa sách
    public void deleteBookById(String id) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getBookId().equals(id)) {
                list.remove(i);
                System.out.println("Deleted!");
                return;
            }
        }
        System.out.println("Not found!");
    }

    // Tìm sách
    public Book findBookById(String id) {
        for (Book b : list) {
            if (b.getBookId().equals(id)) {
                return b;
            }
        }
        return null;
    }

    // In danh sách
    public void displayAllBooks() {
        if (list.isEmpty()) {
            System.out.println("List empty!");
        } else {
            for (Book b : list) {
                b.displayBook();
            }
        }
    }
}

