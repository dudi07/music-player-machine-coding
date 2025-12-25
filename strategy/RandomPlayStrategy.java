package musicPlayer.strategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Stack;

import musicPlayer.models.Playlist;
import musicPlayer.models.Song;

public class RandomPlayStrategy implements PlayStrategy {
    private Playlist currentPlaylist;
    private List<Song> remainingSongs;
    private Stack<Song> history;
    private Random random;

    public RandomPlayStrategy() {
        currentPlaylist = null;
        random = new Random();
    }

    @Override
    public void setPlaylist(Playlist playlist) {
        currentPlaylist = playlist;
        if (currentPlaylist == null || currentPlaylist.getSize() == 0)
            return;

        remainingSongs = new ArrayList<>(currentPlaylist.getSongs());
        history = new Stack<>();
    }

    @Override
    public boolean hasNext() {
        return currentPlaylist != null && !remainingSongs.isEmpty();
    }

    @Override
    public Song next() {
        if (currentPlaylist == null || currentPlaylist.getSize() == 0) {
            throw new RuntimeException("No playlist loaded or playlist is empty.");
        }
        if (remainingSongs.isEmpty()) {
            throw new RuntimeException("No songs left to play");
        }

        int idx = random.nextInt(remainingSongs.size());
        Song song = remainingSongs.get(idx);
        history.push(song);
        remainingSongs.remove(idx);
        return song;
    }

    @Override
    public Song previous() {
        if (history.isEmpty()) {
            return null;
        }

        Song song = history.pop();
        remainingSongs.add(song);
        return song;
    }

    @Override
    public boolean hasPrevious() {
        return !history.isEmpty();
    }
}
