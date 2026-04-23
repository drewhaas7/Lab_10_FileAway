import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import javax.swing.JFileChooser;

public class Main {

    public static void main(String[] args) throws FileNotFoundException {

        Scanner console = new Scanner(System.in);

        JFileChooser chooser = new JFileChooser();

        int lines = 0;
        int words = 0;
        int characters = 0;

        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            File selectedFile = chooser.getSelectedFile();
            Scanner in = new Scanner(selectedFile);

            while (in.hasNextLine()) {
                String line = in.nextLine();
                lines++;
                characters += line.length();
                String[] word = line.split(" ");
                words += word.length;
            }

            System.out.println("Summary Listed Below:");
            System.out.println();
            System.out.println("This is the file name: " + selectedFile.getName());
            System.out.println("This is how many lines are in the selected file: " + lines);
            System.out.println("This is how many words are in the selected file: " + words);
            System.out.println("This is how many total characters are in the selected file: " + characters);

            in.close();
        }
    }
}