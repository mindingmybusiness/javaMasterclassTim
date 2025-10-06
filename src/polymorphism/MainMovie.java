package polymorphism;

import java.util.Scanner;

public class MainMovie {
	
	public static void main(String args[]) {
//		Movie movie = new Adventure("Badla");
//		movie.watchMovie();
//		
//		SciFi sci = new SciFi("Naruto");
//		sci.watchMovie();
//		
//		
		//This is called a factory method where calling code need not know the object details and its creation
//		Movie theMovie = Movie.getMovie("SciFi", "Naruto");
//		theMovie.watchMovie();
		
		Scanner s = new Scanner(System.in);
		while(true) {
			System.out.println("Enter type (A for Adventure, C for Comedy, +"
					+ "S for Science Fiction, or Q to Quit");
			String type = s.nextLine();
			if("Qq".contains(type)) {
				break;
			}
			System.out.println("Enter movie title");
			String title = s.nextLine();
			
			Movie movie = Movie.getMovie(type, title);
			movie.watchMovie();
		}
	}

}
;