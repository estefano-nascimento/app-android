package x;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class u4 implements t4 {
    public final b5 FlutterError;

    @Override // x.t4
    public final void ColorUtils(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.FlutterError.IsEnabledMessage(str, str2);
    }

    public u4(b5 b5Var) {
        Intrinsics.checkNotNullParameter(b5Var, "");
        this.FlutterError = b5Var;
    }
}
