/*import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Authentification {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Login : ");
        String login = sc.nextLine().trim();
        System.out.print("Mot de passe : ");
        String mdp = sc.nextLine().trim();
        Path path = Paths.get("c:\\fichier\\in.txt");
        boolean aux = Files.lines(path).map(l -> l.split(" ")).filter(p -> p.length >= 2)
                .anyMatch(p -> p[0].equals(login) && p[1].equals(mdp));
        if (aux)
            System.out.println("SUCCESSFUL AUTHENTIFICATION");
        else
            System.out.println("BIG PROBLEME");
    }
}*/

/*import java.io.*;
import java.util.Scanner;

public class Authentification {
    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Login : ");
        String loginSaisi = scanner.nextLine();
        System.out.print("Mot de passe : ");
        String mdpSaisi = scanner.nextLine();

        BufferedReader br = new BufferedReader(new FileReader("c:\\fichier\\in.txt"));
        String ligne;
        boolean trouve = false;

        while ((ligne = br.readLine()) != null) {
            String[] parts = ligne.split("\\s+");
            if (parts.length == 2) {
                String loginFichier = parts[0];
                String mdpFichier = parts[1];

                if (loginFichier.equals(loginSaisi) && mdpFichier.equals(mdpSaisi)) {
                    trouve = true;
                    break;
                }
            }
        }

        br.close();
        scanner.close();

        if (trouve) {
            System.out.println("SUCCESSFUL AUTHENTIFICATION");
        } else {
            System.out.println("BIG PROBLEME");
        }
    }
}*/

import java.io.*;
import java.nio.file.*;
import java.util.Scanner;
import java.util.List;

public class Authentification {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Login : ");
        String login = sc.nextLine().trim();
        System.out.print("Mot de passe : ");
        String mdp = sc.nextLine().trim();
        Path path = Paths.get("c:\\fichier\\in.txt");
        List<String> lignes = Files.readAllLines(path);
        boolean trouve = false;

        for (String ligne : lignes) {
            String[] parts = ligne.trim().split("\\s+");
            if (parts.length == 2) {
                if (parts[0].equals(login) && parts[1].equals(mdp)) {
                    trouve = true;
                    break;
                }
            }
        }

        if (trouve) {
            System.out.println("SUCCESSFUL AUTHENTIFICATION");
        } else {
            System.out.println("BIG PROBLEME");
        }

    }
}