package musicPlayer.devices;

import musicPlayer.models.Song;

public interface IAudioOutputDevice {

    void playAudio(Song song);

}
