import java.util.*;
import java.util.stream.Collectors;

// ==========================================
// PARTEA I - ANGAJAȚI (LAMBDAS & STREAMS)
// ==========================================

class Employee {
    private String name;
    private String department;
    private double salary;

    public Employee(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }

    @Override
    public String toString() {
        return String.format("Employee{name='%s', dept='%s', salary=%.2f}", name, department, salary);
    }
}

class EmployeeManager {
    private List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee e) { employees.add(e); }

    // Filtrează angajații după departament
    public List<Employee> getDepartmentEmployees(String department) {
        return employees.stream()
                .filter(e -> e.getDepartment().equalsIgnoreCase(department))
                .collect(Collectors.toList());
    }

    // Returnează numele sortate crescător după salariu
    public List<String> getNamesSortedBySalary() {
        return employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary))
                .map(Employee::getName)
                .collect(Collectors.toList());
    }

    // Returnează numele celor cu salariu peste prag
    public List<String> getHighEarnerNames(double threshold) {
        return employees.stream()
                .filter(e -> e.getSalary() > threshold)
                .map(Employee::getName)
                .collect(Collectors.toList());
    }

    // Concatenează toate numele folosind joining
    public String getRosterLine() {
        return employees.stream()
                .map(Employee::getName)
                .collect(Collectors.joining(" | "));
    }

    // Afișează angajații dintr-un departament folosind forEach
    public void printByDepartment(String department) {
        employees.stream()
                .filter(e -> e.getDepartment().equalsIgnoreCase(department))
                .forEach(System.out::println); // Method reference
    }
}

// ==========================================
// PARTEA II - CATALOG MUZICAL
// ==========================================

enum Genre { POP, ROCK, JAZZ, CLASSICAL, HIP_HOP }

class Song {
    String title, artist;
    Genre genre;
    int durationSeconds, playCount;

    public Song(String title, String artist, Genre genre, int duration, int playCount) {
        this.title = title;
        this.artist = artist;
        this.genre = genre;
        this.durationSeconds = duration;
        this.playCount = playCount;
    }

    @Override
    public String toString() {
        return title + " - " + artist + " [" + genre + "]";
    }
}

class SongCatalog {
    private List<Song> songs = new ArrayList<>();

    public void addSong(Song s) { songs.add(s); }

    public List<Song> getSongsByGenre(Genre genre) {
        return songs.stream().filter(s -> s.genre == genre).collect(Collectors.toList());
    }

    public List<String> getTitlesSortedAlphabetically() {
        return songs.stream().map(s -> s.title).sorted().collect(Collectors.toList());
    }

    public List<String> getTopPlayedTitles(int n) {
        return songs.stream()
                .sorted((s1, s2) -> Integer.compare(s2.playCount, s1.playCount))
                .limit(n)
                .map(s -> s.title)
                .collect(Collectors.toList());
    }

    public List<String> getArtistSongTitles(String artist) {
        return songs.stream()
                .filter(s -> s.artist.equalsIgnoreCase(artist))
                .map(s -> s.title)
                .sorted()
                .collect(Collectors.toList());
    }

    public String getPlaylistLine(Genre genre) {
        return songs.stream()
                .filter(s -> s.genre == genre)
                .map(s -> s.title)
                .collect(Collectors.joining(" -> "));
    }
}

// ==========================================
// MAIN - TESTARE
// ==========================================

public class App {
    public static void main(String[] args) {
        // --- Test Angajați ---
        System.out.println("=== TEST ANGAJATI ===");
        EmployeeManager em = new EmployeeManager();
        em.addEmployee(new Employee("Andrei", "IT", 7000));
        em.addEmployee(new Employee("Maria", "HR", 5000));
        em.addEmployee(new Employee("Ionut", "IT", 9000));
        em.addEmployee(new Employee("Elena", "Sales", 4500));
        em.addEmployee(new Employee("Dan", "IT", 3000));
        em.addEmployee(new Employee("Ana", "HR", 5500));
        em.addEmployee(new Employee("George", "Sales", 6000));
        em.addEmployee(new Employee("Victoria", "IT", 12000));

        System.out.println("Lista sortata dupa salariu: " + em.getNamesSortedBySalary());
        System.out.println("Angajati IT:");
        em.printByDepartment("IT");
        System.out.println("Roster: " + em.getRosterLine());

        // --- Test Melodii ---
        System.out.println("\n=== TEST MELODII ===");
        SongCatalog catalog = new SongCatalog();
        catalog.addSong(new Song("Song 1", "Artist A", Genre.ROCK, 200, 1500));
        catalog.addSong(new Song("Song 2", "Artist B", Genre.POP, 180, 3000));
        catalog.addSong(new Song("Song 3", "Artist A", Genre.ROCK, 240, 500));
        catalog.addSong(new Song("Song 4", "Artist C", Genre.JAZZ, 300, 1200));
        catalog.addSong(new Song("Song 5", "Artist B", Genre.POP, 150, 4500));
        // ... (poti adauga pana la 15 piese similare)

        System.out.println("Top 3 piese: " + catalog.getTopPlayedTitles(3));
        System.out.println("Playlist POP: " + catalog.getPlaylistLine(Genre.POP));
        System.out.println("Titluri alfabetice: " + catalog.getTitlesSortedAlphabetically());
    }
}