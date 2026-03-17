package br.com.xp.main.v2.main.data;

import br.com.xpinc.mobile.commons.monitor.log.logger.model.LogEvent;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0007\" \u0010\u0007\u001a\u00020\u00008\u0001X\u0080\u0004¢\u0006\u0012\n\u0004\b\u0001\u0010\u0002\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbr/com/xpinc/mobile/commons/monitor/log/logger/model/LogEvent;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/monitor/log/logger/model/LogEvent;", "IsEnabledMessage", "()Lbr/com/xpinc/mobile/commons/monitor/log/logger/model/LogEvent;", "getRemoteConfigInitializationEvent$annotations", "()V", "IsEnabledMessageCompanion"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AppInitTrackerKt {
    private static final LogEvent ColorUtils = new LogEvent(null, "XConfig - Remote Config Native Fetch", "1dcf0cb7-e027-4049-8c8b-2a134344aa4c", "e65bea35-02d6-b403-bb21-a1b9599cfc75", 1, null);
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    static {
        int i = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void getRemoteConfigInitializationEvent$annotations() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final LogEvent IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        LogEvent logEvent = ColorUtils;
        int i5 = i3 + 113;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return logEvent;
    }
}
