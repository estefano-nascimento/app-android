package androidx.media;

import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes6.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(VersionedParcel versionedParcel) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.ColorUtils = versionedParcel.FlutterError(audioAttributesImplBase.ColorUtils, 1);
        audioAttributesImplBase.IsEnabledMessage = versionedParcel.FlutterError(audioAttributesImplBase.IsEnabledMessage, 2);
        audioAttributesImplBase.IsEnabledMessageCompanion = versionedParcel.FlutterError(audioAttributesImplBase.IsEnabledMessageCompanion, 3);
        audioAttributesImplBase.ColorUtilsCompanion = versionedParcel.FlutterError(audioAttributesImplBase.ColorUtilsCompanion, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, VersionedParcel versionedParcel) {
        versionedParcel.ColorUtils(false, false);
        versionedParcel.ColorUtils(audioAttributesImplBase.ColorUtils, 1);
        versionedParcel.ColorUtils(audioAttributesImplBase.IsEnabledMessage, 2);
        versionedParcel.ColorUtils(audioAttributesImplBase.IsEnabledMessageCompanion, 3);
        versionedParcel.ColorUtils(audioAttributesImplBase.ColorUtilsCompanion, 4);
    }
}
