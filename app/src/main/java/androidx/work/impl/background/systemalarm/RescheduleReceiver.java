package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.Logger;
import androidx.work.impl.WorkManagerImpl;

/* JADX INFO: loaded from: classes2.dex */
public class RescheduleReceiver extends BroadcastReceiver {
    private static final String ColorUtilsCompanion = Logger.ColorUtilsCompanion("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.FlutterError();
        try {
            WorkManagerImpl.FlutterError(context).IsEnabledMessageCompanion(goAsync());
        } catch (IllegalStateException e) {
            Logger.FlutterError();
            new Throwable[1][0] = e;
        }
    }
}
