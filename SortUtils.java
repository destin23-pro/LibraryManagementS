public class SortUtils {

    //  Bubble Sort par titre
    public static void bubbleSortByTitle(Book[] books, int count) {
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                if (books[j].getTitle().compareToIgnoreCase(books[j + 1].getTitle()) > 0) {
                    Book temp = books[j];
                    books[j] = books[j + 1];
                    books[j + 1] = temp;
                }
            }
        }
    }

    // Selection Sort par année de publication
    public static void selectionSortByYear(Book[] books, int count) {
        for (int i = 0; i < count - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < count; j++) {
                if (books[j].getPublicationYear() < books[minIndex].getPublicationYear()) {
                    minIndex = j;
                }
            }

            Book temp = books[minIndex];
            books[minIndex] = books[i];
            books[i] = temp;
        }
    }

    // Quick Sort par titre
    public static void quickSortByTitle(Book[] books, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(books, low, high);
            quickSortByTitle(books, low, pivotIndex - 1);
            quickSortByTitle(books, pivotIndex + 1, high);
        }
    }

    private static int partition(Book[] books, int low, int high) {
        Book pivot = books[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (books[j].getTitle().compareToIgnoreCase(pivot.getTitle()) <= 0) {
                i++;
                Book temp = books[i];
                books[i] = books[j];
                books[j] = temp;
            }
        }

        Book temp = books[i + 1];
        books[i + 1] = books[high];
        books[high] = temp;

        return i + 1;
    }
}

