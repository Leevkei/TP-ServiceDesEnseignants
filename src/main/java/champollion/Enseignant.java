package champollion;
import java.util.ArrayList;
import java.util.List;
/**
 * Un enseignant est caractérisé par les informations suivantes : son nom, son adresse email, et son service prévu,
 * et son emploi du temps.
 */
public class Enseignant extends Personne {
    private List<ServicePrevu> servicePrevus = new ArrayList<>();
    private List<Intervention> interventionsPlannifiees = new ArrayList<>();
    public Enseignant(String nom, String email) {

        super(nom, email);
    }

    /**
     * Calcule le nombre total d'heures prévues pour cet enseignant en "heures équivalent TD" Pour le calcul : 1 heure
     * de cours magistral vaut 1,5 h "équivalent TD" 1 heure de TD vaut 1h "équivalent TD" 1 heure de TP vaut 0,75h
     * "équivalent TD"
     *
     * @return le nombre total d'heures "équivalent TD" prévues pour cet enseignant, arrondi à l'entier le plus proche
     *
     */
    public int heuresPrevues() {
        double t = 0;
        for (ServicePrevu s : servicePrevus) {
            t += s.getVolumeCM() * 1.5 + s.getVolumeTD() + s.getVolumeTP() * 0.75;
        }
        return (int) Math.round(t);
    }

    /**
     * Calcule le nombre total d'heures prévues pour cet enseignant dans l'UE spécifiée en "heures équivalent TD" Pour
     * le calcul : 1 heure de cours magistral vaut 1,5 h "équivalent TD" 1 heure de TD vaut 1h "équivalent TD" 1 heure
     * de TP vaut 0,75h "équivalent TD"
     *
     * @param ue l'UE concernée
     *
     * @return le nombre total d'heures "équivalent TD" prévues pour cet enseignant, arrondi à l'entier le plus proche
     *
     */
    public int heuresPrevuesPourUE(UE ue){
        double t = 0;
        for (ServicePrevu s : servicePrevus) {
            if (s.getUe()==ue) {
                t += s.getVolumeCM() * 1.5 + s.getVolumeTD() + s.getVolumeTP() * 0.75;
            }
        }
        return (int) Math.round(t);
    }

    /**
     * Ajoute un enseignement au service prévu pour cet enseignant
     *
     * @param ue l'UE concernée
     * @param volumeCM le volume d'heures de cours magistral
     * @param volumeTD le volume d'heures de TD
     * @param volumeTP le volume d'heures de TP
     */
    public void ajouteEnseignement(UE ue, int volumeCM, int volumeTD, int volumeTP) {
        servicePrevus.add(new ServicePrevu(this ,ue, volumeCM, volumeTD, volumeTP));
    }
    public boolean enSousService() {
        return heuresPrevues() < 192;
    }
    public void plannifierIntervention(Intervention i) {
        if(i.getIntervenant()!=this){
            throw new IllegalArgumentException("Cette intervention est faite par un autre enseignant !");

        }
        if(i.getDuree()> resteAPlanifier(i.getMatiere(),i.getType())){
            throw new IllegalArgumentException("Cette intervention dépasse le volume d'heures prévu pour cette matière !");
        }
        interventionsPlannifiees.add(i);
    }
    public int resteAPlanifier(UE ue, TypeIntervention type) {
        int prevu = 0;
        for (ServicePrevu s : servicePrevus) {
            if (s.getUe() == ue) {
                if (type == TypeIntervention.CM) {
                    prevu += s.getVolumeCM();
                } else if (type == TypeIntervention.TD) {
                    prevu += s.getVolumeTD();
                } else {
                    prevu += s.getVolumeTP();
                }
            }
        }

        int p= 0;
        for (Intervention i : interventionsPlannifiees) {
            if (i.getMatiere() == ue && i.getType() == type && !i.isAnnulee()) {
                p += i.getDuree();
            }
        }
        return prevu - p;
    }

}
