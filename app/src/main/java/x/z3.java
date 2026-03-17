package x;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes6.dex */
public final class z3 extends Lambda implements Function0<g0> {
    public final /* synthetic */ i4 IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function0
    public final g0 invoke() {
        Object objFlutterError = this.IsEnabledMessageCompanion.FlutterError("provideCdnOkHTTPClient", y3.FlutterError);
        Intrinsics.checkNotNullExpressionValue(objFlutterError, "");
        return new g0((OkHttpClient) objFlutterError);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3(i4 i4Var) {
        super(0);
        this.IsEnabledMessageCompanion = i4Var;
    }
}
