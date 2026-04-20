import java.util.Scanner;

public class UE {
    private String nom;
    private Matiere[] matieres;

    public UE(String nom, Matiere[] matieres) {
        this.nom = nom;
        this.matieres = matieres;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Matiere[] getMatieres() {
        return matieres;
    }

    public void setMatieres(Matiere[] matieres) {
        this.matieres = matieres;
    }

    public static int ajouterUE(Scanner scanner, UE[] catalogueUE, int nbUE, Professeur[] professeurs,
            int nbProfesseurs) {
        System.out.print("Nom de l'UE: ");
        String nomUE = scanner.nextLine();
        System.out.print("Nombre de matieres dans cette UE: ");
        int nbMatieres = scanner.nextInt();
        scanner.nextLine();

        Matiere[] matieres = new Matiere[nbMatieres];
        for (int i = 0; i < nbMatieres; i++) {
            System.out.println("\nMatiere " + (i + 1));
            System.out.print("Nom: ");
            String nomMatiere = scanner.nextLine();
            System.out.print("Coefficient: ");
            double coefficient = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("ID professeur (0 = aucun): ");
            int idProf = scanner.nextInt();
            scanner.nextLine();

            Professeur professeur = null;
            for (int j = 0; j < nbProfesseurs; j++) {
                if (professeurs[j].getId() == idProf) {
                    professeur = professeurs[j];
                    break;
                }
            }

            matieres[i] = new Matiere(nomMatiere, coefficient, professeur);
        }

        catalogueUE[nbUE] = new UE(nomUE, matieres);
        System.out.println("UE ajoutee avec succes.");
        return nbUE + 1;
    }
}
