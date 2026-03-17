package br.com.xpinc.mobile.facialbiometrics.shared.log;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/shared/log/EventValues;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EventValues {
    public static final EventValues INSTANCE = new EventValues();
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    private EventValues() {
    }

    static {
        int i = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
