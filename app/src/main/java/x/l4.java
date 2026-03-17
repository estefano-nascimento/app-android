package x;

import android.content.Context;
import android.os.Build;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class l4 implements k4 {
    public final m2 ColorUtils;
    public final Context ColorUtilsCompanion;

    @Override // x.x4
    public final /* synthetic */ Unit IsEnabledMessageCompanion(Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "");
        String strIsEnabledMessageCompanion = y0.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
        String str = Build.MODEL;
        StringBuilder sb = new StringBuilder();
        sb.append(strIsEnabledMessageCompanion);
        sb.append(str);
        this.ColorUtils.ColorUtilsCompanion("x-dui", v4.ColorUtilsCompanion(sb.toString()));
        return Unit.INSTANCE;
    }

    public l4(Context context, m2 m2Var) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(m2Var, "");
        this.ColorUtilsCompanion = context;
        this.ColorUtils = m2Var;
    }
}
