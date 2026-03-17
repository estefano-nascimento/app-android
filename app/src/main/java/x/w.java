package x;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class w implements v {
    public static final a ColorUtils = new a();
    public static volatile w FlutterError;
    public final ConcurrentHashMap<String, h2> ColorUtilsCompanion = new ConcurrentHashMap<>();

    public static final class a {
    }

    @Override // x.v
    public final ConcurrentHashMap IsEnabledMessage() {
        return this.ColorUtilsCompanion;
    }

    @Override // x.v
    public final void FlutterError(String str, h2 h2Var) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(h2Var, "");
        if (!this.ColorUtilsCompanion.contains(str)) {
            this.ColorUtilsCompanion.remove(str);
        }
        this.ColorUtilsCompanion.put(str, h2Var);
    }
}
