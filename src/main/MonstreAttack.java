package main;

import java.util.Scanner;

public class MonstreAttack {
    static long damageBoss;
    public static void AttackBoss(Personnage monster, Personnage perso){
        int rdmKey = (int)(Math.random())*3 + 1;
            if(rdmKey== 1 || rdmKey == 2){
                damageBoss = Compétences.attack(rdmKey, monster.getAttaque(), perso.getDefense(), perso.getEsquive(), monster.getTaux_Critique(), perso.getIntelligence());
                System.out.println("Le Monstre vous a infligé " + damageBoss + " dégats");
                Toolbox.wait(2000);
                perso.setHp(Math.toIntExact(perso.getHp()-damageBoss));
            }
            if(rdmKey == 3){
                Compétences.defenseUp(monster);
                System.out.println("Le Monstre a augmenté sa défense de 5");
            }
        
    }

    public static void combatBoss1(Personnage boss1, Personnage perso) {
        // afficher ascii boss1
        BossAffichage.AffichageBoss1();
        System.out.println();
        // afficher dialogue boss1
        BossAffichage.AffichageDialogueBoss1();
        Toolbox.wait(2500);
        // clear

        Toolbox.clearScreen();

        //afficher boss
        
        
        // afficher perso
        
        while(boss1.getHp() > 0 && perso.getHp() > 0) {
            // afficher ascii combat
            
            Toolbox.clearScreen();
                        
            System.out.println("HP : " + boss1.getHp());
            System.out.println();
            BossAffichage.AffichageBoss1();

            System.out.println();
            System.out.println("Vos HP : " + perso.getHp());
            
            switch (perso.getClasseName()) {
                case "Archer":
                ClassesAffichageCombat.archer();
                break;
                case "Chevalier":
                ClassesAffichageCombat.chevalier();
                break;
                case "Mage":
                ClassesAffichageCombat.mage();
                break;
                case "Voleur":
                ClassesAffichageCombat.voleur();
                break;
                default:
                break;
            }

            // ask joueur compétence
            Scanner scannerCompetence = new Scanner(System.in);
            int numberCompetence = 1;
            System.out.print("Choissisez une attaque : ");
            while (true) {
            if (scannerCompetence.hasNextInt()) {
                numberCompetence= scannerCompetence.nextInt();
                if(numberCompetence<7 && numberCompetence>0){
                    break;
                } else {
                    System.out.println("Veuillez entrer le numéro de la compétence qui est entre 1 et 4 : ");
                }
            }else if (scannerCompetence.hasNext()) {
                System.out.println("Erreur : ce n'est pas un entier");
                scannerCompetence.next();
            }else {
                System.out.println("Fin de saisie détecté:compétence n°1 choisi par défaut");
                break;
            }
        }
            long damage = 0;
            // faire les dégats
            switch (numberCompetence) {
                case 1, 2:
                    damage = Compétences.attack(numberCompetence, perso.getAttaque(), boss1.getDefense(), boss1.getEsquive(),perso.getTaux_Critique(), perso.getIntelligence());
                    boss1.setHp(Math.toIntExact(boss1.getHp() - damage));
                    System.out.println("Vous avez fait " + damage + " points de dégat.");
                    break;
                case 3 :
                    Compétences.defenseUp(perso);
                    System.out.println("Vous augmentez vous défense de 5 points.");
                    break;
                case 4:
                    System.exit(0);
                case 5:
                    boss1.setHp(0);
                    break;
                case 6:
                    Main.game_over();
                default:
                    break;
            }
            Toolbox.wait(1000);      

            if (boss1.getHp() > 0) MonstreAttack.AttackBoss(boss1, perso);

            Toolbox.wait(2000);               
        }
        perso.addscore(10);
        Main.fin_Bonus_Stat(perso);
    }

