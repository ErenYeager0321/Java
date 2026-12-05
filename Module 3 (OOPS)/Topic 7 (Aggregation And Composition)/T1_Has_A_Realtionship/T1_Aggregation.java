package T1_Has_A_Realtionship;
// Aggregation Means Class which is Aggregating Can Be Independently Use Without Aggregating But Composition int Independent
/*
 *1. Aggregation in Java
Aggregation is a weak HAS-A relationship between two classes, where one class contains a reference to
another class, but both can exist independently.
In simple words, one object uses another object, but its existence does not depend on it.
 
class Teacher {
    String name;
    Teacher(String name) {
        this.name = name;
    }
}
class Department {
    String deptName;
    Teacher teacher;
    Department(String deptName, Teacher teacher) {
        this.deptName = deptName;
        this.teacher = teacher;
    }
    void display() {
        System.out.println(deptName);
        System.out.println(teacher.name);
    }
}
public class Main {
    public static void main(String[] args) {
        Teacher t = new Teacher("Rahul");
        Department d = new Department("CSIT", t);
        d.display();
    }
} Output :
CSIT
Rahul

Explanation:
1. First, we create a Teacher object.
2. Then, we pass that object to the Department constructor.
3. Department stores the reference of the Teacher.
4. Both objects have independent lifecycles.

This is Aggregation.
 */

class Song {
	String title;
	String artist;
}
	
class Playlist {
	Song track;// track is obj of Song
	
	void playSong(Song banger) {
		track = banger;
		System.out.println("Now Playing: " + track.title);
		System.out.println("Artist: " + track.artist);
	}
}

public class T1_Aggregation {
	public static void main(String[] args) {
		Song hitSong = new Song();
		hitSong.title = "Kolaveri Di";
		hitSong.artist = "Dhanush";
		
		Playlist myPlaylist = new Playlist();
		myPlaylist.track = hitSong;
		
		myPlaylist.playSong(hitSong);
		
		System.out.println("This song is fire! It's also on my friend's playlist!");
		System.out.println("Song: " + hitSong.title + " by " + hitSong.artist);
		}
}
