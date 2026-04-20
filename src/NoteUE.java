public class NoteUE {
    private UE ue;
    private NoteMatiere[] notesMatieres;

    public NoteUE(UE ue, NoteMatiere[] notesMatieres) {
        this.ue = ue;
        this.notesMatieres = notesMatieres;
    }

    public UE getUe() {
        return ue;
    }

    public void setUe(UE ue) {
        this.ue = ue;
    }

    public NoteMatiere[] getNotesMatieres() {
        return notesMatieres;
    }

    public void setNotesMatieres(NoteMatiere[] notesMatieres) {
        this.notesMatieres = notesMatieres;
    }

    public double calculerMoyenneUE() {
        double sommePonderee = 0;
        double sommeCoef = 0;

        for (int i = 0; i < notesMatieres.length; i++) {
            NoteMatiere note = notesMatieres[i];
            double moyenneMatiere = note.calculerMoyenne();
            double coef = note.getMatiere().getCoefficient();
            sommePonderee += moyenneMatiere * coef;
            sommeCoef += coef;
        }

        if (sommeCoef == 0) {
            return 0;
        }
        return sommePonderee / sommeCoef;
    }
}
