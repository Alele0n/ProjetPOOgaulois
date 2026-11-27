package Personnages;

public class Gaulois {
	private String nom;
	private int force;
	private int effetPotion = 1;
	
	public Gaulois(String nom, int force) {
		super();
		this.nom = nom;
		this.force = force;
	}

	public String getNom() {
		return nom;
	}
	
	public void parler(String texte) {
		System.out.println(prendreParole()+ "\""+texte+"\"");
		
	}
	
	private String prendreParole() {
		return "Le gaulois" + nom + ": ";
	}
	
	@Override
	public String toString() {
		return nom;
	}

	public void frapper(Romain romain) {
		String nomRomain = romain.getNom();
		int forceCoup = this.force/3;
		System.out.println(nom + "envoie un grand coup dans la machoire de"+nomRomain);
		romain.recevoirCoup(forceCoup);
	}
	
	public void boirePotion(int forcePotion) {
		force *= forcePotion;
	}
	
}
