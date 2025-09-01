import java.io.File;
import java.util.Scanner;
import java.io.FileReader;

public class Main {
    public static void main(String[] args) {
        MenuAffichage mn = new MenuAffichage();
        System.out.println(System.getProperty("user.dir"));
        mn.affichage(args);
    }
}

