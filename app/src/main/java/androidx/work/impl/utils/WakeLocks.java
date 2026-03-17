package androidx.work.impl.utils;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.Logger;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class WakeLocks {
    private static final String IsEnabledMessageCompanion = Logger.ColorUtilsCompanion("WakeLocks");
    private static final WeakHashMap<PowerManager.WakeLock, String> ColorUtilsCompanion = new WeakHashMap<>();

    public static PowerManager.WakeLock IsEnabledMessageCompanion(Context context, String str) {
        PowerManager powerManager = (PowerManager) context.getApplicationContext().getSystemService("power");
        StringBuilder sb = new StringBuilder("WorkManager: ");
        sb.append(str);
        String string = sb.toString();
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, string);
        WeakHashMap<PowerManager.WakeLock, String> weakHashMap = ColorUtilsCompanion;
        synchronized (weakHashMap) {
            weakHashMap.put(wakeLockNewWakeLock, string);
        }
        return wakeLockNewWakeLock;
    }

    public static void IsEnabledMessageCompanion() {
        HashMap map = new HashMap();
        WeakHashMap<PowerManager.WakeLock, String> weakHashMap = ColorUtilsCompanion;
        synchronized (weakHashMap) {
            map.putAll(weakHashMap);
        }
        for (PowerManager.WakeLock wakeLock : map.keySet()) {
            if (wakeLock != null && wakeLock.isHeld()) {
                map.get(wakeLock);
                Logger.FlutterError();
            }
        }
    }

    private WakeLocks() {
    }
}
