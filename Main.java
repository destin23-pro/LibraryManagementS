import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Library library = new Library(100);
        ActivityStack activityStack = new ActivityStack();

        int choice;

        do {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add a book");
            System.out.println("2. Remove a book");
            System.out.println("3. Display all books");
            System.out.println("4. Search a book");
            System.out.println("5. Sort books");
            System.out.println("6. View recent activities");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (choice) {

                case 1: // Add book
                    System.out.print("Title: ");
                    String title = scanner.nextLine();

                    System.out.print("Author: ");
                    String author = scanner.nextLine();

                    System.out.print("ISBN: ");
                    String isbn = scanner.nextLine();

                    System.out.print("Publication Year: ");
                    int year = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Genre: ");
                    String genre = scanner.nextLine();

                    Book book = new Book(title, author, isbn, year, genre);
                    library.addBook(book);
                    activityStack.push("Added book: " + title);
                    break;

                case 2: // Remove book
                    System.out.print("Enter ISBN to remove: ");
                    String removeIsbn = scanner.nextLine();
                    library.removeBookByIsbn(removeIsbn);
                    activityStack.push("Removed book ISBN: " + removeIsbn);
                    break;

                case 3: // Display books
                    library.displayBooks();
                    break;

                case 4: // Search book
                    System.out.println("Search by:");
                    System.out.println("1. Title");
                    System.out.println("2. Author");
                    System.out.println("3. ISBN");
                    System.out.print("Choice: ");
                    int searchChoice = scanner.nextInt();
                    scanner.nextLine();

                    Book found = null;

                    if (searchChoice == 1) {
                        System.out.print("Enter title: ");
                        String searchTitle = scanner.nextLine();
                        found = SearchUtils.linearSearchByTitle(
                                library.getBooks(),
                                library.getCount(),
                                searchTitle
                        );
                        activityStack.push("Searched book by title: " + searchTitle);

                    } else if (searchChoice == 2) {
                        System.out.print("Enter author: ");
                        String searchAuthor = scanner.nextLine();
                        found = SearchUtils.linearSearchByAuthor(
                                library.getBooks(),
                                library.getCount(),
                                searchAuthor
                        );
                        activityStack.push("Searched book by author: " + searchAuthor);

                    } else if (searchChoice == 3) {
                        System.out.print("Enter ISBN: ");
                        String searchIsbn = scanner.nextLine();
                        found = SearchUtils.linearSearchByIsbn(
                                library.getBooks(),
                                library.getCount(),
                                searchIsbn
                        );
                        activityStack.push("Searched book by ISBN: " + searchIsbn);
                    }

                    if (found != null) {
                        System.out.println("Book found:");
                        System.out.println(found);
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case 5: // Sort books
                    System.out.println("Sort by:");
                    System.out.println("1. Title (Bubble Sort)");
                    System.out.println("2. Publication Year (Selection Sort)");
                    System.out.println("3. Title (Quick Sort)");
                    System.out.print("Choice: ");
                    int sortChoice = scanner.nextInt();
                    scanner.nextLine();

                    if (sortChoice == 1) {
                        SortUtils.bubbleSortByTitle(
                                library.getBooks(),
                                library.getCount()
                        );
                        activityStack.push("Sorted books by title (Bubble Sort)");

                    } else if (sortChoice == 2) {
                        SortUtils.selectionSortByYear(
                                library.getBooks(),
                                library.getCount()
                        );
                        activityStack.push("Sorted books by year (Selection Sort)");

                    } else if (sortChoice == 3) {
                        SortUtils.quickSortByTitle(
                                library.getBooks(),
                                0,
                                library.getCount() - 1
                        );
                        activityStack.push("Sorted books by title (Quick Sort)");
                    }

                    System.out.println("Books sorted successfully.");
                    break;

                case 6: // Activities
                    activityStack.displayActivities();
                    break;

                case 0:
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);

        scanner.close();
    }
}
