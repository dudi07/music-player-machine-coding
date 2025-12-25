package musicPlayer.factory;

import musicPlayer.devices.BluetoothSpeakerAdapter;
import musicPlayer.devices.HeadPhonesAdapter;
import musicPlayer.devices.WiredHeadSetAdapter;
import musicPlayer.devices.IAudioOutputDevice;
import musicPlayer.external.WiredHeadSetAPI;
import musicPlayer.external.BluetoothSpeakerAPI;
import musicPlayer.external.HeadphoneAPI;
import musicPlayer.enums.DeviceType;

public class DeviceFactory {
    public static IAudioOutputDevice createDevice(DeviceType deviceType) {
        switch (deviceType) {
            case BLUETOOTH:
                return new BluetoothSpeakerAdapter(new BluetoothSpeakerAPI());
            case WIRED:
                return new WiredHeadSetAdapter(new WiredHeadSetAPI());
            case HEADPHONES:
            default:
                return new HeadPhonesAdapter(new HeadphoneAPI());
        }
    }
}
