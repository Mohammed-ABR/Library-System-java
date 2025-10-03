import java.util.*;

public class Library
{
    private Map<String, Book> books;
    private List<Member> members;

    public Library()
    {
        books = new HashMap<>();
        members = new ArrayList<>();
    }

    public void addBook(Book book)
    {
        books.put(book.getIsbn(), book);
    }

    public void removeBook(String isbn)
    {
        books.remove(isbn);
    }

    public Book searchBook(String title)
    {
        for (Book b : books.values())
        {
            if (b.getTitle().equalsIgnoreCase(title))
            {
                return b;
            }
        }

        return null;
    }

    public void addMember(Member member)
    {
        members.add(member);
    }

    public void listMembers()
    {
        for (Member m : members)
        {
            System.out.println(m);
        }
    }

    public void listBooks()
    {
        for (Book b : books.values())
        {
            System.out.println(b);
        }
    }
}