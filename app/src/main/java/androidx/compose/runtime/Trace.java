package androidx.compose.runtime;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\t\u0010\u0003"}, d2 = {"Landroidx/compose/runtime/Trace;", "", "<init>", "()V", "", "p0", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Ljava/lang/Object;", "", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Trace {
    public static final Trace INSTANCE = new Trace();

    private Trace() {
    }

    public static Object IsEnabledMessageCompanion(String p0) {
        android.os.Trace.beginSection(p0);
        return null;
    }

    public static void ColorUtilsCompanion() {
        android.os.Trace.endSection();
    }
}
