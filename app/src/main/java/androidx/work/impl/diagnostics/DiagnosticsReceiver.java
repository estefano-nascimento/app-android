package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.Logger;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import androidx.work.impl.workers.DiagnosticsWorker;
import java.util.Collections;

/* JADX INFO: loaded from: classes6.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {
    private static final String IsEnabledMessage = Logger.ColorUtilsCompanion("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        Logger.FlutterError();
        try {
            WorkManager.IsEnabledMessage(context).FlutterError(Collections.singletonList(OneTimeWorkRequest.IsEnabledMessageCompanion(DiagnosticsWorker.class)));
        } catch (IllegalStateException e) {
            Logger.FlutterError();
            new Throwable[1][0] = e;
        }
    }
}
