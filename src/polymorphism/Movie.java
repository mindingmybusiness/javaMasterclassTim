package polymorphism;

public class Movie {
	
	private String title;

	public Movie(String title) {
		this.title = title;
	}
	
	public void watchMovie() {
		String instanceType = this.getClass().getSimpleName();
		System.out.println(title + " is a "+instanceType+ " movie");
		//System.out.printf(".. %s %n".repeat(3), "Movie starts", "Movie running", "Movie ends");

	}
	
	//The below is a factory method, it is static and can be called from anywhere
	public static Movie getMovie(String type, String title) {
		return switch(type.toUpperCase().charAt(0)) {
			case 'A' -> new Adventure(title);
			case 'C' -> new Comedy(title);
			case 'S' -> new SciFi(title);
			case 'D' -> new Documentary(title);
			default -> new Movie(title);
			
		};
	}

}

class Adventure extends Movie{
	public Adventure(String title) {
		super(title);
	}

	@Override
	public void watchMovie() {
		super.watchMovie();
		System.out.printf(".. %s %n".repeat(3), "Pleasant scene", "Scary music", "Something bad happens");
	}
}

class Comedy extends Movie{
	public Comedy(String title) {
		super(title);
	}

	@Override
	public void watchMovie() {
		super.watchMovie();
		System.out.printf(".. %s %n".repeat(3), "Something funny happens", "Funny happens", "Happy ending");
	}
	
	public void watchComedy() {
		System.out.println("Watching comedy...");
	}
}
class SciFi extends Movie{
	public SciFi(String title) {
		super(title);
	}

	@Override
	public void watchMovie() {
		super.watchMovie();
		System.out.printf(".. %s %n".repeat(3), "Planetary devastation", "Sage mode", "Ninjutsu");
	}
}
class Documentary extends Movie{
	public Documentary(String title) {
		super(title);
	}

	@Override
	public void watchMovie() {
		super.watchMovie();
		System.out.printf(".. %s %n".repeat(3), "The beginning", "The middle", "The end");
	}
}
