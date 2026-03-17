package androidx.media;

import android.media.AudioAttributes;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes6.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(VersionedParcel versionedParcel) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.FlutterError = (AudioAttributes) versionedParcel.ColorUtils(audioAttributesImplApi26.FlutterError, 1);
        audioAttributesImplApi26.IsEnabledMessage = versionedParcel.FlutterError(audioAttributesImplApi26.IsEnabledMessage, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, VersionedParcel versionedParcel) {
        versionedParcel.ColorUtils(false, false);
        versionedParcel.ColorUtilsCompanion(audioAttributesImplApi26.FlutterError, 1);
        versionedParcel.ColorUtils(audioAttributesImplApi26.IsEnabledMessage, 2);
    }
}
