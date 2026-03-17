package x;

import android.content.Context;
import com.google.android.gms.safetynet.SafetyNet;
import com.google.android.gms.safetynet.SafetyNetApi;
import com.google.android.gms.safetynet.SafetyNetClient;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class n3 implements p {
    public final Task<SafetyNetApi.VerifyAppsUserResponse> ColorUtilsCompanion;
    public final v0 IsEnabledMessage;

    @Override // x.p
    public final h2 IsEnabledMessageCompanion() {
        Object objM1872constructorimpl;
        o3 o3Var = new o3();
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(String.valueOf(((SafetyNetApi.VerifyAppsUserResponse) Tasks.await(this.ColorUtilsCompanion)).isVerifyAppsEnabled() ? 1 : 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
            objM1872constructorimpl = "_EC_";
        }
        o3Var.IsEnabledMessage.put(o3.FlutterError[0].getName(), (String) objM1872constructorimpl);
        return o3Var;
    }

    @Override // x.p
    public final v0 IsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    public n3(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessage = v0.NORMAL;
        SafetyNetClient client = SafetyNet.getClient(context);
        Intrinsics.checkNotNullExpressionValue(client, "");
        Task<SafetyNetApi.VerifyAppsUserResponse> taskIsVerifyAppsEnabled = client.isVerifyAppsEnabled();
        Intrinsics.checkNotNullExpressionValue(taskIsVerifyAppsEnabled, "");
        this.ColorUtilsCompanion = taskIsVerifyAppsEnabled;
    }
}
