package androidx.media;

import android.media.AudioAttributes;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes6.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(VersionedParcel versionedParcel) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.FlutterError = (AudioAttributes) versionedParcel.ColorUtils(audioAttributesImplApi21.FlutterError, 1);
        audioAttributesImplApi21.IsEnabledMessage = versionedParcel.FlutterError(audioAttributesImplApi21.IsEnabledMessage, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, VersionedParcel versionedParcel) {
        versionedParcel.ColorUtils(false, false);
        versionedParcel.ColorUtilsCompanion(audioAttributesImplApi21.FlutterError, 1);
        versionedParcel.ColorUtils(audioAttributesImplApi21.IsEnabledMessage, 2);
    }
}
