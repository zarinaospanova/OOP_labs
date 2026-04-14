package practice0;

public class Document {
    private String title;
    private long size;
    private Extension extension;

    public Document(String title, long size, Extension extension) {
        this.title = title;
        this.size = size;
        this.extension = extension;
    }

    public String getTitle() {
        return title;
    }

    public long getSize() {
        return size;
    }

    public Extension getExtension() {
        return extension;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Document)) return false;
        Document other = (Document) obj;
        return title.equals(other.title) &&
               size == other.size &&
               extension == other.extension;
    }

    @Override
    public int hashCode() {
        return title.hashCode() * 31 + Long.hashCode(size) + extension.hashCode();
    }
}