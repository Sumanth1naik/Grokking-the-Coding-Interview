// Define Song with an immutable title and getTitle().
//
// Define Playlist with an immutable name, an insertion-ordered collection of
// Song references, getName(), add(), clear(), and getSongs(). add() should
// reject a Song reference already in that playlist.
// PlaylistLibrary is provided. Do not modify it.
import java.util.*;
class Song{
    private String title;
    Song(String title){
        this.title = title;
    }

    public String getTitle(){
        return this.title;
    }

}
class Playlist{
    String name;
    ArrayList<Song> songList;

    Playlist(String name){
        this.name = name;
        this.songList = new ArrayList<>();
    }

    public String getName(){
        return this.name;
    }

    public boolean add(Song song){
        if(songList.contains(song))return false;
        songList.add(song);
        return true;
    }

    public void clear(){
        songList.clear();
    }

    public List<Song> getSongs(){
        return Collections.unmodifiableList(songList);
    }
    
}
class PlaylistLibrary {
    private final Map<String, Song> songsByTitle = new HashMap<>();
    private final Map<String, Playlist> playlistsByName = new HashMap<>();

    public PlaylistLibrary() {
    }

    public boolean addSong(String title) {
        if (songsByTitle.containsKey(title)) {
            return false;
        }
        songsByTitle.put(title, new Song(title));
        return true;
    }

    public boolean createPlaylist(String name) {
        if (playlistsByName.containsKey(name)) {
            return false;
        }
        playlistsByName.put(name, new Playlist(name));
        return true;
    }

    public boolean addToPlaylist(String playlistName, String songTitle) {
        Playlist playlist = playlistsByName.get(playlistName);
        Song song = songsByTitle.get(songTitle);
        return playlist != null && song != null && playlist.add(song);
    }

    public boolean clearPlaylist(String name) {
        Playlist playlist = playlistsByName.get(name);
        if (playlist == null) {
            return false;
        }
        playlist.clear();
        return true;
    }

    public int songCount() {
        return songsByTitle.size();
    }

    public String[] playlistSongs(String name) {
        Playlist playlist = playlistsByName.get(name);
        if (playlist == null) {
            return new String[0];
        }
        List<Song> songs = playlist.getSongs();
        String[] titles = new String[songs.size()];
        for (int i = 0; i < songs.size(); i++) {
            titles[i] = songs.get(i).getTitle();
        }
        return titles;
    }
}

/**
 * Your PlaylistLibrary object will be instantiated and called as such:
 * PlaylistLibrary obj = new PlaylistLibrary();
 * boolean param_1 = obj.addSong(title);
 * boolean param_2 = obj.createPlaylist(name);
 * boolean param_3 = obj.addToPlaylist(playlistName, songTitle);
 * boolean param_4 = obj.clearPlaylist(name);
 * int param_5 = obj.songCount();
 * String[] param_6 = obj.playlistSongs(name);
 */