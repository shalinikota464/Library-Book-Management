
import java.sql.*;
import java.util.ArrayList;
import java.util.HashSet;

public class BookDAO {

    ArrayList<Book> bookList = new ArrayList<>();
    HashSet<String> authorSet = new HashSet<>();

    // 1. Retrieve all books from MySQL
    public void loadBooks() {

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM books";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            bookList.clear();
            authorSet.clear();

            while (rs.next()) {

                int id = rs.getInt("book_id");
                String name = rs.getString("book_name");
                String author = rs.getString("author");
                String category = rs.getString("category");
                int copies = rs.getInt("available_copies");

                Book book = new Book(id, name, author, category, copies);

                bookList.add(book);
                authorSet.add(author);
            }

            con.close();

            System.out.println("Books loaded successfully!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // 2. Display all books
    public void displayBooks() {

        System.out.println("\nID | Book Name | Author | Category | Copies");

        for (Book book : bookList) {
            book.displayBook();
        }
    }

    // 3. Display unique authors
    public void displayAuthors() {

        System.out.println("\nUnique Authors:");

        for (String author : authorSet) {
            System.out.println(author);
        }

        System.out.println("Total Unique Authors: " + authorSet.size());
    }

    // 4. Search book using ID
    public void searchBook(int id) {

        boolean found = false;

        for (Book book : bookList) {

            if (book.getBookId() == id) {
                book.displayBook();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Book not found!");
        }
    }

    // 5. Display books by category
    public void displayByCategory(String category) {

        boolean found = false;

        System.out.println("\nBooks in " + category + " category:");

        for (Book book : bookList) {

            if (book.getCategory().equalsIgnoreCase(category)) {
                book.displayBook();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found in this category!");
        }
    }

    // 6. Update available copies in MySQL and ArrayList
    public void updateCopies(int id, int copies) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "UPDATE books SET available_copies = ? WHERE book_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, copies);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                for (Book book : bookList) {

                    if (book.getBookId() == id) {
                        book.setAvailableCopies(copies);
                        break;
                    }
                }

                System.out.println("Available copies updated successfully!");

            } else {
                System.out.println("Book ID not found!");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // 7. Delete book from MySQL and ArrayList
    public void deleteBook(int id) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "DELETE FROM books WHERE book_id = ?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                for (int i = 0; i < bookList.size(); i++) {

                    if (bookList.get(i).getBookId() == id) {
                        bookList.remove(i);
                        break;
                    }
                }

                // Rebuild HashSet so authors are removed
                // only when no remaining book uses them.
                authorSet.clear();

                for (Book book : bookList) {
                    authorSet.add(book.getAuthor());
                }

                System.out.println("Book deleted successfully!");

            } else {
                System.out.println("Book ID not found!");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // 8. Insert a new book into MySQL and collections
    public void insertBook(Book book) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO books VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, book.getBookId());
            ps.setString(2, book.getBookName());
            ps.setString(3, book.getAuthor());
            ps.setString(4, book.getCategory());
            ps.setInt(5, book.getAvailableCopies());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                bookList.add(book);
                authorSet.add(book.getAuthor());

                System.out.println("Book inserted successfully!");

            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}