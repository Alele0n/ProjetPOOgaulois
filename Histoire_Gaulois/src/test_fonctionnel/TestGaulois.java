package test_fonctionnel;
import Personnages.Druide;
import Personnages.Gaulois;
import Personnages.Romain;

public class TestGaulois {
	public static void main(String[] args) {
		Gaulois asterix = new Gaulois("Asterix", 8);
		Gaulois obelix = new Gaulois("Obelix", 16);
		Romain brutus = new Romain("Brutus", 24);
		Druide panoramix = new Druide("Panoramix", 2);
		
		panoramix.fabriquerPotion(1, 3);
		panoramix.booster(obelix);
		panoramix.booster(asterix);
		asterix.frapper(brutus);
		asterix.frapper(brutus);
		asterix.frapper(brutus);
	}
}
