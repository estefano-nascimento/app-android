package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes6.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(VersionedParcel versionedParcel) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.ColorUtilsCompanion = (IconCompat) versionedParcel.ColorUtilsCompanion(remoteActionCompat.ColorUtilsCompanion);
        remoteActionCompat.WakelockPlusApiCompanion = versionedParcel.FlutterError(remoteActionCompat.WakelockPlusApiCompanion, 2);
        remoteActionCompat.ColorUtils = versionedParcel.FlutterError(remoteActionCompat.ColorUtils, 3);
        remoteActionCompat.IsEnabledMessageCompanion = (PendingIntent) versionedParcel.ColorUtils(remoteActionCompat.IsEnabledMessageCompanion, 4);
        remoteActionCompat.IsEnabledMessage = versionedParcel.ColorUtilsCompanion(remoteActionCompat.IsEnabledMessage, 5);
        remoteActionCompat.FlutterError = versionedParcel.ColorUtilsCompanion(remoteActionCompat.FlutterError, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, VersionedParcel versionedParcel) {
        versionedParcel.ColorUtils(false, false);
        versionedParcel.FlutterError(remoteActionCompat.ColorUtilsCompanion);
        versionedParcel.IsEnabledMessageCompanion(remoteActionCompat.WakelockPlusApiCompanion, 2);
        versionedParcel.IsEnabledMessageCompanion(remoteActionCompat.ColorUtils, 3);
        versionedParcel.ColorUtilsCompanion(remoteActionCompat.IsEnabledMessageCompanion, 4);
        versionedParcel.ColorUtils(remoteActionCompat.IsEnabledMessage, 5);
        versionedParcel.ColorUtils(remoteActionCompat.FlutterError, 6);
    }
}
