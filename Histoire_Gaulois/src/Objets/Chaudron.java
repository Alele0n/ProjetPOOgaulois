package Objets;

public class Chaudron {
	private int quantitePotion;
	private int forcePotion;
	
	public void remplirChaudron(int quantite, int forcePotion) {
		this.quantitePotion = quantite;
		this.forcePotion = forcePotion;
	}
	
	public boolean resterPotion() {
		if(quantitePotion < 1) {
			return false;
		}else {
			return true;
		}
	}
	public int prendreLouche() {
		quantitePotion -= 1;
		return forcePotion;
	}
}
