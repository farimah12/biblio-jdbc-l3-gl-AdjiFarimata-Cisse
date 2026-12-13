
package sn.isi.biblio.ui;

import sn.isi.biblio.model.Book;
import sn.isi.biblio.service.BookService;

import java.util.Scanner;

public class BookUI {

    private Scanner sc = new Scanner(System.in);
    private BookService service = new BookService();

    public void afficherMenu() {

        int choix;

        do {
            IO.println("\nGESTION DES LIVRES");
            IO.println("1. Afficher tous les livres");
            IO.println("2. Ajouter un livre");
            IO.println("3. Rechercher un livre");
            IO.println("4. Modifier un livre");
            IO.println("5. Supprimer un livre");
            IO.println("0. Retour au menu principal");
            IO.println("---------------------------------------");

            IO.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1:
                    for (Book b : service.findAll()) {
                        IO.println(b);
                    }
                    break;

                case 2:
                    Book b = new Book();

                    IO.print("ISBN : ");
                    b.setIsbn(sc.nextLine());

                    IO.print("Titre : ");
                    b.setTitle(sc.nextLine());

                    IO.print("Annee de publication : ");
                    String annee = sc.nextLine();
                    b.setPublicationYear(annee.isEmpty() ? null : Integer.parseInt(annee));

                    IO.print("Editeur : ");
                    b.setPublisher(sc.nextLine());

                    IO.print("Nombre de pages : ");
                    b.setPageCount(sc.nextInt());

                    IO.print("Nombre total d'exemplaires : ");
                    b.setTotalCopies(sc.nextInt());

                    IO.print("Nombre d'exemplaires disponibles : ");
                    b.setAvailableCopies(sc.nextInt());

                    IO.print("ID de la categorie : ");
                    b.setCategoryId(sc.nextInt());

                    IO.print("ID de l'auteur : ");
                    b.setAuthorId(sc.nextInt());
                    sc.nextLine();

                    if (service.save(b) > 0) {
                        IO.println("Livre ajoute avec succes !");
                    } else {
                        IO.println("Erreur lors de l'ajout.");
                    }
                    break;

                case 3:
                    IO.print("ID du livre : ");
                    int idRecherche = sc.nextInt();
                    sc.nextLine();

                    Book livre = service.findById(idRecherche);

                    if (livre != null) {
                        IO.println(livre);
                    } else {
                        IO.println("Livre introuvable.");
                    }
                    break;

                case 4:
                    IO.print("ID du livre a modifier : ");
                    int idModif = sc.nextInt();
                    sc.nextLine();

                    Book modif = service.findById(idModif);

                    if (modif != null) {
                        IO.print("Nouvel ISBN : ");
                        modif.setIsbn(sc.nextLine());

                        IO.print("Nouveau titre : ");
                        modif.setTitle(sc.nextLine());

                        IO.print("Nouvelle annee de publication : ");
                        String nouvelleAnnee = sc.nextLine();
                        modif.setPublicationYear(nouvelleAnnee.isEmpty() ? null : Integer.parseInt(nouvelleAnnee));

                        IO.print("Nouvel editeur : ");
                        modif.setPublisher(sc.nextLine());

                        IO.print("Nouveau nombre de pages : ");
                        modif.setPageCount(sc.nextInt());

                        IO.print("Nouveau nombre total d'exemplaires : ");
                        modif.setTotalCopies(sc.nextInt());

                        IO.print("Nombre d'exemplaires disponibles : ");
                        modif.setAvailableCopies(sc.nextInt());

                        IO.print("Nouvel ID de categorie : ");
                        modif.setCategoryId(sc.nextInt());

                        IO.print("Nouvel ID d'auteur : ");
                        modif.setAuthorId(sc.nextInt());
                        sc.nextLine();

                        if (service.update(modif) > 0) {
                            IO.println("Livre modifie avec succes !");
                        } else {
                            IO.println("Erreur lors de la modification.");
                        }
                    } else {
                        IO.println("Livre introuvable.");
                    }
                    break;

                case 5:
                    IO.print("ID du livre a supprimer : ");
                    int idSuppr = sc.nextInt();
                    sc.nextLine();

                    if (service.delete(idSuppr) > 0) {
                        IO.println("Livre supprime avec succes !");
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
