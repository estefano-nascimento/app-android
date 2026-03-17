package androidx.work.impl.constraints.trackers;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.work.Logger;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;

/* JADX INFO: loaded from: classes2.dex */
public class BatteryChargingTracker extends BroadcastReceiverConstraintTracker<Boolean> {
    private static final String IsEnabledMessageCompanion = Logger.ColorUtilsCompanion("BatteryChrgTracker");

    public BatteryChargingTracker(Context context, TaskExecutor taskExecutor) {
        super(context, taskExecutor);
    }

    @Override // androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker
    public final IntentFilter ColorUtils() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.os.action.CHARGING");
        intentFilter.addAction("android.os.action.DISCHARGING");
        return intentFilter;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
    @Override // androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(android.content.Intent r5) {
        /*
            r4 = this;
            java.lang.String r5 = r5.getAction()
            if (r5 != 0) goto L7
            return
        L7:
            androidx.work.Logger.FlutterError()
            r5.hashCode()
            int r0 = r5.hashCode()
            r1 = 3
            r2 = 2
            r3 = 1
            switch(r0) {
                case -1886648615: goto L36;
                case -54942926: goto L2c;
                case 948344062: goto L22;
                case 1019184907: goto L18;
                default: goto L17;
            }
        L17:
            goto L40
        L18:
            java.lang.String r0 = "android.intent.action.ACTION_POWER_CONNECTED"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L40
            r5 = r1
            goto L41
        L22:
            java.lang.String r0 = "android.os.action.CHARGING"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L40
            r5 = r2
            goto L41
        L2c:
            java.lang.String r0 = "android.os.action.DISCHARGING"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L40
            r5 = r3
            goto L41
        L36:
            java.lang.String r0 = "android.intent.action.ACTION_POWER_DISCONNECTED"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L40
            r5 = 0
            goto L41
        L40:
            r5 = -1
        L41:
            if (r5 == 0) goto L5c
            if (r5 == r3) goto L56
            if (r5 == r2) goto L50
            if (r5 == r1) goto L4a
            return
        L4a:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            r4.ColorUtilsCompanion(r5)
            return
        L50:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            r4.ColorUtilsCompanion(r5)
            return
        L56:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r4.ColorUtilsCompanion(r5)
            return
        L5c:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r4.ColorUtilsCompanion(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.constraints.trackers.BatteryChargingTracker.IsEnabledMessageCompanion(android.content.Intent):void");
    }

    @Override // androidx.work.impl.constraints.trackers.ConstraintTracker
    public final /* synthetic */ Object IsEnabledMessage() {
        Intent intentRegisterReceiver = this.FlutterError.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            Logger.FlutterError();
            return null;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        return Boolean.valueOf(intExtra == 2 || intExtra == 5);
    }
}
