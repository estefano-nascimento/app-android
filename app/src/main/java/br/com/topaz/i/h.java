package br.com.topaz.i;

import android.content.Context;
import android.content.Intent;
import androidx.core.content.PermissionChecker;
import androidx.work.Data;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import br.com.topaz.heartbeat.calleridwatchlist.CallBlockerWorker;
import br.com.topaz.heartbeat.calleridwatchlist.CallHistoryScanWorker;
import br.com.topaz.heartbeat.calleridwatchlist.CallHistoryWorker;
import br.com.topaz.heartbeat.calleridwatchlist.InsertCallHistoryItemWorker;
import br.com.topaz.heartbeat.utils.OFDException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class h {
    public void a(Context context, Intent intent) throws Throwable {
        try {
            br.com.topaz.o.p pVarA = br.com.topaz.o.q.a(context);
            if (new g(pVarA, new OFDException(pVarA)).b() && PermissionChecker.IsEnabledMessage(context, "android.permission.READ_CALL_LOG") == 0 && intent.getStringExtra("incoming_number") != null) {
                Data.Builder builder = new Data.Builder();
                builder.FlutterError.put("a", intent.getAction());
                builder.FlutterError.put("s", intent.getStringExtra("state"));
                builder.FlutterError.put("n", intent.getStringExtra("incoming_number"));
                builder.FlutterError.put("t", Long.valueOf(System.currentTimeMillis()));
                Data data = new Data((Map<String, ?>) builder.FlutterError);
                Data.IsEnabledMessage(data);
                OneTimeWorkRequest.Builder builder2 = new OneTimeWorkRequest.Builder(InsertCallHistoryItemWorker.class);
                builder2.ColorUtilsCompanion.input = data;
                OneTimeWorkRequest oneTimeWorkRequestFlutterError = builder2.IsEnabledMessageCompanion().FlutterError();
                OneTimeWorkRequest.Builder builder3 = new OneTimeWorkRequest.Builder(CallBlockerWorker.class);
                builder3.ColorUtilsCompanion.input = data;
                OneTimeWorkRequest oneTimeWorkRequestFlutterError2 = builder3.IsEnabledMessageCompanion().FlutterError();
                OneTimeWorkRequest.Builder builder4 = new OneTimeWorkRequest.Builder(CallHistoryWorker.class);
                builder4.ColorUtilsCompanion.input = data;
                OneTimeWorkRequest oneTimeWorkRequestFlutterError3 = builder4.IsEnabledMessageCompanion().FlutterError();
                OneTimeWorkRequest.Builder builder5 = new OneTimeWorkRequest.Builder(CallHistoryScanWorker.class);
                builder5.ColorUtilsCompanion.input = data;
                WorkManager.IsEnabledMessage(context).ColorUtils(Collections.singletonList(oneTimeWorkRequestFlutterError)).IsEnabledMessage(Collections.singletonList(oneTimeWorkRequestFlutterError2)).IsEnabledMessage(Collections.singletonList(oneTimeWorkRequestFlutterError3)).IsEnabledMessage(Collections.singletonList(builder5.IsEnabledMessageCompanion().FlutterError())).FlutterError();
            }
        } catch (Exception unused) {
        }
    }
}
