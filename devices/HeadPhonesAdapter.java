package musicPlayer.devices;

import musicPlayer.external.HeadphoneAPI;
import musicPlayer.models.Song;

public class HeadPhonesAdapter implements IAudioOutputDevice {
    private HeadphoneAPI headphoneApi;

    public HeadPhonesAdapter(HeadphoneAPI headphoneApi) {
        this.headphoneApi = headphoneApi;
    }

    @Override
    public void playAudio(Song song) {
        String payload = song.getTitle() + " by " + song.getArtist();
        headphoneApi.playSoundViaJack(payload);
    }
}
