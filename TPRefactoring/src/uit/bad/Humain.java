package uit.bad;

public class Humain {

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
	
	public void manger() {
	    
	}

	public void boire() {
	    
	}



}
