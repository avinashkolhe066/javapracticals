package demo.spring.jdbc;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext con = new ClassPathXmlApplicationContext("config.xml");
        MovieDAO obj = (MovieDAO) con.getBean("movieDAO");
        
        // Clear existing data first to avoid duplicate key errors
        System.out.println("Clearing existing movies...");
        obj.deleteMovie(new Movie(1, ""));
        obj.deleteMovie(new Movie(2, ""));
        obj.deleteMovie(new Movie(3, ""));
        
        Movie abc1 = new Movie(1, "Godzilla vs. Kong");
        Movie abc2 = new Movie(2, "Star Trek II: The Wrath of Khan");
        Movie abc3 = new Movie(3, "Jumanji: The Next Level");
        
        // Insert into table 
        System.out.println("\nInserting movies...");
        System.out.println("Inserted: " + abc1.getName() + " (Rows affected: " + obj.insertMovie(abc1) + ")");
        System.out.println("Inserted: " + abc2.getName() + " (Rows affected: " + obj.insertMovie(abc2) + ")");
        System.out.println("Inserted: " + abc3.getName() + " (Rows affected: " + obj.insertMovie(abc3) + ")");

        // Delete from table
        System.out.println("\nDeleting movie with id 2 (" + abc2.getName() + ")...");
        System.out.println("Deleted: " + obj.deleteMovie(abc2) + " row(s)");

        // Update from table
        String oldName = abc3.getName();
        abc3.setName("Zathura: A Space Adventure");
        System.out.println("\nUpdating movie with id 3...");
        System.out.println("Updated: '" + oldName + "' -> '" + abc3.getName() + "' (Rows affected: " + obj.UpdateMovie(abc3) + ")");
        
        // Close the context
        ((ClassPathXmlApplicationContext) con).close();
    }
}
