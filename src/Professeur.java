import java.util.Scanner;

public class Professeur {
    private int id;
    private String nom;
    private String prenom;
    private String specialite;

    public Professeur(int id, String nom, String prenom, String specialite) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.specialite = specialite;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    public String getNomComplet() {
        return nom + " " + prenom;
    }

    public static int ajouterProfesseur(Scanner scanner, Professeur[] professeurs, int nbProfesseurs) {
        System.out.print("ID professeur: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Nom: ");
        String nom = scanner.nextLine();
        System.out.print("Prenom: ");
        String prenom = scanner.nextLine();
        System.out.print("Specialite: ");
        String specialite = scanner.nextLine();

        professeurs[nbProfesseurs] = new Professeur(id, nom, prenom, specialite);
        System.out.println("Professeur ajoute.");
        return nbProfesseurs + 1;
    }

    public static void afficherProfesseurs(Professeur[] professeurs, int nbProfesseurs) {
        System.out.println("\n========== PROFESSEURS ==========");
        for (int i = 0; i < nbProfesseurs; i++) {
            Professeur p = professeurs[i];
            System.out.println("ID: " + p.getId() + " | " + p.getNom() + " " + p.getPrenom()
                    + " | " + p.getSpecialite());
        }
    }

    public static int supprimerProfesseur(Scanner scanner, Professeur[] professeurs, int nbProfesseurs,
            UE[] catalogueUE,
            int nbUE) {
        if (nbProfesseurs == 0) {
            System.out.println("Aucun professeur a supprimer.");
            return nbProfesseurs;
        }

        System.out.print("ID du professeur a supprimer: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        int index = -1;
        for (int i = 0; i < nbProfesseurs; i++) {
            if (professeurs[i].getId() == id) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Professeur introuvable.");
            return nbProfesseurs;
        }

        for (int i = 0; i < nbUE; i++) {
            Matiere[] matieres = catalogueUE[i].getMatieres();
            for (int j = 0; j < matieres.length; j++) {
                Professeur prof = matieres[j].getProfesseur();
                if (prof != null && prof.getId() == id) {
                    matieres[j].setProfesseur(null);
                }
            }
        }

        for (int i = index; i < nbProfesseurs - 1; i++) {
            professeurs[i] = professeurs[i + 1];
        }
        professeurs[nbProfesseurs - 1] = null;

        System.out.println("Professeur supprime avec succes.");
        return nbProfesseurs - 1;
    }
}
