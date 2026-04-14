package practice0;

import java.util.HashSet;

public class Folder extends Document {
    private HashSet<Document> documents;

    public Folder(String title, long size, Extension extension) {
        super(title, size, extension);
        this.documents = new HashSet<>();
    }

    public void addDocument(Document doc) {
        documents.add(doc); 
    }

    public HashSet<Document> getDocuments() {
        return documents;
    }

    public static void main(String[] args) {
        Document d1 = new Document("lab7", 200, Extension.DOC);
        Folder f = new Folder("labs", 0, Extension.DOC);

        f.addDocument(d1);
        

        System.out.println("Folder contains: ");
        for (Document doc : f.getDocuments()) {
            System.out.println(doc.getTitle() + " (" + doc.getExtension() + ")");
        }
    }
}