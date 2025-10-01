class Book {
    private final String title;
    private final String author;
    public Book(String title, String author) { this.title = title; this.author = author; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    @Override public String toString() { return '"' + title + '"' + " by " + author; }
}

class SciFiBook extends Book {
    private final String universe;
    public SciFiBook(String title, String author, String universe) {
        super(title, author);
        this.universe = universe;
    }
    public String getUniverse() { return universe; }
    @Override public String toString() { return super.toString() + " [" + universe + "]"; }
}

public class Library {
    public Book getBookById(int id) {
        return new Book("Generic Book #" + id, "Author" + id);
    }
}

class SciFiLibrary extends Library {
    @Override
    public SciFiBook getBookById(int id) { // covariant return type
        return new SciFiBook("SciFi Book #" + id, "SciAuthor" + id, "Galaxy-" + id);
    }
}
