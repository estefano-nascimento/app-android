package com.microsoft.appcenter;

import com.microsoft.appcenter.utils.AppCenterLog;
import com.microsoft.appcenter.utils.storage.StorageHelper;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;

/* JADX INFO: loaded from: classes10.dex */
public class SessionContext {
    private static SessionContext IsEnabledMessage;
    public final NavigableMap<Long, SessionInfo> FlutterError = new TreeMap();
    private final long ColorUtilsCompanion = System.currentTimeMillis();

    private SessionContext() {
        Set<String> setColorUtils = StorageHelper.PreferencesStorage.ColorUtils("sessions");
        if (setColorUtils != null) {
            Iterator<String> it = setColorUtils.iterator();
            while (it.hasNext()) {
                String[] strArrSplit = it.next().split("/", -1);
                try {
                    long j = Long.parseLong(strArrSplit[0]);
                    String str = strArrSplit[1];
                    this.FlutterError.put(Long.valueOf(j), new SessionInfo(j, str.isEmpty() ? null : UUID.fromString(str), strArrSplit.length > 2 ? Long.parseLong(strArrSplit[2]) : j));
                } catch (RuntimeException unused) {
                    AppCenterLog.WakelockPlusApi();
                }
            }
        }
        AppCenterLog.FlutterError();
        FlutterError(null);
    }

    public static SessionContext IsEnabledMessage() {
        SessionContext sessionContext;
        synchronized (SessionContext.class) {
            if (IsEnabledMessage == null) {
                IsEnabledMessage = new SessionContext();
            }
            sessionContext = IsEnabledMessage;
        }
        return sessionContext;
    }

    public final void FlutterError(UUID uuid) {
        synchronized (this) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.FlutterError.put(Long.valueOf(jCurrentTimeMillis), new SessionInfo(jCurrentTimeMillis, uuid, this.ColorUtilsCompanion));
            if (this.FlutterError.size() > 10) {
                this.FlutterError.pollFirstEntry();
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<SessionInfo> it = this.FlutterError.values().iterator();
            while (it.hasNext()) {
                linkedHashSet.add(it.next().toString());
            }
            StorageHelper.PreferencesStorage.IsEnabledMessageCompanion("sessions", linkedHashSet);
        }
    }

    public final SessionInfo IsEnabledMessage(long j) {
        synchronized (this) {
            Map.Entry<Long, SessionInfo> entryFloorEntry = this.FlutterError.floorEntry(Long.valueOf(j));
            if (entryFloorEntry == null) {
                return null;
            }
            return entryFloorEntry.getValue();
        }
    }

    public static class SessionInfo {
        private final long ColorUtils;
        public final UUID ColorUtilsCompanion;
        private final long FlutterError;

        SessionInfo(long j, UUID uuid, long j2) {
            this.FlutterError = j;
            this.ColorUtilsCompanion = uuid;
            this.ColorUtils = j2;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.FlutterError);
            sb.append("/");
            String string = sb.toString();
            if (this.ColorUtilsCompanion != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string);
                sb2.append(this.ColorUtilsCompanion);
                string = sb2.toString();
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string);
            sb3.append("/");
            sb3.append(this.ColorUtils);
            return sb3.toString();
        }
    }
}
