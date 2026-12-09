/*
 * Serialization: convert an object to bytes (to save in a file / send over the network)
 * and back (deserialization).
 *   - class must implement Serializable (a marker interface)
 *   - transient fields are skipped
 *   - static fields belong to the class, not the object -> not serialized
 *   - serialVersionUID guards against incompatible class versions
 */
import java.io.*;

public class SerializationDemo {

    static class User implements Serializable {
        private static final long serialVersionUID = 1L;   // version of this class's serialized form
        static String company = "Acme";                    // static -> not part of the object
        private final String username;
        private transient String password;                 // transient -> NOT saved
        private final Address address;                     // nested objects must be Serializable too

        User(String username, String password, Address address) {
            this.username = username;
            this.password = password;
            this.address = address;
        }

        @Override public String toString() {
            return username + ", password=" + password + ", city=" + address.city;
        }
    }

    static class Address implements Serializable {
        private static final long serialVersionUID = 1L;
        final String city;
        Address(String city) { this.city = city; }
    }

    static class NotSerializableThing { }

    public static void main(String[] args) throws Exception {
        User user = new User("asha", "s3cret", new Address("Pune"));

        // Serialize to bytes (a file would work the same way with FileOutputStream)
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (ObjectOutputStream out = new ObjectOutputStream(bytes)) {
            out.writeObject(user);
        }
        System.out.println("serialized size > 0: " + (bytes.size() > 0));      // true

        // Deserialize back into a NEW object (constructor is NOT called)
        try (ObjectInputStream in = new ObjectInputStream(new ByteArrayInputStream(bytes.toByteArray()))) {
            User copy = (User) in.readObject();
            System.out.println(copy);                                          // asha, password=null, city=Pune
            System.out.println("same object? " + (copy == user));              // same object? false
        }

        // A field of a non-serializable type fails at runtime
        try (ObjectOutputStream out = new ObjectOutputStream(new ByteArrayOutputStream())) {
            out.writeObject(new NotSerializableThing());
        } catch (NotSerializableException e) {
            System.out.println("NotSerializableException: " + e.getMessage().contains("NotSerializableThing"));  // true
        }
        // In modern apps you usually serialize to JSON (Jackson) instead of Java serialization.
    }
}
