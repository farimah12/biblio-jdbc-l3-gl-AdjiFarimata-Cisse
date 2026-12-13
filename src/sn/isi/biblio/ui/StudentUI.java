
package sn.isi.biblio.ui;

import sn.isi.biblio.model.Student;
import sn.isi.biblio.service.StudentService;

import java.util.Scanner;

public class StudentUI {

    private Scanner sc = new Scanner(System.in);
    private StudentService service = new StudentService();

    public void afficherMenu() {

        int choix;

        do {
            IO.println("\nGESTION DES ETUDIANTS");
            IO.println("1. Afficher tous les etudiants");
            IO.println("2. Ajouter un etudiant");
            IO.println("3. Rechercher un etudiant");
            IO.println("4. Modifier un etudiant");
            IO.println("5. Supprimer un etudiant");
            IO.println("0. Retour au menu principal");
            IO.println("-------------------------------------");

            IO.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1:
                    for (Student s : service.findAll()) {
                        IO.println(s);
                    }
                    break;

                case 2:
                    Student s = new Student();

                    IO.print("Numero etudiant : ");
                    s.setStudentNumber(sc.nextLine());

                    IO.print("Nom : ");
                    s.setLastName(sc.nextLine());

                    IO.print("Prenom : ");
                    s.setFirstName(sc.nextLine());

                    IO.print("Email : ");
                    s.setEmail(sc.nextLine());

                    IO.print("Filiere : ");
                    s.setProgram(sc.nextLine());

                    IO.print("Niveau : ");
                    s.setLevel(sc.nextLine());

                    if (service.save(s) > 0) {
                        IO.println("Etudiant ajoute avec succes !");
                    } else {
                        IO.println("Erreur lors de l'ajout.");
                    }
                    break;

                case 3:
                    IO.print("ID de l'etudiant : ");
                    int idRecherche = sc.nextInt();
                    sc.nextLine();

                    Student etudiant = service.findById(idRecherche);

                    if (etudiant != null) {
                        IO.println(etudiant);
                    } else {
                        IO.println("Etudiant introuvable.");
                    }
                    break;

                case 4:
                    IO.print("ID de l'etudiant a modifier : ");
                    int idModif = sc.nextInt();
                    sc.nextLine();

                    Student modif = service.findById(idModif);

                    if (modif != null) {
                        IO.print("Nouveau numero etudiant : ");
                        modif.setStudentNumber(sc.nextLine());

                        IO.print("Nouveau nom : ");
                        modif.setLastName(sc.nextLine());

                        IO.print("Nouveau prenom : ");
                        modif.setFirstName(sc.nextLine());

                        IO.print("Nouvel email : ");
                        modif.setEmail(sc.nextLine());

                        IO.print("Nouvelle filiere : ");
                        modif.setProgram(sc.nextLine());

                        IO.print("Nouveau niveau : ");
                        modif.setLevel(sc.nextLine());

                        if (service.update(modif) > 0) {
                            IO.println("Etudiant modifie avec succes !");
                        } else {
                            IO.println("Erreur lors de la modification.");
                        }
                    } else {
                        IO.println("Etudiant introuvable.");
                    }
                    break;

                case 5:
                    IO.print("ID de l'etudiant a supprimer : ");
                    int idSuppr = sc.nextInt();
                    sc.nextLine();

                    if (service.delete(idSuppr) > 0) {
                        IO.println("Etudiant supprime avec succes !");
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
