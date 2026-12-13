
package sn.isi.biblio.ui;

import sn.isi.biblio.model.Author;
import sn.isi.biblio.service.AuthorService;

import java.util.Scanner;

public class AuthorUI {

    private Scanner sc = new Scanner(System.in);
    private AuthorService service = new AuthorService();

    public void afficherMenu() {

        int choix;

        do {
            IO.println("\nGESTION DES AUTEURS");
            IO.println("1. Afficher tous les auteurs");
            IO.println("2. Ajouter un auteur");
            IO.println("3. Rechercher un auteur");
            IO.println("4. Modifier un auteur");
            IO.println("5. Supprimer un auteur");
            IO.println("0. Retour au menu principal");
            IO.println("-------------------------------------");

            IO.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1:
                    for (Author a : service.findAll()) {
                        IO.println(a);
                    }
                    break;

                case 2:
                    Author a = new Author();

                    IO.print("Nom : ");
                    a.setLastName(sc.nextLine());

                    IO.print("Prenom : ");
                    a.setFirstName(sc.nextLine());

                    IO.print("Nationalite : ");
                    a.setNationality(sc.nextLine());

                    if (service.save(a) > 0) {
                        IO.println("Auteur ajoute avec succes !");
                    } else {
                        IO.println("Erreur lors de l'ajout.");
                    }
                    break;

                case 3:
                    IO.print("ID de l'auteur : ");
                    int idRecherche = sc.nextInt();
                    sc.nextLine();

                    Author auteur = service.findById(idRecherche);

                    if (auteur != null) {
                        IO.println(auteur);
                    } else {
                        IO.println("Auteur introuvable.");
                    }
                    break;

                case 4:
                    IO.print("ID de l'auteur a modifier : ");
                    int idModif = sc.nextInt();
                    sc.nextLine();

                    Author modif = service.findById(idModif);

                    if (modif != null) {
                        IO.print("Nouveau nom : ");
                        modif.setLastName(sc.nextLine());

                        IO.print("Nouveau prenom : ");
                        modif.setFirstName(sc.nextLine());

                        IO.print("Nouvelle nationalite : ");
                        modif.setNationality(sc.nextLine());

                        if (service.update(modif) > 0) {
                            IO.println("Auteur modifie avec succes !");
                        } else {
                            IO.println("Erreur lors de la modification.");
                        }
                    } else {
                        IO.println("Auteur introuvable.");
                    }
                    break;

                case 5:
                    IO.print("ID de l'auteur a supprimer : ");
                    int idSuppr = sc.nextInt();
                    sc.nextLine();

                    if (service.delete(idSuppr) > 0) {
                        IO.println("Auteur supprime avec succes !");
                    } else {
                        IO.println("Erreur lors de la suppression.");
                    }
                    break;

                case 0:
                    IO.println("Retour au menu principal...");
                    break;

                default:
                    IO.println("Choix invalide !");
            }

        } while (choix != 0);
    }
}
