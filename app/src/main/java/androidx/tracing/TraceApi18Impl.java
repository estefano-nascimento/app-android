package androidx.tracing;

/* JADX INFO: loaded from: classes2.dex */
final class TraceApi18Impl {
    private TraceApi18Impl() {
    }

    public static void FlutterError(String str) {
        android.os.Trace.beginSection(str);
    }

    public static void IsEnabledMessageCompanion() {
        android.os.Trace.endSection();
    }
}
