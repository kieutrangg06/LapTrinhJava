package On;
import java.io.*;

public class MainCharacter {
    public static void main(String[] args) {
        try {
            FileReader fr = new FileReader("input.txt");
            FileWriter fw = new FileWriter("output.txt");

            int charData;
            while ((charData = fr.read()) != -1) {
                fw.write(charData);
            }
            fr.close();
            fw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
