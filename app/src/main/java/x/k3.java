package x;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.dynatrace.android.agent.AdkSettings;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes6.dex */
public final class k3 implements g2 {
    public final Context FlutterError;

    @Override // x.g2
    public final h2 FlutterError(j0 j0Var) {
        Intrinsics.checkNotNullParameter(j0Var, "");
        l3 l3Var = new l3();
        String strColorUtils = ColorUtils("android.permission.CAMERA");
        l3 l3Var2 = l3Var.ColorUtils;
        KProperty<Object>[] kPropertyArr = l3.IsEnabledMessageCompanion;
        l3Var2.put(kPropertyArr[0].getName(), strColorUtils);
        l3Var.ColorUtilsCompanion.put(kPropertyArr[1].getName(), ColorUtils("android.permission.ACCESS_COARSE_LOCATION"));
        l3Var.IsEnabledMessage.put(kPropertyArr[2].getName(), ColorUtils("android.permission.ACCESS_FINE_LOCATION"));
        l3Var.FlutterError.put(kPropertyArr[3].getName(), "4");
        l3Var.ToggleMessage.put(kPropertyArr[4].getName(), ColorUtils("android.permission.POST_NOTIFICATIONS"));
        return l3Var;
    }

    private String ColorUtils(String str) {
        Object objM1872constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            int iCheckSelfPermission = ContextCompat.checkSelfPermission(this.FlutterError, str);
            objM1872constructorimpl = Result.m1872constructorimpl(iCheckSelfPermission != -1 ? iCheckSelfPermission != 0 ? AdkSettings.PLATFORM_TYPE_MOBILE : "4" : "3");
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
            objM1872constructorimpl = "";
        }
        return (String) objM1872constructorimpl;
    }

    public k3(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.FlutterError = context;
    }
}
