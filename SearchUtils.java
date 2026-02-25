public class SearchUtils {

    //  Recherche linéaire par titre
    public static Book linearSearchByTitle(Book[] books, int count, String title) {
        for (int i = 0; i < count; i++) {
            if (books[i].getTitle().equalsIgnoreCase(title)) {
                return books[i];
            }
        }
        return null;
    }

    // Recherche linéaire par auteur
    public static Book linearSearchByAuthor(Book[] books, int count, String author) {
        for (int i = 0; i < count; i++) {
            if (books[i].getAuthor().equalsIgnoreCase(author)) {
                return books[i];
            }
        }
        return null;
    }

    //  Recherche linéaire par ISBN
    public static Book linearSearchByIsbn(Book[] books, int count, String isbn) {
        for (int i = 0; i < count; i++) {
            if (books[i].getIsbn().equals(isbn)) {
                return books[i];
            }
        }
        return null;
    }

    //  Recherche binaire par titre (tableau TRIÉ par titre)
    public static Book binarySearchByTitle(Book[] books, int count, String title) {

        int left = 0;
        int right = count - 1;

        while (left <= right) {

            int mid = (left + right) / 2;
            int compare = books[mid].getTitle().compareToIgnoreCase(title);

            if (compare == 0) {
                return books[mid];
            } else if (compare < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return null;
    }

    
}
