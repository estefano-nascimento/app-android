package androidx.tracing;

/* JADX INFO: loaded from: classes2.dex */
final class TraceApi29Impl {
    private TraceApi29Impl() {
    }

    public static boolean ColorUtilsCompanion() {
        return android.os.Trace.isEnabled();
    }

    public static void FlutterError(String str, int i) {
        android.os.Trace.beginAsyncSection(str, i);
    }

    public static void ColorUtilsCompanion(String str, int i) {
        android.os.Trace.endAsyncSection(str, i);
    }
}
