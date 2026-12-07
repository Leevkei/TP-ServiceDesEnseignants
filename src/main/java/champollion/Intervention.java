package champollion;
import java.util.Date;
public class Intervention{
    private Date debut;
    private int duree;
    private boolean annulee=false;
    private int heureDebut;
    private final Salle lieu;
    private final UE matiere;
    private final Enseignant intervenant;
    private TypeIntervention type;
    public Intervention(Date debut, int duree, int heureDebut, Salle lieu,UE matiere, Enseignant intervenant, TypeIntervention type){
        this.debut=debut;
        this.duree=duree;
        this.heureDebut=heureDebut;
        this.lieu=lieu;
        this.matiere=matiere;
        this.intervenant=intervenant;
        this.type=type;
    }
    public Date getDebut() {
        return debut;
    }

    public int getDuree() {
        return duree;
    }
    public boolean isAnnulee() {
        return annulee;
    }
    public void setAnnulee(boolean annulee) {
        this.annulee = annulee;
    }
    public int getHeureDebut() {
        return heureDebut;
    }
    public Salle getLieu() {
        return lieu;
    }
    public UE getMatiere() {
        return matiere;
    }
    public Enseignant getIntervenant() {
        return intervenant;
    }
    public TypeIntervention getType() {
        return type;
    }
}
