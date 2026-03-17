package x;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d2 implements c2 {
    public final a5 IsEnabledMessageCompanion;

    @Override // x.x4
    public final b2 IsEnabledMessageCompanion(a2 a2Var) {
        a2 a2Var2 = a2Var;
        Intrinsics.checkNotNullParameter(a2Var2, "");
        k2 k2VarIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(a2Var2.IsEnabledMessage, a2Var2.ColorUtilsCompanion, a2Var2.IsEnabledMessageCompanion, a2Var2.FlutterError);
        return new b2(k2VarIsEnabledMessage.ColorUtilsCompanion, k2VarIsEnabledMessage.FlutterError);
    }

    public d2(l2 l2Var) {
        Intrinsics.checkNotNullParameter(l2Var, "");
        this.IsEnabledMessageCompanion = l2Var;
    }
}
