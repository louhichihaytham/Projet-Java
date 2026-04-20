import java.util.Scanner;

public class App {
    private static int MAX_UE = 10;
    private static int MAX_ETUDIANTS = 200;
    private static int MAX_PROFESSEURS = 100;

    private static Scanner scanner = new Scanner(System.in);

    private static UE[] catalogueUE = new UE[MAX_UE];
    private static int nbUE = 0;

    private static Etudiant[] etudiants = new Etudiant[MAX_ETUDIANTS];
    private static int nbEtudiants = 0;

    private static Professeur[] professeurs = new Professeur[MAX_PROFESSEURS];
    private static int nbProfesseurs = 0;

    public static void main(String[] args) {
        boolean quitter = false;

        while (!quitter) {
            afficherMenu();
            System.out.print("Votre choix: ");
            int choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {
                case 1:
                    nbUE = UE.ajouterUE(scanner, catalogueUE, nbUE, professeurs, nbProfesseurs);
                    break;
                case 2:
                    nbProfesseurs = Professeur.ajouterProfesseur(scanner, professeurs, nbProfesseurs);
                    break;
                case 3:
                    Professeur.afficherProfesseurs(professeurs, nbProfesseurs);
                    break;
                case 4:
                    nbEtudiants = Etudiant.ajouterEtudiant(scanner, etudiants, nbEtudiants, catalogueUE, nbUE);
                    break;
                case 5:
                    Etudiant.modifierNotesEtudiant(scanner, etudiants, nbEtudiants);
                    break;
                case 6:
                    Etudiant.afficherEtudiantsEtMoyennes(etudiants, nbEtudiants);
                    break;
                case 7:
                    Etudiant.rechercherEtudiant(scanner, etudiants, nbEtudiants);
                    break;
                case 8:
                    nbEtudiants = Etudiant.supprimerEtudiant(scanner, etudiants, nbEtudiants);
                    break;
                case 9:
                    nbProfesseurs = Professeur.supprimerProfesseur(scanner, professeurs, nbProfesseurs, catalogueUE,
                            nbUE);
                    break;
                case 10:
                    afficherStatistiques();
                    break;
                case 0:
                    quitter = true;
                    System.out.println("Au revoir.");
                    break;
                default:
                    System.out.println("Choix invalide. Veuillez recommencer.");
            }
        }
    }

    private static void afficherMenu() {
        System.out.println("\n========== GESTION DES NOTES ==========");
        System.out.println("1. Ajouter UE et matieres");
        System.out.println("2. Ajouter professeur");
        System.out.println("3. Afficher professeurs");
        System.out.println("4. Ajouter etudiant et notes");
        System.out.println("5. Modifier notes d'un etudiant");
        System.out.println("6. Afficher etudiants");
        System.out.println("7. Rechercher etudiant");
        System.out.println("8. Supprimer etudiant");
        System.out.println("9. Supprimer professeur");
        System.out.println("10. Afficher statistiques");
        System.out.println("0. Quitter");
        System.out.println("=======================================");
    }

    private static void afficherStatistiques() {
        double sommeMoyennes = 0;
        int nbAdmis = 0;

        Etudiant meilleur = etudiants[0];
        Etudiant moinsBon = etudiants[0];

        double meilleurMoy = meilleur.calculerMoyenneGenerale();
        double moinsBonneMoy = meilleurMoy;

        for (int i = 0; i < nbEtudiants; i++) {
            Etudiant e = etudiants[i];
            double moy = e.calculerMoyenneGenerale();

            sommeMoyennes += moy;
            if (moy >= 10) {
                nbAdmis++;
            }
            if (moy > meilleurMoy) {
                meilleurMoy = moy;
                meilleur = e;
            }
            if (moy < moinsBonneMoy) {
                moinsBonneMoy = moy;
                moinsBon = e;
            }
        }

        double moyenneClasse = sommeMoyennes / nbEtudiants;
        double tauxReussite = (nbAdmis * 100.0) / nbEtudiants;

        System.out.println("\n========== STATISTIQUES ==========");
        System.out.println("Nombre d'etudiants: " + nbEtudiants);
        System.out.println("Moyenne generale de la classe: " + arrondir2(moyenneClasse));
        System.out.println("Taux de reussite (>=10): " + arrondir2(tauxReussite) + "%");
        System.out.println("Meilleur etudiant: " + meilleur.getNom() + " " + meilleur.getPrenom()
                + " (ID " + meilleur.getId() + ") - Moyenne: " + arrondir2(meilleurMoy));
        System.out.println("Etudiant le moins performant: " + moinsBon.getNom() + " " + moinsBon.getPrenom()
                + " (ID " + moinsBon.getId() + ") - Moyenne: " + arrondir2(moinsBonneMoy));

        if (nbUE > 0) {
            System.out.println("\nMoyenne par UE:");
            for (int i = 0; i < nbUE; i++) {
                UE ue = catalogueUE[i];
                double sommeUE = 0;
                for (int j = 0; j < nbEtudiants; j++) {
                    sommeUE += etudiants[j].getNotesParUE()[i].calculerMoyenneUE();
                }
                System.out.println("- " + ue.getNom() + ": " + arrondir2(sommeUE / nbEtudiants));
            }
        }
    }

    private static double arrondir2(double valeur) {
        return Math.round(valeur * 100.0) / 100.0;
    }
}
