/*import java.io.*;

public class TestCopy {
    public static void main(String[] args) throws IOException {
        File inputFile = new File("c:\\fichier\\in.txt");
        File outputFile = new File("c:\\fichier\\out.txt");
        FileReader in = new FileReader(inputFile);
        FileWriter out = new FileWriter(outputFile);
        int c;
        while ((c = in.read()) != -1) {
            out.write(c);
        }
        in.close();
        out.close();
    }
}*/

import java.nio.file.*;
import java.io.*;

public class TestCopy {
    public static void main(String[] args) throws Exception {

        Path in = Paths.get("c:\\fichier\\in.txt");
        Path out = Paths.get("c:\\fichier\\out.txt");
        var lignes = Files.readAllLines(in);
        BufferedWriter bw = Files.newBufferedWriter(out);

        for (int i = 0; i < lignes.size(); i++) {
            bw.write("USER " + (i + 1) + "--->");
            bw.newLine();
            bw.write(lignes.get(i));
            bw.newLine();
        }
        bw.close();
    }
}
