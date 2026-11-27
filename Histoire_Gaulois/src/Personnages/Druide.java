package Personnages;
import Objets.Chaudron;

public class Druide {
	private String nom;
	private int force;
	private Chaudron chaudron = new Chaudron();
	
	public Druide(String nom, int force) {
		this.nom = nom;
		this.force = force;
	}
	
	public void parler(String texte) {
		System.out.println(prendreParole()+ "\""+texte+"\"");
	}
	
	private String prendreParole() {
		return "Le Druide" + nom + ":";
	}
	
	public void fabriquerPotion(int quantite, int forcePotion) {
		chaudron.remplirChaudron(quantite, forcePotion);
		parler("J'ai concote "+quantite+" doses de potion magique.Elle a une force de "+ forcePotion+".");
		
	}
	
	public void booster(Gaulois gaulois) {
		boolean contienPotion = chaudron.resterPotion();
		String nomGaulois = gaulois.getNom();
		if(contienPotion) {
			if(nomGaulois == "Obelix") {
				parler("Non "+ nomGaulois + " Non!...Et tu le sais tres bien");
			}else {
				int forcePotion = chaudron.prendreLouche();
				gaulois.boirePotion(forcePotion);
				parler("Tiens "+ nomGaulois+" un peu de potion magique.");
			}
		}else {
			parler("Desole "+ nomGaulois +" il n'y a plus une seule goutte de potion");
		}
	}

	public String getNom() {
		return nom;
	}
	
	
}