    public static void combatBoss2(Personnage boss2, Personnage perso) {
        // afficher ascii boss1
        BossAffichage.AffichageBoss2();
        System.out.println();
        // afficher dialogue boss1
        BossAffichage.AffichageDialogueBoss2();
        Toolbox.wait(2500);
        // clear

        Toolbox.clearScreen();

        //afficher boss
        
        
        // afficher perso
        
        while(boss2.getHp() > 0 && perso.getHp() > 0) {
            // afficher ascii combat
            
            Toolbox.clearScreen();
                        
            System.out.println("HP : " + boss2.getHp());
            System.out.println();
            BossAffichage.AffichageBoss2();

            System.out.println();
            System.out.println("Vos HP : " + perso.getHp());
            
            switch (perso.getClasseName()) {
                case "Archer":
                ClassesAffichageCombat.archer();
                break;
                case "Chevalier":
                ClassesAffichageCombat.chevalier();
                break;
                case "Mage":
                ClassesAffichageCombat.mage();
                break;
                case "Voleur":
                ClassesAffichageCombat.voleur();
                break;
                default:
                break;
            }

            // ask joueur compétence
            Scanner scannerCompetence = new Scanner(System.in);
            int numberCompetence = 1;
            System.out.print("Choissisez une attaque : ");
            while (true) {
            if (scannerCompetence.hasNextInt()) {
                numberCompetence= scannerCompetence.nextInt();
                if(numberCompetence<7 && numberCompetence>0){
                    break;
                } else {
                    System.out.println("Veuillez entrer le numéro de la compétence qui est entre 1 et 4 : ");
                }
            }else if (scannerCompetence.hasNext()) {
                System.out.println("Erreur : ce n'est pas un entier");
                scannerCompetence.next();
            }else {
                System.out.println("Fin de saisie détecté:compétence n°1 choisi par défaut");
                break;
            }
        }
            long damage = 0;
            // faire les dégats
            switch (numberCompetence) {
                case 1, 2:
                    damage = Compétences.attack(numberCompetence, perso.getAttaque(), boss2.getDefense(), boss2.getEsquive(),perso.getTaux_Critique(), perso.getIntelligence());
                    boss2.setHp(Math.toIntExact(boss2.getHp() - damage));
                    System.out.println("Vous avez fait " + damage + " points de dégat.");
                    break;
                case 3 :
                    Compétences.defenseUp(perso);
                    System.out.println("Vous augmentez vous défense de 5 points.");
                    break;
                case 4:
                    System.exit(0);
                case 5:
                    boss2.setHp(0);
                    break;
                case 6:
                    Main.game_over();
                default:
                    break;
            }

            Toolbox.wait(1000);      

            if (boss2.getHp() > 0) MonstreAttack.AttackBoss(boss2, perso);

            Toolbox.wait(2000);               
        }
        perso.addscore(20);
        Main.fin_Bonus_Stat(perso);
    }

    public static void combatBoss3(Personnage boss3, Personnage perso) {
        // afficher ascii boss1
        BossAffichage.AffichageBoss3();
        System.out.println();
        // afficher dialogue boss1
        BossAffichage.AffichageDialogueBoss3();
        Toolbox.wait(2500);
        // clear

        Toolbox.clearScreen();

        //afficher boss
        
        
        // afficher perso
        
        while(boss3.getHp() > 0 && perso.getHp() > 0) {
            // afficher ascii combat
            
            Toolbox.clearScreen();
                        
            System.out.println("HP : " + boss3.getHp());
            System.out.println();
            BossAffichage.AffichageBoss3();

            System.out.println();
            System.out.println("Vos HP : " + perso.getHp());
            
            switch (perso.getClasseName()) {
                case "Archer":
                ClassesAffichageCombat.archer();
                break;
                case "Chevalier":
                ClassesAffichageCombat.chevalier();
                break;
                case "Mage":
                ClassesAffichageCombat.mage();
                break;
                case "Voleur":
                ClassesAffichageCombat.voleur();
                break;
                default:
                break;
            }

            // ask joueur compétence
            Scanner scannerCompetence = new Scanner(System.in);
            int numberCompetence = 1;
            System.out.print("Choissisez une attaque : ");
            while (true) {
            if (scannerCompetence.hasNextInt()) {
                numberCompetence= scannerCompetence.nextInt();
                if(numberCompetence<7 && numberCompetence>0){
                    break;
                } else {
                    System.out.println("Veuillez entrer le numéro de la compétence qui est entre 1 et 4 : ");
                }
            }else if (scannerCompetence.hasNext()) {
                System.out.println("Erreur : ce n'est pas un entier");
                scannerCompetence.next();
            }else {
                System.out.println("Fin de saisie détecté:compétence n°1 choisi par défaut");
                break;
            }
        }
            long damage = 0;
            // faire les dégats
            switch (numberCompetence) {
                case 1, 2:
                    damage = Compétences.attack(numberCompetence, perso.getAttaque(), boss3.getDefense(), boss3.getEsquive(),perso.getTaux_Critique(), perso.getIntelligence());
                    boss3.setHp(Math.toIntExact(boss3.getHp() - damage));
                    System.out.println("Vous avez fait " + damage + " points de dégat.");
                    break;
                case 3 :
                    Compétences.defenseUp(perso);
                    System.out.println("Vous augmentez vous défense de 5 points.");
                    break;
                case 4:
                    System.exit(0);
                case 5:
                    boss3.setHp(0);
                    break;
                case 6:
                    Main.game_over();
                default:
                    break;
            }
            Toolbox.wait(1000);      

            if (boss3.getHp() > 0) MonstreAttack.AttackBoss(boss3, perso);

            Toolbox.wait(2000);               
        }
        perso.addscore(30);
        Main.fin_Bonus_Stat(perso);
    }

