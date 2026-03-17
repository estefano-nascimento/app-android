package androidx.media3.common.util;

import android.os.Trace;

/* JADX INFO: loaded from: classes6.dex */
public final class TraceUtil {
    private TraceUtil() {
    }

    public static void IsEnabledMessageCompanion(String str) {
        Trace.beginSection(str);
    }

    public static void IsEnabledMessage() {
        Trace.endSection();
    }
}
