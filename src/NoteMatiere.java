public class NoteMatiere {
    private Matiere matiere;
    private double ds;
    private double examen;

    public NoteMatiere(Matiere matiere, double ds, double examen) {
        this.matiere = matiere;
        this.ds = ds;
        this.examen = examen;
    }

    public Matiere getMatiere() {
        return matiere;
    }

    public void setMatiere(Matiere matiere) {
        this.matiere = matiere;
    }

    public double getDs() {
        return ds;
    }

    public void setDs(double ds) {
        this.ds = ds;
    }

    public double getExamen() {
        return examen;
    }

    public void setExamen(double examen) {
        this.examen = examen;
    }

    public double calculerMoyenne() {
        return ds * 0.4 + examen * 0.6;
    }
}