    public static void combatBoss4(Personnage boss4, Personnage perso) {
        // afficher ascii boss1
        BossAffichage.AffichageBoss4();
        System.out.println();
        // afficher dialogue boss1
        BossAffichage.AffichageDialogueBoss4();
        Toolbox.wait(2500);
        // clear

        Toolbox.clearScreen();

        //afficher boss
        
        
        // afficher perso
        
        while(boss4.getHp() > 0 && perso.getHp() > 0) {
            // afficher ascii combat
            
            Toolbox.clearScreen();
                        
            System.out.println("HP : " + boss4.getHp());
            System.out.println();
            BossAffichage.AffichageBoss2();

            System.out.println();
            System.out.println("Vos HP : " + perso.getHp());
            
            switch (perso.getClasseName()) {
                case "Archer":
                ClassesAffichageCombat.archer();
                break;
                case "Chevalier":
                ClassesAffichageCombat.chevalier();
                break;
                case "Mage":
                ClassesAffichageCombat.mage();
                break;
                case "Voleur":
                ClassesAffichageCombat.voleur();
                break;
                default:
                break;
            }

            // ask joueur compétence
            Scanner scannerCompetence = new Scanner(System.in);
            int numberCompetence = 1;
            System.out.print("Choissisez une attaque : ");
            while (true) {
            if (scannerCompetence.hasNextInt()) {
                numberCompetence= scannerCompetence.nextInt();
                if(numberCompetence<7 && numberCompetence>0){
                    break;
                } else {
                    System.out.println("Veuillez entrer le numéro de la compétence qui est entre 1 et 4 : ");
                }
            }else if (scannerCompetence.hasNext()) {
                System.out.println("Erreur : ce n'est pas un entier");
                scannerCompetence.next();
            }else {
                System.out.println("Fin de saisie détecté:compétence n°1 choisi par défaut");
                break;
            }
            }
            long damage = 0;
            // faire les dégats
            switch (numberCompetence) {
                case 1, 2:
                    damage = Compétences.attack(numberCompetence, perso.getAttaque(), boss4.getDefense(), boss4.getEsquive(),perso.getTaux_Critique(), perso.getIntelligence());
                    boss4.setHp(Math.toIntExact(boss4.getHp() - damage));
                    System.out.println("Vous avez fait " + damage + " points de dégat.");
                    break;
                case 3 :
                    Compétences.defenseUp(perso);
                    System.out.println("Vous augmentez vous défense de 5 points.");
                    break;
                case 4:
                    System.exit(0);
                case 5:
                    boss4.setHp(0);
                    break;
                case 6:
                    Main.game_over();
                default:
                    break;
            }
            Toolbox.wait(1000);      

            if (boss4.getHp() > 0) MonstreAttack.AttackBoss(boss4, perso);

            Toolbox.wait(2000);               
        }
        perso.addscore(40);
        Main.fin_Bonus_Stat(perso);
    }

    public static void combatBoss5(Personnage boss5, Personnage perso) {
        // afficher ascii boss1
        BossAffichage.AffichageBoss5();
        System.out.println();
        // afficher dialogue boss1
        BossAffichage.AffichageDialogueBoss5();
        Toolbox.wait(2500);
        // clear

        Toolbox.clearScreen();

        //afficher boss
        
        
        // afficher perso
        
        while(boss5.getHp() > 0 && perso.getHp() > 0) {
            // afficher ascii combat
            
            Toolbox.clearScreen();
                        
            System.out.println("HP : " + boss5.getHp());
            System.out.println();
            BossAffichage.AffichageBoss5();

            System.out.println();
            System.out.println("Vos HP : " + perso.getHp());
            
            switch (perso.getClasseName()) {
                case "Archer":
                ClassesAffichageCombat.archer();
                break;
                case "Chevalier":
                ClassesAffichageCombat.chevalier();
                break;
                case "Mage":
                ClassesAffichageCombat.mage();
                break;
                case "Voleur":
                ClassesAffichageCombat.voleur();
                break;
                default:
                break;
            }

            // ask joueur compétence
            Scanner scannerCompetence = new Scanner(System.in);
            int numberCompetence = 1;
            System.out.print("Choissisez une attaque : ");
            while (true) {
            if (scannerCompetence.hasNextInt()) {
                numberCompetence= scannerCompetence.nextInt();
                if(numberCompetence<7 && numberCompetence>0){
                    break;
                } else {
                    System.out.println("Veuillez entrer le numéro de la compétence qui est entre 1 et 4 : ");
                }
            }else if (scannerCompetence.hasNext()) {
                System.out.println("Erreur : ce n'est pas un entier");
                scannerCompetence.next();
            }else {
                System.out.println("Fin de saisie détecté:compétence n°1 choisi par défaut");
                break;
            }
        }
            long damage = 0;
            // faire les dégats
            switch (numberCompetence) {
                case 1, 2:
                    damage = Compétences.attack(numberCompetence, perso.getAttaque(), boss5.getDefense(), boss5.getEsquive(),perso.getTaux_Critique(), perso.getIntelligence());
                    boss5.setHp(Math.toIntExact(boss5.getHp() - damage));
                    System.out.println("Vous avez fait " + damage + " points de dégat.");
                    break;
                case 3 :
                    Compétences.defenseUp(perso);
                    System.out.println("Vous augmentez vous défense de 5 points.");
                    break;
                case 4:
                    System.exit(0);
                case 5:
                    boss5.setHp(0);
                    break;
                case 6:
                    Main.game_over();
                default:
                    break;
            }

            Toolbox.wait(1000);      
            
            if (boss5.getHp() > 0) MonstreAttack.AttackBoss(boss5, perso);

            Toolbox.wait(2000);               
        }
        perso.addscore(50);
        Main.fin_Bonus_Stat(perso);
    }
}
