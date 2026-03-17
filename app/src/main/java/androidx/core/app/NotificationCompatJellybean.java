package androidx.core.app;

import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class NotificationCompatJellybean {
    private static final Object ColorUtils = new Object();
    private static final Object IsEnabledMessageCompanion = new Object();

    static Bundle FlutterError(NotificationCompat.Action action) {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        IconCompat iconCompatIsEnabledMessageCompanion = action.IsEnabledMessageCompanion();
        bundle2.putInt("icon", iconCompatIsEnabledMessageCompanion != null ? iconCompatIsEnabledMessageCompanion.ColorUtils() : 0);
        bundle2.putCharSequence("title", action.ToggleMessageCompanion());
        bundle2.putParcelable("actionIntent", action.IsEnabledMessage());
        if (action.FlutterError() != null) {
            bundle = new Bundle(action.FlutterError());
        } else {
            bundle = new Bundle();
        }
        bundle.putBoolean("android.support.allowGeneratedReplies", action.ColorUtilsCompanion());
        bundle2.putBundle("extras", bundle);
        bundle2.putParcelableArray("remoteInputs", IsEnabledMessageCompanion(action.WakelockPlusApiCompanion()));
        bundle2.putBoolean("showsUserInterface", action.WakelockPlusApi());
        bundle2.putInt("semanticAction", action.Messages_gKt());
        return bundle2;
    }

    private static Bundle FlutterError(RemoteInput remoteInput) {
        Bundle bundle = new Bundle();
        bundle.putString("resultKey", remoteInput.ToggleMessageCompanion);
        bundle.putCharSequence("label", remoteInput.ToggleMessage);
        bundle.putCharSequenceArray("choices", remoteInput.IsEnabledMessageCompanion);
        bundle.putBoolean("allowFreeFormInput", remoteInput.ColorUtils);
        bundle.putBundle("extras", remoteInput.FlutterError);
        Set<String> set = remoteInput.ColorUtilsCompanion;
        if (set != null && !set.isEmpty()) {
            ArrayList<String> arrayList = new ArrayList<>(set.size());
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            bundle.putStringArrayList("allowedDataTypes", arrayList);
        }
        return bundle;
    }

    private static Bundle[] IsEnabledMessageCompanion(RemoteInput[] remoteInputArr) {
        if (remoteInputArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[remoteInputArr.length];
        for (int i = 0; i < remoteInputArr.length; i++) {
            bundleArr[i] = FlutterError(remoteInputArr[i]);
        }
        return bundleArr;
    }

    private NotificationCompatJellybean() {
    }
}
