package midterm_prep;
import java.util.ArrayList;
public class Song extends Media{
	private String artist;
	
	public Song(String title,String artist) {
		super(title);
		this.artist = artist;
	}
	
	public String getArtist() {
		return artist;
	}
	@Override
	public void play() {
		System.out.println("Plays" + artist);
	}
	
	public static void main(String args[]) {
		ArrayList<Media> mediaa = new ArrayList<>();
		
		Song s = new Song("Hi","Anna");
		Movie m = new Movie("Titanik",10);
		mediaa.add(s);
		mediaa.add(m);
		
		for(Media e: mediaa) {
			e.play();
			
			if(e instanceof Song) {
				Song se = (Song) e;
				System.out.println("Artist" + se.getArtist());
			}
		}
	}
}
