public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        // Add books
        library.addBook(new Book("111", "Java Basics", "James"));
        library.addBook(new Book("222", "OOP Concepts", "Robert"));
        library.addBook(new Book("333", "Data Structures", "Alice"));

        // Add members
        library.addMember(new StudentMember("S1", "Mohammed"));
        library.addMember(new TeacherMember("T1", "Dr. Sam"));

        // List all books
        System.out.println("Books in library:");
        library.listBooks();

        // Search for a book
        System.out.println("\nSearch result:");
        Book found = library.searchBook("OOP Concepts");
        if (found != null) {
            System.out.println(found);
        } else {
            System.out.println("Book not found.");
        }

        // List members
        System.out.println("\nLibrary Members:");
        library.listMembers();
    }
}