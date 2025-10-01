public class Document implements Cloneable {
    private final String id;
    private String content;

    public Document(String id, String content) {
        this.id = id; this.content = content;
    }

    public String getId() { return id; }
    public String getContent() { return content; }
    public void setContent(String c) { this.content = c; }

    @Override protected Document clone() throws CloneNotSupportedException {
        return (Document) super.clone(); // fields are immutable/strings
    }

    @Override public String toString() { return id + ": '" + content + "'"; }
}
