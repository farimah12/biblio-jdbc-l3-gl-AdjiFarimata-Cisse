
package sn.isi.biblio.ui;

import sn.isi.biblio.model.Loan;
import sn.isi.biblio.service.LoanService;

import java.time.LocalDate;
import java.util.Scanner;

public class LoanUI {

    private Scanner sc = new Scanner(System.in);
    private LoanService service = new LoanService();

    public void afficherMenu() {

        int choix;

        do {
            IO.println("\nGESTION DES EMPRUNTS");
            IO.println("1. Afficher tous les emprunts");
            IO.println("2. Ajouter un emprunt");
            IO.println("3. Rechercher un emprunt");
            IO.println("4. Modifier un emprunt");
            IO.println("5. Supprimer un emprunt");
            IO.println("0. Retour au menu principal");
            IO.println("-------------------------------------");

            IO.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1:
                    for (Loan l : service.findAll()) {
                        IO.println(l);
                    }
                    break;

                case 2:
                    Loan l = new Loan();

                    IO.print("ID de l'etudiant : ");
                    l.setStudentId(sc.nextInt());

                    IO.print("ID du livre : ");
                    l.setBookId(sc.nextInt());
                    sc.nextLine();

                    IO.print("Date d'emprunt (AAAA-MM-JJ) : ");
                    l.setLoanDate(LocalDate.parse(sc.nextLine()));

                    IO.print("Date de retour prevue (AAAA-MM-JJ) : ");
                    l.setDueDate(LocalDate.parse(sc.nextLine()));

                    IO.print("Date de retour effective (AAAA-MM-JJ, laisser vide si non rendu) : ");
                    String dateRetour = sc.nextLine();
                    l.setReturnDate(dateRetour.isEmpty() ? null : LocalDate.parse(dateRetour));

                    IO.print("Penalite (laisser vide si aucune) : ");
                    String penalite = sc.nextLine();
                    l.setPenalty(penalite.isEmpty() ? null : Integer.parseInt(penalite));

                    if (service.save(l) > 0) {
                        IO.println("Emprunt ajoute avec succes !");
                    } else {
                        IO.println("Erreur lors de l'ajout.");
                    }
                    break;

                case 3:
                    IO.print("ID de l'emprunt : ");
                    int idRecherche = sc.nextInt();
                    sc.nextLine();

                    Loan emprunt = service.findById(idRecherche);

                    if (emprunt != null) {
                        IO.println(emprunt);
                    } else {
                        IO.println("Emprunt introuvable.");
                    }
                    break;

                case 4:
                    IO.print("ID de l'emprunt a modifier : ");
                    int idModif = sc.nextInt();
                    sc.nextLine();

                    Loan modif = service.findById(idModif);

                    if (modif != null) {
                        IO.print("Nouvel ID de l'etudiant : ");
                        modif.setStudentId(sc.nextInt());

                        IO.print("Nouvel ID du livre : ");
                        modif.setBookId(sc.nextInt());
                        sc.nextLine();

                        IO.print("Nouvelle date d'emprunt (AAAA-MM-JJ) : ");
                        modif.setLoanDate(LocalDate.parse(sc.nextLine()));

                        IO.print("Nouvelle date de retour prevue (AAAA-MM-JJ) : ");
                        modif.setDueDate(LocalDate.parse(sc.nextLine()));

                        IO.print("Nouvelle date de retour effective (AAAA-MM-JJ, laisser vide si non rendu) : ");
                        String nouvelleDateRetour = sc.nextLine();
                        modif.setReturnDate(nouvelleDateRetour.isEmpty() ? null : LocalDate.parse(nouvelleDateRetour));

                        IO.print("Nouvelle penalite (laisser vide si aucune) : ");
                        String nouvellePenalite = sc.nextLine();
                        modif.setPenalty(nouvellePenalite.isEmpty() ? null : Integer.parseInt(nouvellePenalite));

                        if (service.update(modif) > 0) {
                            IO.println("Emprunt modifie avec succes !");
                        } else {
                            IO.println("Erreur lors de la modification.");
                        }
                    } else {
                        IO.println("Emprunt introuvable.");
                    }
                    break;

                case 5:
                    IO.print("ID de l'emprunt a supprimer : ");
                    int idSuppr = sc.nextInt();
                    sc.nextLine();

                    if (service.delete(idSuppr) > 0) {
                        IO.println("Emprunt supprime avec succes !");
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
