package uit.bad;

public class Femme extends Humain{ 
	    public Femme(String nom, String prenom, int age) {
	        this.nom = nom;
	        this.prenom = prenom;
	        this.age = age;
	    }
	    
	    public static void main(String[] args) {
	        Homme h = new Homme("Randrianarison", "Stephano", 24);
	        Femme f = new Femme("Fitiavana", "Fenosoa", 22);
	        f.ami(h);
	    }
	    
	    public void ami(Humain h, int duree) {
	        System.out.println(this.nom + " est ami avec " + h.nom + " pendant " + duree + " jours.");
	    }
	    
	    public void ami(Humain h) {
	        ami(h, 100);
	    }

}
