import java.io.BufferedReader; //class that reads efficiently
import java.io.IOException; //the exception thrown when file operators fail
import java.nio.file.Files; //utility class, with a state helper for Files.writeString() and Files.newBufferedReader()
import java.nio.file.Path; //represents file locations

public class FinallyVsTryWithResources {

    public static void main(String[] args) throws IOException{
        Path file = Path.of("clients.txt"); //creates a path object, a description of a location
        Files.writeString(file,"100 Bob Blue 24.98\n"); //write in the file

        //old way of reading a file
        BufferedReader in = null; //declare the object outside the block and set it to null so finally could read it
        try {
            in = Files.newBufferedReader(file); //open and store the file for reading
            System.out.println(in.readLine());//read one line from text and print it to the console
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        } finally {
            if (in != null) { //if the object is not null
                //try to close the file unless IOException
                try {in.close(); } catch (IOException e) {/* ingored */}
            }
        }

        //try-with-resources  , closes automatically
        try (BufferedReader r = Files.newBufferedReader(file)) {
            System.out.println(r.readLine());
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

}
