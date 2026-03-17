package x;

import br.com.xpinc.xmd.XMD;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes6.dex */
public final class g4 extends Lambda implements Function0<c5> {
    public final /* synthetic */ i4 IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function0
    public final c5 invoke() {
        i4 i4Var = this.IsEnabledMessageCompanion;
        boolean z = i4Var.IsEnabledMessageCompanion == XMD.Environment.IsEnabledMessage;
        String packageName = i4Var.FlutterError.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "");
        Intrinsics.checkNotNullParameter(packageName, "");
        boolean zStartsWith$default = StringsKt.startsWith$default(packageName, "br.com.xpi.hubxp", false, 2, (Object) null);
        return new c5((z && zStartsWith$default) ? "https://api-advisor.xpi.com.br/xpinc-antifraud-orchestratormfa-bff/v1/device" : z ? "https://api.xpi.com.br/xpinc-antifraud-orchestratormfa-bff/v1/device" : zStartsWith$default ? "https://api-hml-advisor.xpi.com.br/xpinc-antifraud-orchestratormfa-bff/v1/device" : "https://api-hml.xpi.com.br/xpinc-antifraud-orchestratormfa-bff/v1/device", z ? "3508e3a662fd4528b6097924f18dd3d0" : "591b6ff160ac4ae9a73f3fa162609f7e", (OkHttpClient) this.IsEnabledMessageCompanion.FlutterError("provideOkHTTPClient", d4.ColorUtils));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4(i4 i4Var) {
        super(0);
        this.IsEnabledMessageCompanion = i4Var;
    }
}
