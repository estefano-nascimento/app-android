package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes6.dex */
public class IconCompatParcelizer {
    public static IconCompat read(VersionedParcel versionedParcel) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.WakelockPlusApiCompanionExternalSyntheticLambda0 = versionedParcel.FlutterError(iconCompat.WakelockPlusApiCompanionExternalSyntheticLambda0, 1);
        iconCompat.ColorUtils = versionedParcel.FlutterError(iconCompat.ColorUtils);
        iconCompat.ToggleMessageCompanion = versionedParcel.ColorUtils(iconCompat.ToggleMessageCompanion, 3);
        iconCompat.FlutterError = versionedParcel.FlutterError(iconCompat.FlutterError, 4);
        iconCompat.ColorUtilsCompanion = versionedParcel.FlutterError(iconCompat.ColorUtilsCompanion, 5);
        iconCompat.ToggleMessage = (ColorStateList) versionedParcel.ColorUtils(iconCompat.ToggleMessage, 6);
        iconCompat.Messages_gKt = versionedParcel.ColorUtils(iconCompat.Messages_gKt, 7);
        iconCompat.WakelockPlusApiCompanion = versionedParcel.ColorUtils(iconCompat.WakelockPlusApiCompanion, 8);
        iconCompat.ToggleMessageCompanion();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, VersionedParcel versionedParcel) {
        versionedParcel.ColorUtils(true, true);
        iconCompat.ColorUtilsCompanion(versionedParcel.FlutterError());
        if (-1 != iconCompat.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            versionedParcel.ColorUtils(iconCompat.WakelockPlusApiCompanionExternalSyntheticLambda0, 1);
        }
        if (iconCompat.ColorUtils != null) {
            versionedParcel.ColorUtilsCompanion(iconCompat.ColorUtils);
        }
        if (iconCompat.ToggleMessageCompanion != null) {
            versionedParcel.ColorUtilsCompanion(iconCompat.ToggleMessageCompanion, 3);
        }
        if (iconCompat.FlutterError != 0) {
            versionedParcel.ColorUtils(iconCompat.FlutterError, 4);
        }
        if (iconCompat.ColorUtilsCompanion != 0) {
            versionedParcel.ColorUtils(iconCompat.ColorUtilsCompanion, 5);
        }
        if (iconCompat.ToggleMessage != null) {
            versionedParcel.ColorUtilsCompanion(iconCompat.ToggleMessage, 6);
        }
        if (iconCompat.Messages_gKt != null) {
            versionedParcel.ColorUtilsCompanion(iconCompat.Messages_gKt, 7);
        }
        if (iconCompat.WakelockPlusApiCompanion != null) {
            versionedParcel.ColorUtilsCompanion(iconCompat.WakelockPlusApiCompanion, 8);
        }
    }
}
