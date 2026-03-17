package x;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements p {
    public final v0 ColorUtils;
    public final String ColorUtilsCompanion;
    public final Context FlutterError;
    public final Task<AppSetIdInfo> IsEnabledMessage;

    @Override // x.p
    public final h2 IsEnabledMessageCompanion() {
        String string;
        Object objM1872constructorimpl;
        Object objM1872constructorimpl2;
        AppSetIdInfo appSetIdInfo = (AppSetIdInfo) Tasks.await(this.IsEnabledMessage);
        i iVar = new i();
        try {
            Result.Companion companion = Result.INSTANCE;
            string = AdvertisingIdClient.getAdvertisingIdInfo(this.FlutterError).getId().toString();
            if (Intrinsics.areEqual(string, this.ColorUtilsCompanion)) {
                string = null;
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Object objM1872constructorimpl3 = Result.m1872constructorimpl(ResultKt.createFailure(th));
            if (Result.m1878isFailureimpl(objM1872constructorimpl3)) {
                objM1872constructorimpl3 = "_EC_";
            }
            string = (String) objM1872constructorimpl3;
        }
        iVar.FlutterError.put(i.ColorUtils[0].getName(), string);
        Intrinsics.checkNotNullExpressionValue(appSetIdInfo, "");
        try {
            Result.Companion companion3 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(appSetIdInfo.getId());
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
            objM1872constructorimpl = "_EC_";
        }
        iVar.IsEnabledMessage.put(i.ColorUtils[1].getName(), (String) objM1872constructorimpl);
        try {
            Result.Companion companion5 = Result.INSTANCE;
            objM1872constructorimpl2 = Result.m1872constructorimpl(String.valueOf(appSetIdInfo.getScope()));
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            objM1872constructorimpl2 = Result.m1872constructorimpl(ResultKt.createFailure(th3));
        }
        iVar.ColorUtilsCompanion.put(i.ColorUtils[2].getName(), (String) (Result.m1878isFailureimpl(objM1872constructorimpl2) ? "_EC_" : objM1872constructorimpl2));
        return iVar;
    }

    @Override // x.p
    public final v0 IsEnabledMessage() {
        return this.ColorUtils;
    }

    public h(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.FlutterError = context;
        this.ColorUtils = v0.HIGH;
        AppSetIdClient client = AppSet.getClient(context);
        Intrinsics.checkNotNullExpressionValue(client, "");
        Task<AppSetIdInfo> appSetIdInfo = client.getAppSetIdInfo();
        Intrinsics.checkNotNullExpressionValue(appSetIdInfo, "");
        this.IsEnabledMessage = appSetIdInfo;
        this.ColorUtilsCompanion = "00000000-0000-0000-0000-000000000000";
    }
}
