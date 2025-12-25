package musicPlayer.devices;

import musicPlayer.external.WiredHeadSetAPI;
import musicPlayer.models.Song;

public class WiredHeadSetAdapter implements IAudioOutputDevice {
    private WiredHeadSetAPI wiredApi;

    public WiredHeadSetAdapter(WiredHeadSetAPI wiredApi) {
        this.wiredApi = wiredApi;
    }

    @Override
    public void playAudio(Song song) {
        String payload = song.getTitle() + " by " + song.getArtist();
        wiredApi.playSoundViaCable(payload);
    }
}
