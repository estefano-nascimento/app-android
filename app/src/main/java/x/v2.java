package x;

import android.content.Context;
import android.location.Location;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class v2 implements g2 {
    public final Context ColorUtilsCompanion;

    @Override // x.g2
    public final h2 FlutterError(j0 j0Var) {
        Object objM1872constructorimpl;
        Intrinsics.checkNotNullParameter(j0Var, "");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(y0.ColorUtilsCompanion(this.ColorUtilsCompanion).getLastKnownLocation("passive"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
            objM1872constructorimpl = null;
        }
        Location location = (Location) objM1872constructorimpl;
        boolean zMessages_gKt = y0.Messages_gKt(this.ColorUtilsCompanion);
        int i = (zMessages_gKt || y0.WakelockPlusApi(this.ColorUtilsCompanion)) ? 1 : 0;
        w2 w2Var = new w2();
        w2Var.ColorUtilsCompanion.put(w2.IsEnabledMessageCompanion[0].getName(), x2.ColorUtilsCompanion(location));
        w2Var.ToggleMessage.put(w2.IsEnabledMessageCompanion[1].getName(), x2.IsEnabledMessage(location));
        w2Var.ToggleMessageCompanion.put(w2.IsEnabledMessageCompanion[2].getName(), x2.IsEnabledMessageCompanion(location));
        w2Var.WakelockPlusApi.put(w2.IsEnabledMessageCompanion[3].getName(), x2.ToggleMessageCompanion(location));
        w2Var.Messages_gKt.put(w2.IsEnabledMessageCompanion[4].getName(), x2.FlutterError(location));
        w2Var.WakelockPlusApiCompanion.put(w2.IsEnabledMessageCompanion[5].getName(), x2.WakelockPlusApi(location));
        w2Var.WakelockPlusApiCompanioncodec2.put(w2.IsEnabledMessageCompanion[6].getName(), x2.Messages_gKt(location));
        w2Var.WakelockPlusApiCompanionExternalSyntheticLambda0.put(w2.IsEnabledMessageCompanion[7].getName(), x2.WakelockPlusApiCompanion(location));
        w2Var.WakelockPlusApiCodec.put(w2.IsEnabledMessageCompanion[8].getName(), i != 0 ? "4" : "3");
        w2Var.WakelockPlusApiCompanionExternalSyntheticLambda1.put(w2.IsEnabledMessageCompanion[9].getName(), String.valueOf(i));
        w2Var.ArtificialStackFrames.put(w2.IsEnabledMessageCompanion[10].getName(), x2.IsEnabledMessageCompanion(this.ColorUtilsCompanion));
        w2Var._CREATION.put(w2.IsEnabledMessageCompanion[11].getName(), x2.ToggleMessage(location));
        w2Var.ICustomTabsCallback.put(w2.IsEnabledMessageCompanion[12].getName(), String.valueOf(zMessages_gKt ? 1 : 0));
        w2Var._BOUNDARY.put(w2.IsEnabledMessageCompanion[13].getName(), x2.ColorUtils(location));
        return w2Var;
    }

    public v2(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = context;
    }
}
