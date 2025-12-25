package musicPlayer.strategy;

import musicPlayer.models.Playlist;
import musicPlayer.models.Song;

public interface PlayStrategy {
    void setPlaylist(Playlist playlist);

    Song next();

    boolean hasNext();

    Song previous();

    boolean hasPrevious();

    default void addToNext(Song song) {
    }
}
