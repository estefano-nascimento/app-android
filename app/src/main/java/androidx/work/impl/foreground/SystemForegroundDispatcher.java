package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.ForegroundInfo;
import androidx.work.Logger;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.Processor;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.constraints.WorkConstraintsCallback;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.StopWorkRunnable;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class SystemForegroundDispatcher implements WorkConstraintsCallback, ExecutionListener {
    static final String IsEnabledMessageCompanion = Logger.ColorUtilsCompanion("SystemFgDispatcher");
    final WorkConstraintsTracker ColorUtils;
    String ColorUtilsCompanion;
    Callback FlutterError;
    final Map<String, ForegroundInfo> IsEnabledMessage;
    final Set<WorkSpec> Messages_gKt;
    final Map<String, WorkSpec> ToggleMessage;
    WorkManagerImpl ToggleMessageCompanion;
    final TaskExecutor WakelockPlusApi;
    private Context WakelockPlusApiCodec;
    final Object WakelockPlusApiCompanion = new Object();

    interface Callback {
        void FlutterError(int i);

        void IsEnabledMessage(int i, int i2, Notification notification);

        void IsEnabledMessage(int i, Notification notification);

        void IsEnabledMessageCompanion();
    }

    @Override // androidx.work.impl.constraints.WorkConstraintsCallback
    public final void FlutterError(List<String> list) {
    }

    SystemForegroundDispatcher(Context context) {
        this.WakelockPlusApiCodec = context;
        WorkManagerImpl workManagerImplFlutterError = WorkManagerImpl.FlutterError(this.WakelockPlusApiCodec);
        this.ToggleMessageCompanion = workManagerImplFlutterError;
        TaskExecutor taskExecutor = workManagerImplFlutterError.ToggleMessageCompanion;
        this.WakelockPlusApi = taskExecutor;
        this.ColorUtilsCompanion = null;
        this.IsEnabledMessage = new LinkedHashMap();
        this.Messages_gKt = new HashSet();
        this.ToggleMessage = new HashMap();
        this.ColorUtils = new WorkConstraintsTracker(this.WakelockPlusApiCodec, taskExecutor, this);
        Processor processor = this.ToggleMessageCompanion.ColorUtilsCompanion;
        synchronized (processor.IsEnabledMessage) {
            processor.FlutterError.add(this);
        }
    }

    @Override // androidx.work.impl.ExecutionListener
    public final void FlutterError(String str, boolean z) {
        Map.Entry<String, ForegroundInfo> entry;
        synchronized (this.WakelockPlusApiCompanion) {
            WorkSpec workSpecRemove = this.ToggleMessage.remove(str);
            if (workSpecRemove != null && this.Messages_gKt.remove(workSpecRemove)) {
                this.ColorUtils.ColorUtils(this.Messages_gKt);
            }
        }
        ForegroundInfo foregroundInfoRemove = this.IsEnabledMessage.remove(str);
        if (str.equals(this.ColorUtilsCompanion) && this.IsEnabledMessage.size() > 0) {
            Iterator<Map.Entry<String, ForegroundInfo>> it = this.IsEnabledMessage.entrySet().iterator();
            Map.Entry<String, ForegroundInfo> next = it.next();
            while (true) {
                entry = next;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            }
            this.ColorUtilsCompanion = entry.getKey();
            if (this.FlutterError != null) {
                ForegroundInfo value = entry.getValue();
                this.FlutterError.IsEnabledMessage(value.ColorUtilsCompanion, value.FlutterError, value.IsEnabledMessage);
                this.FlutterError.FlutterError(value.ColorUtilsCompanion);
            }
        }
        Callback callback = this.FlutterError;
        if (foregroundInfoRemove == null || callback == null) {
            return;
        }
        Logger.FlutterError();
        Integer.valueOf(foregroundInfoRemove.ColorUtilsCompanion);
        Integer.valueOf(foregroundInfoRemove.FlutterError);
        callback.FlutterError(foregroundInfoRemove.ColorUtilsCompanion);
    }

    final void ColorUtilsCompanion() {
        this.FlutterError = null;
        synchronized (this.WakelockPlusApiCompanion) {
            this.ColorUtils.IsEnabledMessageCompanion();
        }
        Processor processor = this.ToggleMessageCompanion.ColorUtilsCompanion;
        synchronized (processor.IsEnabledMessage) {
            processor.FlutterError.remove(this);
        }
    }

    final void FlutterError(Intent intent) {
        int i = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        Logger.FlutterError();
        Integer.valueOf(intExtra);
        Integer.valueOf(intExtra2);
        if (notification == null || this.FlutterError == null) {
            return;
        }
        this.IsEnabledMessage.put(stringExtra, new ForegroundInfo(intExtra, notification, intExtra2));
        if (TextUtils.isEmpty(this.ColorUtilsCompanion)) {
            this.ColorUtilsCompanion = stringExtra;
            this.FlutterError.IsEnabledMessage(intExtra, intExtra2, notification);
            return;
        }
        this.FlutterError.IsEnabledMessage(intExtra, notification);
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator<Map.Entry<String, ForegroundInfo>> it = this.IsEnabledMessage.entrySet().iterator();
        while (it.hasNext()) {
            i |= it.next().getValue().FlutterError;
        }
        ForegroundInfo foregroundInfo = this.IsEnabledMessage.get(this.ColorUtilsCompanion);
        if (foregroundInfo != null) {
            this.FlutterError.IsEnabledMessage(foregroundInfo.ColorUtilsCompanion, i, foregroundInfo.IsEnabledMessage);
        }
    }

    @Override // androidx.work.impl.constraints.WorkConstraintsCallback
    public final void ColorUtilsCompanion(List<String> list) {
        if (list.isEmpty()) {
            return;
        }
        for (String str : list) {
            Logger.FlutterError();
            WorkManagerImpl workManagerImpl = this.ToggleMessageCompanion;
            workManagerImpl.ToggleMessageCompanion.IsEnabledMessageCompanion(new StopWorkRunnable(workManagerImpl, str, true));
        }
    }

    public static Intent IsEnabledMessageCompanion(Context context, String str, ForegroundInfo foregroundInfo) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NOTIFICATION_ID", foregroundInfo.ColorUtilsCompanion);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", foregroundInfo.FlutterError);
        intent.putExtra("KEY_NOTIFICATION", foregroundInfo.IsEnabledMessage);
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent FlutterError(Context context, String str, ForegroundInfo foregroundInfo) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", foregroundInfo.ColorUtilsCompanion);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", foregroundInfo.FlutterError);
        intent.putExtra("KEY_NOTIFICATION", foregroundInfo.IsEnabledMessage);
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent FlutterError(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }
}
