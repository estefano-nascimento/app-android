package androidx.media;

import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes6.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(VersionedParcel versionedParcel) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.IsEnabledMessage = (AudioAttributesImpl) versionedParcel.ColorUtilsCompanion(audioAttributesCompat.IsEnabledMessage);
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, VersionedParcel versionedParcel) {
        versionedParcel.ColorUtils(false, false);
        versionedParcel.FlutterError(audioAttributesCompat.IsEnabledMessage);
    }
}
