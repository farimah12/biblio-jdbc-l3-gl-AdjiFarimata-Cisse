

package sn.isi.biblio;

import sn.isi.biblio.ui.MainMenu;

public class Main {

    void main() {
        MainMenu menu = new MainMenu();
        menu.afficherMenu();
    }
}
































/*package sn.isi.biblio;

import sn.isi.biblio.impl.StatsDaoImpl;
import sn.isi.biblio.config.DbConfig;

import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        DbConfig db = new DbConfig();

        try {
            db.initPrepar("SELECT 1");
            System.out.println("Connexion à PostgreSQL réussie !");
        } catch (Exception e) {
            System.out.println("Échec de la connexion : " + e.getMessage());
        } finally {
            db.close();
        }

        StatsDaoImpl stats = new StatsDaoImpl();

        System.out.println("STATISTIQUES DE LA BIBLIOTHEQUE ");

        // Top 5 des livres les plus empruntés
        System.out.println("\nTOP 5 DES LIVRES LES PLUS EMPRUNTES");

        List<Map<String, Object>> books = stats.topBorrowedBooks(5);

        for (Map<String, Object> book : books) {
            System.out.println(
                    book.get("label") + " : " + book.get("total") + " emprunt"
            );
        }

        // Nombre d'emprunts par categorie
        System.out.println("\nEMPRUNTS PAR CATEGORIE");

        List<Map<String, Object>> categories = stats.loansByCategory();

        for (Map<String, Object> category : categories) {
            System.out.println(
                    category.get("label") + " : " + category.get("total") + " emprunt"
            );
        }

        // Top 5 des etudiants les plus emprunteurs
        System.out.println("\nTOP 5 DES ETUDIANTS");

        List<Map<String, Object>> students = stats.topStudents(5);

        for (Map<String, Object> student : students) {
            System.out.println(
                    student.get("label") + " : " + student.get("total") + " emprunt"
            );
        }

        // Taux d'occupation
        System.out.println("\nTAUX D'OCCUPATION");

        double rate = stats.occupancyRate();

        System.out.printf("Taux d'occupation : %.1f %% %n", rate);

        System.out.println("\nFIN DES STATISTIQUES");
    }
}
*/