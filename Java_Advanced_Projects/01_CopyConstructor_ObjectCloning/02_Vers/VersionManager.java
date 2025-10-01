import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class VersionManager {
    private final List<Document> versions = new ArrayList<>();

    public Document addVersion(Document doc) throws CloneNotSupportedException {
        Document snapshot = doc.clone(); // preserve original
        versions.add(snapshot);
        return snapshot;
    }

    public List<Document> history() {
        return Collections.unmodifiableList(versions);
    }
}
