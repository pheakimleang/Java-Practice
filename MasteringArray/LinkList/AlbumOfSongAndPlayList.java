package MasteringArray.LinkList;

import java.util.ArrayList;
import java.util.LinkedList;

public class AlbumOfSongAndPlayList {
    public static void main (String[]args) {
        Album album = new Album("Master of Puppets", "Metallica");
        album.addSong("Battery", 5.13);
        album.addSong("Master of Puppets", 8.35);
        album.addSong("The Thing That Should Not Be", 6.58);
        album.addSong("Welcome Home (Sanitarium)", 6.27);
        album.addSong("Disposable Heroes", 8.17);
        album.addSong("sienna", 3.10);

        LinkedList<Song> reiyList = new LinkedList<>();
        album.addToPlayList(1,reiyList);
        album.addToPlayList(5,reiyList);
        album.addToPlayList("sienna",reiyList);
        System.out.println(reiyList);
        album.printAlbumDetail();

    }
    public static class Song{
        private String title;
        private double duration;

        public Song(String title, double duration){
            this.title = title;
            this.duration = duration;
        }

        public String getTitle(){
            return title;
        }

        public String toString(){
            return String.format("%s: %.2f", title, duration);
        }
    }

    public static class Album{
        private String name;
        private String artist;
        private ArrayList<Song> songs;

        public Album(String name, String artist){
            this.name = name;
            this.artist = artist;
            songs = new ArrayList<>();
        }

        private Song findSong(String title){
            int indexFound = 0;
            for (Song songList : songs){
                if (songList.getTitle().equalsIgnoreCase(title)){
                    return songs.get(indexFound);
                }
                indexFound++;
            }
            return null;
        }

        public boolean addSong(String title, double duration){
            if (findSong(title) == null){
                songs.add(new Song(title, duration));
                return true;
            }
            return false;
        }

        public boolean addToPlayList(int numberOfTrack, LinkedList<Song> playList){
            int trackIndex = numberOfTrack - 1;
            if (trackIndex >= 0 && trackIndex < songs.size()){
                playList.add(songs.get(trackIndex));
                return true;
            }
            return false;
        }

        public boolean addToPlayList(String title, LinkedList<Song> playList){
            Song song = findSong(title);
            if (song != null){
                playList.add(song);
                return true;
            }
            return false;
        }

        public void printAlbumDetail(){
            System.out.printf("Album name: %s\n" +
                    "By: %s", name, artist);
        }
    }
}
