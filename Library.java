class Library {
    String[] books;
    boolean[] issued;
    int count;

    // Constructor
    Library(int size) {
        books = new String[size];
        issued = new boolean[size];
        count = 0;
    }

    // Add book
    void addBook(String bookName) {
        if (count < books.length) {
            books[count] = bookName;
            issued[count] = false;
            count++;
            System.out.println("Book added successfully!");
        } else {
            System.out.println("Library is full!");
        }
    }

    // Display books
    void displayBooks() {
        System.out.println("\nAvailable Books:");
        for (int i = 0; i < count; i++) {
            if (!issued[i]) {
                System.out.println("- " + books[i]);
            }
        }
    }

    // Issue book
    void issueBook(String bookName) {
        for (int i = 0; i < count; i++) {
            if (books[i].equalsIgnoreCase(bookName) && !issued[i]) {
                issued[i] = true;
                System.out.println("Book issued successfully!");
                return;
            }
        }
        System.out.println("Book not available!");
    }

    // Return book
    void returnBook(String bookName) {
        for (int i = 0; i < count; i++) {
            if (books[i].equalsIgnoreCase(bookName) && issued[i]) {
                issued[i] = false;
                System.out.println("Book returned successfully!");
                return;
            }
        }
        System.out.println("Invalid book return!");
    }
}
