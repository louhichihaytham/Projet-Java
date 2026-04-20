import java.util.Scanner;

public class Etudiant {
    private int id;
    private String nom;
    private String prenom;
    private NoteUE[] notesParUE;

    public Etudiant(int id, String nom, String prenom, NoteUE[] notesParUE) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.notesParUE = notesParUE;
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

    public String getNomComplet() {
        return nom + " " + prenom;
    }

    public NoteUE[] getNotesParUE() {
        return notesParUE;
    }

    public void setNotesParUE(NoteUE[] notesParUE) {
        this.notesParUE = notesParUE;
    }

    public double calculerMoyenneGenerale() {
        double sommePonderee = 0;
        double sommeCoef = 0;

        for (int i = 0; i < notesParUE.length; i++) {
            NoteUE noteUE = notesParUE[i];
            NoteMatiere[] notesMatieres = noteUE.getNotesMatieres();
            for (int j = 0; j < notesMatieres.length; j++) {
                NoteMatiere note = notesMatieres[j];
                double coef = note.getMatiere().getCoefficient();
                sommePonderee += note.calculerMoyenne() * coef;
                sommeCoef += coef;
            }
        }

        if (sommeCoef == 0) {
            return 0;
        }
        return sommePonderee / sommeCoef;
    }

    public static int ajouterEtudiant(Scanner scanner, Etudiant[] etudiants, int nbEtudiants, UE[] catalogueUE,
            int nbUE) {
        System.out.print("ID etudiant: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Nom: ");
        String nom = scanner.nextLine();
        System.out.print("Prenom: ");
        String prenom = scanner.nextLine();

        NoteUE[] notesParUE = new NoteUE[nbUE];

        for (int i = 0; i < nbUE; i++) {
            UE ue = catalogueUE[i];
            Matiere[] matieres = ue.getMatieres();
            NoteMatiere[] notesMatieres = new NoteMatiere[matieres.length];

            System.out.println("\nSaisie des notes pour l'UE: " + ue.getNom());
            for (int j = 0; j < matieres.length; j++) {
                Matiere m = matieres[j];
                System.out.print("- " + m.getNom() + " | DS: ");
                double ds = scanner.nextDouble();
                scanner.nextLine();
                System.out.print("- " + m.getNom() + " | Examen: ");
                double examen = scanner.nextDouble();
                scanner.nextLine();
                notesMatieres[j] = new NoteMatiere(m, ds, examen);
            }

            notesParUE[i] = new NoteUE(ue, notesMatieres);
        }

        etudiants[nbEtudiants] = new Etudiant(id, nom, prenom, notesParUE);
        System.out.println("Etudiant ajoute avec succes.");
        return nbEtudiants + 1;
    }

    public static void modifierNotesEtudiant(Scanner scanner, Etudiant[] etudiants, int nbEtudiants) {
        System.out.print("ID de l'etudiant: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        int index = trouverIndexEtudiantParId(etudiants, nbEtudiants, id);
        if (index == -1) {
            System.out.println("Etudiant introuvable.");
            return;
        }

        Etudiant e = etudiants[index];
        for (int i = 0; i < e.getNotesParUE().length; i++) {
            NoteUE noteUE = e.getNotesParUE()[i];
            System.out.println("\nUE: " + noteUE.getUe().getNom());
            for (int j = 0; j < noteUE.getNotesMatieres().length; j++) {
                NoteMatiere nm = noteUE.getNotesMatieres()[j];
                System.out.println("Matiere: " + nm.getMatiere().getNom());
                System.out.print("Nouveau DS: ");
                nm.setDs(scanner.nextDouble());
                scanner.nextLine();
                System.out.print("Nouveau Examen: ");
                nm.setExamen(scanner.nextDouble());
                scanner.nextLine();
            }
        }

        System.out.println("Notes modifiees.");
    }

    public static void afficherEtudiantsEtMoyennes(Etudiant[] etudiants, int nbEtudiants) {
        System.out.println("\n========== LISTE DES ETUDIANTS ==========");
        for (int i = 0; i < nbEtudiants; i++) {
            afficherDetailsEtudiant(etudiants[i]);
            System.out.println("-----------------------------------------");
        }
    }

    public static void rechercherEtudiant(Scanner scanner, Etudiant[] etudiants, int nbEtudiants) {
        System.out.print("Entrer l'ID a rechercher: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        int index = trouverIndexEtudiantParId(etudiants, nbEtudiants, id);

        if (index == -1) {
            System.out.println("Etudiant introuvable.");
            return;
        }

        System.out.println("Etudiant trouve:");
        afficherDetailsEtudiant(etudiants[index]);
    }

    public static int supprimerEtudiant(Scanner scanner, Etudiant[] etudiants, int nbEtudiants) {
        if (nbEtudiants == 0) {
            System.out.println("Aucun etudiant a supprimer.");
            return nbEtudiants;
        }

        System.out.print("ID de l'etudiant a supprimer: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        int index = trouverIndexEtudiantParId(etudiants, nbEtudiants, id);
        if (index == -1) {
            System.out.println("Etudiant introuvable.");
            return nbEtudiants;
        }

        for (int i = index; i < nbEtudiants - 1; i++) {
            etudiants[i] = etudiants[i + 1];
        }
        etudiants[nbEtudiants - 1] = null;

        System.out.println("Etudiant supprime avec succes.");
        return nbEtudiants - 1;
    }

    public static void afficherDetailsEtudiant(Etudiant e) {
        System.out.println("ID: " + e.getId() + " | Nom: " + e.getNom() + " | Prenom: " + e.getPrenom());
        NoteUE[] notesParUE = e.getNotesParUE();

        for (int i = 0; i < notesParUE.length; i++) {
            NoteUE noteUE = notesParUE[i];
            double moyUE = noteUE.calculerMoyenneUE();
            System.out.println("  UE: " + noteUE.getUe().getNom() + " | Moyenne UE: " + arrondir2(moyUE));

            NoteMatiere[] notesMatieres = noteUE.getNotesMatieres();
            for (int j = 0; j < notesMatieres.length; j++) {
                NoteMatiere nm = notesMatieres[j];
                double moyMatiere = nm.calculerMoyenne();
                System.out.println(
                        "    * " + nm.getMatiere().getNom()
                                + " (coef " + arrondir2(nm.getMatiere().getCoefficient()) + ")"
                                + " | Prof="
                                + (nm.getMatiere().getProfesseur() == null
                                        ? "Aucun"
                                        : nm.getMatiere().getProfesseur().getNomComplet())
                                + " | DS=" + arrondir2(nm.getDs())
                                + " | Ex=" + arrondir2(nm.getExamen())
                                + " | Moy=" + arrondir2(moyMatiere));
            }
        }
        System.out.println("  => Moyenne generale: " + arrondir2(e.calculerMoyenneGenerale()));
    }

    public static int trouverIndexEtudiantParId(Etudiant[] etudiants, int nbEtudiants, int id) {
        for (int i = 0; i < nbEtudiants; i++) {
            if (etudiants[i].getId() == id) {
                return i;
            }
        }
        return -1;
    }

    private static double arrondir2(double valeur) {
        return Math.round(valeur * 100.0) / 100.0;
    }
}
