public class test {
    public static void main(String[] args) {
        try {
            Class.forName("org.sqlite.JDBC");
            System.out.println("SQLite JDBC driver loaded successfully!");
        } catch (ClassNotFoundException e) {
            System.out.println("Failed to load SQLite JDBC driver!");
            e.printStackTrace();
        }
    }
}
