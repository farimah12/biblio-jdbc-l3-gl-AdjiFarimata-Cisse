
package sn.isi.biblio.ui;

import sn.isi.biblio.model.Category;
import sn.isi.biblio.service.CategoryService;

import java.util.Scanner;

public class CategoryUI {

    private Scanner sc = new Scanner(System.in);
    private CategoryService service = new CategoryService();

    public void afficherMenu() {

        int choix;

        do {
            IO.println("\nGESTION DES CATEGORIES");
            IO.println("1. Afficher toutes les categories");
            IO.println("2. Ajouter une categorie");
            IO.println("3. Rechercher une categorie");
            IO.println("4. Modifier une categorie");
            IO.println("5. Supprimer une categorie");
            IO.println("0. Retour au menu principal");
            IO.println("-------------------------------------");

            IO.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1:
                    for (Category c : service.findAll()) {
                        IO.println(c);
                    }
                    break;

                case 2:
                    Category c = new Category();

                    IO.print("Libelle : ");
                    c.setLabel(sc.nextLine());

                    if (service.save(c) > 0) {
                        IO.println("Categorie ajoutee avec succes !");
                    } else {
                        IO.println("Erreur lors de l'ajout.");
                    }
                    break;

                case 3:
                    IO.print("ID de la categorie : ");
                    int idRecherche = sc.nextInt();
                    sc.nextLine();

                    Category categorie = service.findById(idRecherche);

                    if (categorie != null) {
                        IO.println(categorie);
                    } else {
                        IO.println("Categorie introuvable.");
                    }
                    break;

                case 4:
                    IO.print("ID de la categorie a modifier : ");
                    int idModif = sc.nextInt();
                    sc.nextLine();

                    Category modif = service.findById(idModif);

                    if (modif != null) {
                        IO.print("Nouveau libelle : ");
                        modif.setLabel(sc.nextLine());

                        if (service.update(modif) > 0) {
                            IO.println("Categorie modifiee avec succes !");
                        } else {
                            IO.println("Erreur lors de la modification.");
                        }
                    } else {
                        IO.println("Categorie introuvable.");
                    }
                    break;

                case 5:
                    IO.print("ID de la categorie a supprimer : ");
                    int idSuppr = sc.nextInt();
                    sc.nextLine();

                    if (service.delete(idSuppr) > 0) {
                        IO.println("Categorie supprimee avec succes !");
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
