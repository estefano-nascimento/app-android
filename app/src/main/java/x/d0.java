package x;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d0 implements a0 {
    public final t2 FlutterError;
    public final y IsEnabledMessage;

    @Override // x.x4
    public final Unit IsEnabledMessageCompanion(Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "");
        this.IsEnabledMessage.ColorUtils(new c0(this));
        return Unit.INSTANCE;
    }

    public d0(y yVar, t2 t2Var) {
        Intrinsics.checkNotNullParameter(yVar, "");
        Intrinsics.checkNotNullParameter(t2Var, "");
        this.IsEnabledMessage = yVar;
        this.FlutterError = t2Var;
    }
}
