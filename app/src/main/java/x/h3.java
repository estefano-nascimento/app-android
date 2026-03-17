package x;

import android.content.Context;
import android.os.Build;
import com.dynatrace.android.agent.events.eventsapi.EventMetricsAggregator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes6.dex */
public final class h3 implements g2 {
    @Override // x.g2
    public final h2 FlutterError(j0 j0Var) {
        Intrinsics.checkNotNullParameter(j0Var, "");
        i3 i3Var = new i3();
        i3 i3Var2 = i3Var.FlutterError;
        KProperty<Object>[] kPropertyArr = i3.ColorUtilsCompanion;
        i3Var2.put(kPropertyArr[0].getName(), EventMetricsAggregator.OS_NAME);
        String str = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(str, "");
        i3Var.IsEnabledMessage.put(kPropertyArr[1].getName(), str);
        String strValueOf = String.valueOf(Build.VERSION.SDK_INT);
        Intrinsics.checkNotNullParameter(strValueOf, "");
        i3Var.ColorUtils.put(kPropertyArr[2].getName(), strValueOf);
        return i3Var;
    }

    public h3(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
    }
}
