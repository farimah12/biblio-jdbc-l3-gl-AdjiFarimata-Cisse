
package sn.isi.biblio.ui;

import java.util.Scanner;

public class MainMenu {

    private Scanner sc = new Scanner(System.in);

    public void afficherMenu() {

        int choix;

        do {
            IO.println("\n========== GESTION DE LA BIBLIOTHEQUE ==========");
            IO.println("1. Gestion des catégories");
            IO.println("2. Gestion des livres");
            IO.println("3. Gestion des auteurs");
            IO.println("4. Gestion des étudiants");
            IO.println("5. Gestion des emprunts");
            IO.println("0. Quitter");
            IO.println("================================================");

            IO.print("Votre choix : ");
            choix = sc.nextInt();

            switch (choix) {
                case 1:
                    new CategoryUI().afficherMenu();
                    break;

                case 2:
                    new BookUI().afficherMenu();
                    break;

                case 3:
                    new AuthorUI().afficherMenu();
                    break;

                case 4:
                    new StudentUI().afficherMenu();
                    break;

                case 5:
                    new LoanUI().afficherMenu();
                    break;

                case 0:
                    IO.println("Merci d'avoir utilisé notre application !");
                    break;

                default:
                    IO.println("Choix invalide !");
            }

        } while (choix != 0);
    }
}
