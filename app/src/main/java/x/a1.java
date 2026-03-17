package x;

import android.content.Context;
import android.location.Location;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a1 implements z0 {
    public final k4 ColorUtils;
    public final m4 ColorUtilsCompanion;
    public final Context IsEnabledMessage;

    @Override // x.x4
    public final Unit IsEnabledMessageCompanion(Unit unit) {
        Object objM1872constructorimpl;
        Intrinsics.checkNotNullParameter(unit, "");
        this.ColorUtils.IsEnabledMessageCompanion(Unit.INSTANCE);
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(y0.ColorUtilsCompanion(this.IsEnabledMessage).getLastKnownLocation("passive"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        Unit unit2 = null;
        if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
            objM1872constructorimpl = null;
        }
        Location location = (Location) objM1872constructorimpl;
        boolean zMessages_gKt = y0.Messages_gKt(this.IsEnabledMessage);
        int i = (zMessages_gKt || y0.WakelockPlusApi(this.IsEnabledMessage)) ? 1 : 0;
        w2 w2Var = new w2();
        w2Var.ColorUtilsCompanion.put(w2.IsEnabledMessageCompanion[0].getName(), "");
        w2Var.ToggleMessage.put(w2.IsEnabledMessageCompanion[1].getName(), "");
        w2Var.WakelockPlusApiCompanionExternalSyntheticLambda1.put(w2.IsEnabledMessageCompanion[9].getName(), String.valueOf(i));
        w2Var.ICustomTabsCallback.put(w2.IsEnabledMessageCompanion[12].getName(), String.valueOf(zMessages_gKt ? 1 : 0));
        w2Var.ArtificialStackFrames.put(w2.IsEnabledMessageCompanion[10].getName(), x2.IsEnabledMessageCompanion(this.IsEnabledMessage));
        if (location != null) {
            w2Var._CREATION.put(w2.IsEnabledMessageCompanion[11].getName(), x2.ToggleMessage(location));
            unit2 = Unit.INSTANCE;
        }
        if (unit2 == null) {
            w2Var._CREATION.put(w2.IsEnabledMessageCompanion[11].getName(), "");
        }
        w2Var.WakelockPlusApiCodec.put(w2.IsEnabledMessageCompanion[8].getName(), i != 0 ? "4" : "3");
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(w2Var);
        return Unit.INSTANCE;
    }

    public a1(Context context, l4 l4Var, n4 n4Var) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(l4Var, "");
        Intrinsics.checkNotNullParameter(n4Var, "");
        this.IsEnabledMessage = context;
        this.ColorUtils = l4Var;
        this.ColorUtilsCompanion = n4Var;
    }
}
