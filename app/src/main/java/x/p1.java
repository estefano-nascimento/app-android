package x;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import com.google.firebase.messaging.Constants;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class p1 implements g2 {
    public final Context IsEnabledMessageCompanion;

    @Override // x.g2
    public final h2 FlutterError(j0 j0Var) {
        String strValueOf;
        int i;
        Intrinsics.checkNotNullParameter(j0Var, "");
        q1 q1Var = new q1();
        try {
            Result.Companion companion = Result.INSTANCE;
            Context context = this.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullParameter(context, "");
            Object systemService = context.getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION);
            Intrinsics.checkNotNull(systemService, "");
            Display[] displays = ((DisplayManager) systemService).getDisplays();
            Intrinsics.checkNotNullExpressionValue(displays, "");
            for (Display display : displays) {
                if (display.getFlags() != 8 && display.getFlags() != 2) {
                }
                i = 1;
                break;
            }
            i = 0;
            strValueOf = String.valueOf(i);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Object objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
            if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
                objM1872constructorimpl = "_EC_";
            }
            strValueOf = (String) objM1872constructorimpl;
        }
        q1Var.ColorUtilsCompanion.put(q1.FlutterError[0].getName(), strValueOf);
        return q1Var;
    }

    public p1(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = context;
    }
}
