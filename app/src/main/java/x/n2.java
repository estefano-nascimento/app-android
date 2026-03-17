package x;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class n2 implements m2 {
    public static volatile n2 ColorUtilsCompanion;
    public static final a IsEnabledMessage = new a();
    public final ConcurrentHashMap<String, String> FlutterError = new ConcurrentHashMap<>();

    public static final class a {
    }

    @Override // x.m2
    public final ConcurrentHashMap ColorUtilsCompanion() {
        return this.FlutterError;
    }

    @Override // x.m2
    public final void ColorUtilsCompanion(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.FlutterError.put(str, str2);
    }
}
