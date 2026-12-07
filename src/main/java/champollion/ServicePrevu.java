package champollion;

public class ServicePrevu {
	private Enseignant enseignant;
	private UE ue;
	private int volumeCM;
	private int volumeTD;
	private int volumeTP;

	public ServicePrevu(Enseignant enseignant, UE ue, int volumeCM, int volumeTD, int volumeTP) {
		this.enseignant = enseignant;
		this.ue = ue;
		this.volumeCM = volumeCM;
		this.volumeTD = volumeTD;
		this.volumeTP = volumeTP;
	}

	public Enseignant getEnseignant() {
		return enseignant;
	}

	public UE getUe() {
		return ue;
	}

	public int getVolumeCM() {
		return volumeCM;
	}

	public int getVolumeTD() {
		return volumeTD;
	}

	public int getVolumeTP() {
		return volumeTP;
	}
}
