public class Library {

    private Book[] books;
    private int Count;

    //constructeurs
    public Library(int capacity) {
        books = new Book[capacity];
        Count = 0;
    }

    //ajouter un livre
    public void addBook(Book book) {
        if (Count >= books.length) {
            System.out.println("Library is full. Cannot add more books.");
            return;
           
        } 
        books[Count] = book;
        Count++;
        System.out.println("Book added successfully. ");
    }

    //Afficher tous les livres
    public void displayBooks() {
        if (Count == 0) {
            System.out.println("No books in the library.");
            return;
        }
        for (int i = 0; i < Count; i++) {
            System.out.println(books[i]);
        }
    }

    //supprimer un livre par ISBN
    public void removeBook(String isbn) {
        if (Count == 0) {
            System.out.println("No books in the library to remove.");
            return;
        }

        for (int i = 0; i < Count; i++) {
            if (books[i].getIsbn().equals(isbn)) {
                //decaler les livres restants
                for (int j = i; j < Count - 1; j++) {
                    books[j] = books[j + 1];
                }
                books[Count - 1] = null;
                Count--;
                System.out.println("Book removed successfully.");
                return;
            }
        }

        System.out.println("Book with ISBN " + isbn + " not found.");
    }   

    //Mettre a jour un livre par ISBN
    public void updateBook(String isbn, String newTitle, String newAuthor, int newPublicationYear, String newGenre) {
        for (int i = 0; i < Count; i++) {
            if (books[i].getIsbn().equals(isbn)) {

                books[i].setTitle(newTitle);
                books[i].setAuthor(newAuthor);
                books[i].setPublicationYear(newPublicationYear);
                books[i].setGenre(newGenre);

                System.out.println("Book updated successfully.");
                return;
            }
        }
        System.out.println("Book with ISBN " + isbn + " not found.");
    }

    //getters pour recuperer le tableau (utile plus tard pour tri et recherche)
    public Book[] getBooks() {
        return books;
    }

    //Nombre reel de livres dans la bibliotheque
    public int getBookCount() {
        return Count;
    }

    public int getCount() {
        return Count;
    }

    public void removeBookByIsbn(String isbn) {
        for (int i = 0; i < Count; i++) {
            if (books[i].getIsbn().equals(isbn)) {
                // Shift books to fill the gap
                for (int j = i; j < Count - 1; j++) {
                    books[j] = books[j + 1];
                }
                books[Count - 1] = null; // Clear the last book
                Count--;
                System.out.println("Book with ISBN " + isbn + " removed successfully.");
                return;
            }
        }
        System.out.println("Book with ISBN " + isbn + " not found.");
    }
}
