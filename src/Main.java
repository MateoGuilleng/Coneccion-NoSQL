import com.mongodb.client.*;
import org.bson.Document;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {
    private static final String CONNECTION_STRING = "mongodb+srv://mmateoglln_db_user:6vruM6S9kg0cvxZH@cluster0.s5ttcsc.mongodb.net/";

    public static void main(String[] args) {


        try (MongoClient mongoClient = MongoClients.create(CONNECTION_STRING)) {
            System.out.println("Conexión exitosa a MongoDB!");

            MongoDatabase database = mongoClient.getDatabase("hostpital"); 
            MongoCollection<Document> collection = database.getCollection("pacientes"); 

            // CRUD Operations

            // 1. Create (Insert)
            System.out.println("\n--- Insertando documentos ---");
            Document doc1 = new Document("nombre", "Miguel Angel").append("edad", 45).append("diagnostico", "Gripe");
            Document doc2 = new Document("nombre", "Ariana Grande").append("edad", 30).append("diagnostico", "Fiebre");
            Document doc3 = new Document("nombre", "Luis Suarez").append("edad", 37).append("diagnostico", "Lesión de rodilla");
            Document doc4 = new Document("nombre", "Shakira Mebarak").append("edad", 47).append("diagnostico", "Dolor de garganta");
            collection.insertMany(Arrays.asList(doc1, doc2, doc3, doc4));
            System.out.println("Documentos insertados.");

            // 2. Read (Find)
            System.out.println("\n--- Encontrando documentos ---");
            for (Document doc : collection.find()) {
                System.out.println(doc.toJson());
            }

            // 3. Update
            System.out.println("\n--- Actualizando documento ---");
            collection.updateOne(new Document("nombre", "Miguel Angel"), new Document("$set", new Document("edad", 46).append("diagnostico", "Recuperado")));
            System.out.println("Documento de Miguel Angel actualizado.");

            // Verify update
            System.out.println("Documento de Miguel Angel después de la actualización:");
            System.out.println(collection.find(new Document("nombre", "Miguel Angel")).first().toJson());

            // 4. Delete
            System.out.println("\n--- Eliminando documento ---");
            collection.deleteOne(new Document("nombre", "Ariana Grande"));
            System.out.println("Documento de Ariana Grande eliminado.");

            // Verify delete
            System.out.println("Documentos restantes:");
            for (Document doc : collection.find()) {
                System.out.println(doc.toJson());
            }

        } catch (com.mongodb.MongoException e) {
            System.err.println("Error de MongoDB: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Ocurrió un error inesperado: " + e.getMessage());
        }
    }
}