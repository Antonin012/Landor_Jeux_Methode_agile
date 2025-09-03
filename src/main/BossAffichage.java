package main;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BossAffichage {
    public static void AffichageBoss1() {
        System.out.println();
        try (BufferedReader br = new BufferedReader(new FileReader(System.getProperty("user.dir") + "/res/ascii-art/boss1.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

     public static void AffichageDialogueBoss1() {
        try (BufferedReader br = new BufferedReader(new FileReader(System.getProperty("user.dir") + "/res/dialogue/Boss1.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void AffichageBoss2() {
        System.out.println();
        try (BufferedReader br = new BufferedReader(new FileReader(System.getProperty("user.dir") + "/res/ascii-art/boss2.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

     public static void AffichageDialogueBoss2() {
        try (BufferedReader br = new BufferedReader(new FileReader(System.getProperty("user.dir") + "/res/dialogue/Boss2.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void AffichageBoss3() {
        System.out.println();
        try (BufferedReader br = new BufferedReader(new FileReader(System.getProperty("user.dir") + "/res/ascii-art/boss3.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

     public static void AffichageDialogueBoss3() {
        try (BufferedReader br = new BufferedReader(new FileReader(System.getProperty("user.dir") + "/res/dialogue/Boss3.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void AffichageBoss4() {
        System.out.println();
        try (BufferedReader br = new BufferedReader(new FileReader(System.getProperty("user.dir") + "/res/ascii-art/boss4.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

     public static void AffichageDialogueBoss4() {
        try (BufferedReader br = new BufferedReader(new FileReader(System.getProperty("user.dir") + "/res/dialogue/Boss4.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void AffichageBoss5() {
        System.out.println();
        try (BufferedReader br = new BufferedReader(new FileReader(System.getProperty("user.dir") + "/res/ascii-art/boss5.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

     public static void AffichageDialogueBoss5() {
        try (BufferedReader br = new BufferedReader(new FileReader(System.getProperty("user.dir") + "/res/dialogue/Boss5.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
