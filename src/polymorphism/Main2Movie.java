package polymorphism;

public class Main2Movie {
	
	public static void main(String args[]) {
		//Movie movi?e = Movie.getMovie("A", "Jaws");
		
		//classCastexception
		//Adventure adv = (Adventure)Movie.getMovie("C", "Jaws");
		Adventure adv = (Adventure)Movie.getMovie("A", "Jaws");
		adv.watchMovie();
		
		System.out.println("----------");
		
		Object unknownObject = Movie.getMovie("C", "Tamasha");
		System.out.println(unknownObject.getClass().getSimpleName());
		if(unknownObject.getClass().getSimpleName().equals("Comedy")) {
			Comedy c = (Comedy)unknownObject;
			c.watchComedy();
		}else if(unknownObject instanceof Adventure) {
			Adventure a = (Adventure) unknownObject;
			a.watchMovie();
			 
		}
	}

}
