package uit.bad;

public class Humain implements Consommation {

	protected String nom;
	protected String prenom;
	protected int age;
	
	public void details() {
	    System.out.println(toString());
	}

//	 method cannot be moved , since no possible targets have been found
// 
	@Override
	public String toString() {
		return nom + " " + prenom + ", âge : " + age;
	}
	
	@Override
	public void manger() {
	    
	}

	@Override
	public void boire() {
	    
	}
	
	public void ami(Humain h) {
	    System.out.println(this.nom + " est ami avec " + h.nom);
	}



}
