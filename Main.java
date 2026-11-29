
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BookDAO dao = new BookDAO();

        dao.loadBooks();

        int choice;

        do {
            System.out.println("\n===== LIBRARY BOOK MANAGEMENT =====");
            System.out.println("1. Display All Books");
            System.out.println("2. Display Unique Authors");
            System.out.println("3. Search Book by ID");
            System.out.println("4. Display Books by Category");
            System.out.println("5. Update Available Copies");
            System.out.println("6. Delete Book");
            System.out.println("7. Display Total Books");
            System.out.println("8. Insert New Book");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    dao.displayBooks();
                    break;

                case 2:
                    dao.displayAuthors();
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    dao.searchBook(id);
                    break;

                case 4:
                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();
                    dao.displayByCategory(category);
                    break;

                case 5:
                    System.out.print("Enter Book ID: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter New Available Copies: ");
                    int copies = sc.nextInt();

                    dao.updateCopies(updateId, copies);
                    break;

                case 6:
                    System.out.print("Enter Book ID to Delete: ");
                    int deleteId = sc.nextInt();

                    dao.deleteBook(deleteId);
                    break;

                case 7:
                    System.out.println("Total Books: " + dao.bookList.size());
                    break;

                case 8:
                    System.out.print("Enter Book ID: ");
                    int newId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Category: ");
                    String newCategory = sc.nextLine();

                    System.out.print("Enter Available Copies: ");
                    int newCopies = sc.nextInt();

                    Book book = new Book(
                        newId, name, author, newCategory, newCopies
                    );

                    dao.insertBook(book);
                    break;

                case 9:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 9);

        sc.close();
    }
}