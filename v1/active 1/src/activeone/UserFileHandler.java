package activeone;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class UserFileHandler {

    private static final String FILE_NAME = "src/admin.txt";

    public static void saveUser(User user) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(user.getId() + "," + user.getFirstName() + "," + user.getLastName() + "," +
                     user.getEmail() + "," + user.getPasswordHash());
            bw.newLine();
        }
    }
    

    public static List<User> loadUsers() throws IOException {
        List<User> users = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                User user = new User(
                    Integer.parseInt(parts[0]),
                    parts[1],
                    parts[2],
                    parts[3],
                    parts[4]
                );
                users.add(user);
            }
        }
        return users;
    }
}
  

